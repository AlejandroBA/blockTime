package com.vampa.bloqtime

import android.app.*
import android.content.Context
import android.content.Intent
import android.media.AudioManager
import android.media.ToneGenerator
import android.os.*
import androidx.core.app.NotificationCompat
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.vampa.bloqtime.data.Bloque
import com.vampa.bloqtime.data.RunState
import kotlinx.coroutines.*
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow

class TimerService : Service() {

    companion object {
        var instance: TimerService? = null
        val runState   = MutableStateFlow<RunState?>(null)
        private val _runComplete = MutableSharedFlow<Unit>(extraBufferCapacity = 1)
        val runComplete = _runComplete.asSharedFlow()

        const val CHANNEL_ID       = "bloqtime_timer"
        const val CHANNEL_ID_ALERT = "bloqtime_alert"
        const val NOTIF_ID         = 1001
        const val NOTIF_ID_ALERT   = 1002
        const val EXTRA_QUEUE      = "queue_json"
        const val EXTRA_OFFSET     = "offset_seg"

        // Clave para persistir el estado entre reinicios del servicio
        private const val PREFS_NAME  = "timer_state"
        private const val KEY_STATE   = "saved_state"
    }

    private val scope = CoroutineScope(Dispatchers.Main + SupervisorJob())
    private var timerJob: Job? = null
    private var wakeLock: PowerManager.WakeLock? = null

    // ─── Lifecycle ────────────────────────────────────────────────────────────

    override fun onCreate() {
        super.onCreate()
        instance = this
        createChannel()
        wakeLock = (getSystemService(Context.POWER_SERVICE) as PowerManager)
            .newWakeLock(PowerManager.PARTIAL_WAKE_LOCK, "bloqtime:timer")
    }

    override fun onBind(intent: Intent?) = null

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        val json = intent?.getStringExtra(EXTRA_QUEUE)

        if (json != null) {
            // Inicio normal: se recibe la cola desde el ViewModel
            val offset = intent.getIntExtra(EXTRA_OFFSET, -1).takeIf { it >= 0 }
            val cola: MutableList<Bloque> = Gson().fromJson(
                json, object : TypeToken<MutableList<Bloque>>() {}.type
            )
            startForeground(NOTIF_ID, buildNotif("Iniciando…", ""))
            acquireWakeLock()
            startBlock(cola, primero = true, restanteSeg = offset)
        } else {
            // Reinicio por START_STICKY: intentar restaurar estado guardado
            val saved = loadPersistedState()
            if (saved != null) {
                startForeground(NOTIF_ID, buildNotif("Reanudando…", ""))
                acquireWakeLock()
                val restante = maxOf(0, ((saved.blockEndTimeMs - System.currentTimeMillis()) / 1000).toInt())
                val cola = (listOf(saved.actual) + saved.cola).toMutableList()
                startBlock(cola, primero = true, restanteSeg = restante.takeIf { it > 0 })
            } else {
                stopSelf()
                return START_NOT_STICKY
            }
        }
        return START_STICKY
    }

    override fun onDestroy() {
        releaseWakeLock()
        scope.cancel()
        runState.value = null
        instance = null
        super.onDestroy()
    }

    // ─── API pública ──────────────────────────────────────────────────────────

    fun siguienteBloque(cola: List<Bloque>? = null, primero: Boolean = false, restanteSeg: Int? = null) {
        timerJob?.cancel()
        val queue = (cola ?: runState.value?.cola)?.toMutableList() ?: return
        if (queue.isEmpty()) { finRun(); return }
        startBlock(queue, primero, restanteSeg)
    }

    fun togglePause() {
        val run = runState.value ?: return
        if (run.pausado) {
            val newEnd = System.currentTimeMillis() + run.restanteAlPausar * 1000L
            runState.value = run.copy(pausado = false, blockEndTimeMs = newEnd, restanteSeg = run.restanteAlPausar)
            acquireWakeLock()
            tick()
        } else {
            timerJob?.cancel()
            releaseWakeLock()
            runState.value = run.copy(pausado = true, restanteAlPausar = run.restanteSeg)
            updateNotif(run.actual?.nombre ?: "", run.restanteSeg, paused = true)
        }
    }

    fun stop() {
        clearPersistedState()
        timerJob?.cancel()
        runState.value = null
        stopForeground(STOP_FOREGROUND_REMOVE)
        stopSelf()
    }

    // ─── Internals ────────────────────────────────────────────────────────────

    private fun startBlock(cola: MutableList<Bloque>, primero: Boolean, restanteSeg: Int?) {
        val actual = cola.removeAt(0)
        val durSeg = restanteSeg ?: ((actual.end - actual.start) * 60)
        val endMs  = System.currentTimeMillis() + durSeg * 1000L

        runState.value = RunState(
            cola           = cola,
            actual         = actual,
            totalSeg       = durSeg,
            restanteSeg    = durSeg,
            blockEndTimeMs = endMs
        )
        persistState(cola, actual, endMs)
        if (!primero) vibrate()
        updateNotif(actual.nombre, durSeg)
        tick()
    }

    private fun tick() {
        timerJob = scope.launch {
            var lastNotifSeg = -1
            while (isActive) {
                delay(500)
                val run = runState.value ?: break
                if (run.pausado || run.esperandoConfirm) continue
                val s = maxOf(0, ((run.blockEndTimeMs - System.currentTimeMillis()) / 1000).toInt())
                runState.value = run.copy(restanteSeg = s)
                if (s != lastNotifSeg) { updateNotif(run.actual?.nombre ?: "", s); lastNotifSeg = s }
                if (s <= 0) {
                    vibrate()
                    beep()
                    runState.value = runState.value?.copy(esperandoConfirm = true)
                    notifyTimeUp(run.actual?.nombre ?: "")
                    break
                }
            }
        }
    }

    private fun finRun() {
        clearPersistedState()
        timerJob?.cancel()
        releaseWakeLock()
        runState.value = null
        _runComplete.tryEmit(Unit)
        stopForeground(STOP_FOREGROUND_REMOVE)
        stopSelf()
    }

    // ─── Persistencia del estado del timer ───────────────────────────────────

    private data class PersistedState(
        val cola: List<Bloque>,
        val actual: Bloque,
        val blockEndTimeMs: Long
    )

    private fun persistState(cola: List<Bloque>, actual: Bloque, blockEndTimeMs: Long) {
        val state = PersistedState(cola, actual, blockEndTimeMs)
        getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .edit()
            .putString(KEY_STATE, Gson().toJson(state))
            .apply()
    }

    private fun loadPersistedState(): PersistedState? {
        val json = getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .getString(KEY_STATE, null) ?: return null
        return try { Gson().fromJson(json, PersistedState::class.java) }
        catch (_: Exception) { null }
    }

    private fun clearPersistedState() {
        getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE).edit().remove(KEY_STATE).apply()
    }

    // ─── WakeLock ─────────────────────────────────────────────────────────────

    private fun acquireWakeLock() {
        if (wakeLock?.isHeld == false) {
            // Máximo 6 horas; el servicio libera antes en finRun/stop
            wakeLock?.acquire(6 * 60 * 60 * 1000L)
        }
    }

    private fun releaseWakeLock() {
        if (wakeLock?.isHeld == true) wakeLock?.release()
    }

    // ─── Notificaciones ───────────────────────────────────────────────────────

    private fun createChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val nm = getSystemService(NotificationManager::class.java) ?: return
            val timer = NotificationChannel(CHANNEL_ID, "Temporizador", NotificationManager.IMPORTANCE_LOW)
            timer.setSound(null, null)
            nm.createNotificationChannel(timer)

            val alert = NotificationChannel(CHANNEL_ID_ALERT, "Fin de bloque", NotificationManager.IMPORTANCE_HIGH)
            nm.createNotificationChannel(alert)
        }
    }

    private fun openAppIntent(): PendingIntent {
        val i = Intent(this, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_SINGLE_TOP or Intent.FLAG_ACTIVITY_CLEAR_TOP
        }
        return PendingIntent.getActivity(this, 0, i, PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT)
    }

    private fun buildNotif(title: String, text: String): Notification =
        NotificationCompat.Builder(this, CHANNEL_ID)
            .setSmallIcon(android.R.drawable.ic_popup_reminder)
            .setContentTitle(title)
            .setContentText(text)
            .setOngoing(true)
            .setSilent(true)
            .setContentIntent(openAppIntent())
            .build()

    private fun updateNotif(nombre: String, restaSeg: Int, paused: Boolean = false) {
        val mm = restaSeg / 60; val ss = restaSeg % 60
        val time = "${mm.toString().padStart(2, '0')}:${ss.toString().padStart(2, '0')}"
        val text = if (paused) "Pausado · $nombre" else "$time · $nombre"
        getSystemService(NotificationManager::class.java)?.notify(NOTIF_ID, buildNotif("Bloques", text))
    }

    private fun notifyTimeUp(nombre: String) {
        val notif = NotificationCompat.Builder(this, CHANNEL_ID_ALERT)
            .setSmallIcon(android.R.drawable.ic_popup_reminder)
            .setContentTitle("Terminó: $nombre")
            .setContentText("Abrí la app para continuar →")
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setAutoCancel(true)
            .setContentIntent(openAppIntent())
            .build()
        getSystemService(NotificationManager::class.java)?.notify(NOTIF_ID_ALERT, notif)
    }

    // ─── Audio / Haptics ──────────────────────────────────────────────────────

    private fun beep() {
        scope.launch(Dispatchers.IO) {
            try {
                val tg = ToneGenerator(AudioManager.STREAM_ALARM, 90)
                repeat(3) {
                    tg.startTone(ToneGenerator.TONE_PROP_BEEP, 180)
                    delay(300)
                }
                delay(300)
                tg.release()
            } catch (_: Exception) {
                // el subsistema de audio no estaba disponible; la notificación de alta prioridad sirve de respaldo
            }
        }
    }

    @Suppress("DEPRECATION")
    private fun vibrate() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            val vm = getSystemService(Context.VIBRATOR_MANAGER_SERVICE) as? VibratorManager
            vm?.defaultVibrator?.vibrate(VibrationEffect.createWaveform(longArrayOf(0, 80, 80, 80, 80, 80), -1))
        } else {
            val v = getSystemService(Context.VIBRATOR_SERVICE) as? Vibrator
            v?.vibrate(VibrationEffect.createWaveform(longArrayOf(0, 80, 80, 80, 80, 80), -1))
        }
    }
}
