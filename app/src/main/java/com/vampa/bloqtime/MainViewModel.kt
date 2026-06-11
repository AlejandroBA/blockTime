package com.vampa.bloqtime

import android.app.Application
import android.content.Intent
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.google.gson.Gson
import com.vampa.bloqtime.data.*
import kotlinx.coroutines.*
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.text.SimpleDateFormat
import java.util.*

data class UiState(
    val actividades: List<Actividad> = emptyList(),
    val diaActual: DiaResult? = null,
    val settings: Settings = Settings(),
    val registro: List<RegistroEntry> = emptyList(),
    val selectedTab: Int = 0,
    val generando: Boolean = false,
    val diaPresets: List<DiaPreset> = emptyList(),
    val franjas: List<Franja> = emptyList(),
    val bibliotecaMode: BibliotecaMode = BibliotecaMode.FRANJA,
    val franjaNombre: String = "",
    val franjaWStart: Int = 480,
    val franjaWEnd: Int = 1080,
    val rutinaItems: List<RutinaItem> = emptyList(),
    val rutinaNombre: String = "",
    val rutinaPresets: List<RutinaPreset> = emptyList()
)

class MainViewModel(application: Application) : AndroidViewModel(application) {

    private val localRepo = Repository(application)

    private val _state = MutableStateFlow(UiState())
    val state: StateFlow<UiState> = _state.asStateFlow()

    val runState: StateFlow<RunState?> = TimerService.runState

    private val _doneTally = MutableStateFlow<DoneTally?>(null)
    val doneTally: StateFlow<DoneTally?> = _doneTally.asStateFlow()

    private var saveActJob: Job? = null
    private var saveRegJob: Job? = null

    init {
        viewModelScope.launch {
            TimerService.runComplete.collect {
                val hoy    = hoyStr()
                val delDia = _state.value.registro.filter { it.fecha == hoy }
                _doneTally.value = DoneTally(
                    total  = delDia.size,
                    hechos = delDia.count { it.outcome == "hecho" },
                    medias = delDia.count { it.outcome == "medias" },
                    no     = delDia.count { it.outcome == "no" }
                )
            }
        }

        viewModelScope.launch(Dispatchers.IO) {
            val actividades    = localRepo.loadActividades()
            val settings       = localRepo.loadSettings()
            val registro       = localRepo.loadRegistro()
            val dia            = localRepo.loadDia(hoyStr())
            val diaPresets     = localRepo.loadDiaPresets()
            val franjas        = localRepo.loadFranjas()
            val rutinaPresets  = localRepo.loadRutinaPresets()

            _state.update {
                it.copy(
                    actividades   = actividades,
                    settings      = settings,
                    registro      = registro,
                    diaActual     = dia,
                    diaPresets    = diaPresets,
                    franjas       = franjas,
                    rutinaPresets = rutinaPresets
                )
            }
        }
    }

    // ─── Actividades ─────────────────────────────────────────────────────────

    fun addActividad() {
        val a = Actividad(
            id           = "a${System.currentTimeMillis()}",
            nombre       = "Nuevo bloque",
            color        = PALETTE[_state.value.actividades.size % PALETTE.size],
            wStart       = 480,  wEnd    = 1080,
            entera       = false,
            cupoMin      = 360,  cupoMax = 360,
            bmin         = 120,  bmax    = 180,  bminLast = 120,
            variable     = 0,    breach  = false, consecutivos = false
        )
        _state.update { it.copy(actividades = it.actividades + a) }
        saveActividadesAsync(_state.value.actividades)
    }

    fun updateActividad(updated: Actividad) {
        _state.update {
            it.copy(actividades = it.actividades.map { a -> if (a.id == updated.id) updated else a })
        }
        saveActividadesAsync(_state.value.actividades)
    }

    fun deleteActividad(id: String) {
        _state.update { it.copy(actividades = it.actividades.filter { a -> a.id != id }) }
        saveActividadesAsync(_state.value.actividades)
    }

    fun cycleColor(id: String) {
        _state.update { state ->
            state.copy(actividades = state.actividades.map { a ->
                if (a.id != id) a else {
                    val idx = PALETTE.indexOf(a.color)
                    a.copy(color = PALETTE[(idx + 1) % PALETTE.size])
                }
            })
        }
        saveActividadesAsync(_state.value.actividades)
    }

    fun cargarEjemplo() {
        _state.update { it.copy(actividades = EJEMPLO) }
        saveActividadesAsync(EJEMPLO)
    }

    private fun saveActividadesAsync(list: List<Actividad>) {
        saveActJob?.cancel()
        saveActJob = viewModelScope.launch(Dispatchers.IO) {
            delay(600)
            localRepo.saveActividades(list)
        }
    }

    // ─── Biblioteca — modo ───────────────────────────────────────────────────

    fun setBibliotecaMode(mode: BibliotecaMode) = _state.update { it.copy(bibliotecaMode = mode) }
    fun setFranjaNombre(v: String)               = _state.update { it.copy(franjaNombre = v) }
    fun setFranjaWStart(v: Int)                  = _state.update { it.copy(franjaWStart = v) }
    fun setFranjaWEnd(v: Int)                    = _state.update { it.copy(franjaWEnd = v) }
    fun setRutinaNombre(v: String)               = _state.update { it.copy(rutinaNombre = v) }

    fun limpiarBiblioteca() {
        when (_state.value.bibliotecaMode) {
            BibliotecaMode.FRANJA -> {
                _state.update { it.copy(franjaNombre = "", franjaWStart = 480, franjaWEnd = 1080, actividades = emptyList()) }
                saveActividadesAsync(emptyList())
            }
            BibliotecaMode.RUTINA -> _state.update { it.copy(rutinaItems = emptyList()) }
        }
    }

    // ─── Franjas ──────────────────────────────────────────────────────────────

    fun guardarFranja() {
        val actividades = _state.value.actividades
        if (actividades.isEmpty()) return
        val franja = Franja(
            id          = "fr${System.currentTimeMillis()}",
            nombre      = _state.value.franjaNombre.trim().ifBlank { "Sin nombre" },
            wStart      = _state.value.franjaWStart,
            wEnd        = _state.value.franjaWEnd,
            actividades = actividades
        )
        _state.update { it.copy(franjas = it.franjas + franja) }
        viewModelScope.launch(Dispatchers.IO) { localRepo.saveFranja(franja) }
    }

    fun eliminarFranja(id: String) {
        _state.update { it.copy(franjas = it.franjas.filter { f -> f.id != id }) }
        viewModelScope.launch(Dispatchers.IO) { localRepo.deleteFranja(id) }
    }

    // ─── Rutinas guardadas ───────────────────────────────────────────────────

    fun guardarRutina() {
        if (_state.value.rutinaItems.isEmpty()) return
        val preset = RutinaPreset(
            id     = "rp${System.currentTimeMillis()}",
            nombre = _state.value.rutinaNombre.trim().ifBlank { "Sin nombre" },
            items  = _state.value.rutinaItems
        )
        _state.update { it.copy(rutinaPresets = it.rutinaPresets + preset) }
        viewModelScope.launch(Dispatchers.IO) { localRepo.saveRutinaPreset(preset) }
    }

    fun cargarRutina(id: String) {
        val preset = _state.value.rutinaPresets.find { it.id == id } ?: return
        _state.update { it.copy(rutinaItems = preset.items, rutinaNombre = preset.nombre) }
    }

    fun eliminarRutina(id: String) {
        _state.update { it.copy(rutinaPresets = it.rutinaPresets.filter { p -> p.id != id }) }
        viewModelScope.launch(Dispatchers.IO) { localRepo.deleteRutinaPreset(id) }
    }

    // ─── Rutina (en construcción) ────────────────────────────────────────────

    fun cargarFranjaEnRutina(franja: Franja, expandir: Boolean) {
        val nuevos: List<RutinaItem> = if (expandir)
            franja.actividades.map { RutinaItem.BloqueLibre(it) }
        else
            listOf(RutinaItem.GrupoFranja(franja))
        _state.update { it.copy(rutinaItems = it.rutinaItems + nuevos) }
    }

    fun addBloqueARutina() {
        val a = Actividad(
            id           = "a${System.currentTimeMillis()}",
            nombre       = "Nuevo bloque",
            color        = PALETTE[_state.value.rutinaItems.size % PALETTE.size],
            wStart       = _state.value.franjaWStart,
            wEnd         = _state.value.franjaWEnd,
            entera       = false,
            cupoMin      = 360, cupoMax = 360,
            bmin         = 120, bmax    = 180, bminLast = 120,
            variable     = 0,   breach  = false, consecutivos = false
        )
        _state.update { it.copy(rutinaItems = it.rutinaItems + RutinaItem.BloqueLibre(a)) }
    }

    fun removeRutinaItem(index: Int) {
        _state.update { s ->
            val list = s.rutinaItems.toMutableList()
            if (index in list.indices) list.removeAt(index)
            s.copy(rutinaItems = list)
        }
    }

    fun updateBloqueEnRutina(updated: Actividad) {
        _state.update { s ->
            s.copy(rutinaItems = s.rutinaItems.map { item ->
                if (item is RutinaItem.BloqueLibre && item.actividad.id == updated.id)
                    RutinaItem.BloqueLibre(updated)
                else item
            })
        }
    }

    private fun flattenBiblioteca(): List<Actividad> =
        when (_state.value.bibliotecaMode) {
            BibliotecaMode.FRANJA -> _state.value.actividades
            BibliotecaMode.RUTINA -> _state.value.rutinaItems.flatMap { item ->
                when (item) {
                    is RutinaItem.GrupoFranja -> item.franja.actividades
                    is RutinaItem.BloqueLibre -> listOf(item.actividad)
                }
            }
        }

    // ─── Hoy ─────────────────────────────────────────────────────────────────

    fun generarHoy(fresh: Boolean = true) {
        viewModelScope.launch {
            _state.update { it.copy(generando = true) }
            val actividades = flattenBiblioteca()
            if (actividades.isEmpty()) { _state.update { it.copy(generando = false) }; return@launch }
            val pinned = if (!fresh) _state.value.diaActual?.pinned ?: mutableListOf()
                         else mutableListOf()
            val result = withContext(Dispatchers.Default) {
                scheduleDay(actividades, pinned)
            }
            result.pinned.addAll(pinned)
            _doneTally.value = null
            _state.update { it.copy(diaActual = result, generando = false) }
            val fecha = hoyStr()
            launch(Dispatchers.IO) { localRepo.saveDia(fecha, result) }
        }
    }

    fun togglePin(bloque: Bloque) {
        _state.update { s ->
            val dia = s.diaActual ?: return@update s
            val newPinned = dia.pinned.toMutableList()
            val idx = newPinned.indexOfFirst { it.start == bloque.start }
            if (idx >= 0) newPinned.removeAt(idx) else newPinned.add(bloque)
            s.copy(diaActual = dia.copy(pinned = newPinned))
        }
    }

    fun isPinned(bloque: Bloque): Boolean =
        _state.value.diaActual?.pinned?.any { it.start == bloque.start } == true

    // ─── Presets de día ───────────────────────────────────────────────────────

    fun guardarDiaPreset(nombre: String) {
        val dia = _state.value.diaActual ?: return
        val preset = DiaPreset(
            id     = "dp${System.currentTimeMillis()}",
            nombre = nombre.trim().ifBlank { "Sin nombre" },
            dia    = dia
        )
        _state.update { it.copy(diaPresets = it.diaPresets + preset) }
        viewModelScope.launch(Dispatchers.IO) { localRepo.saveDiaPreset(preset) }
    }

    fun cargarDiaPreset(id: String) {
        val preset = _state.value.diaPresets.find { it.id == id } ?: return
        _state.update { it.copy(diaActual = preset.dia) }
        val fecha = hoyStr()
        viewModelScope.launch(Dispatchers.IO) { localRepo.saveDia(fecha, preset.dia) }
    }

    fun eliminarDiaPreset(id: String) {
        _state.update { it.copy(diaPresets = it.diaPresets.filter { p -> p.id != id }) }
        viewModelScope.launch(Dispatchers.IO) { localRepo.deleteDiaPreset(id) }
    }

    // ─── Correr ──────────────────────────────────────────────────────────────

    fun empezarRun() {
        val dia  = _state.value.diaActual ?: return
        val ocup = dia.bloques.filter { !it.libre }
        if (ocup.isEmpty()) return

        var cola            = ocup.toMutableList()
        var restanteInicial: Int? = null

        if (_state.value.settings.syncActivo) {
            val ahoraSeg  = horaActualSeg()
            val ahoraMin  = ahoraSeg / 60
            val enBloque  = ocup.indexOfFirst { it.start <= ahoraMin && ahoraMin < it.end }
            if (enBloque >= 0) {
                cola             = ocup.subList(enBloque, ocup.size).toMutableList()
                restanteInicial  = ocup[enBloque].end * 60 - ahoraSeg
            } else {
                val siguiente = ocup.indexOfFirst { it.start > ahoraMin }
                if (siguiente < 0) return
                cola = ocup.subList(siguiente, ocup.size).toMutableList()
            }
        }

        _doneTally.value = null
        _state.update { it.copy(selectedTab = 2) }

        val ctx    = getApplication<Application>()
        val intent = Intent(ctx, TimerService::class.java).apply {
            putExtra(TimerService.EXTRA_QUEUE, Gson().toJson(cola))
            restanteInicial?.let { putExtra(TimerService.EXTRA_OFFSET, it) }
        }
        ctx.startForegroundService(intent)
    }

    fun listoAntes() {
        registrar(TimerService.runState.value?.actual, "hecho")
        TimerService.instance?.siguienteBloque()
    }

    fun confirmarBloque(outcome: String) {
        registrar(TimerService.runState.value?.actual, outcome)
        TimerService.instance?.siguienteBloque()
    }

    fun togglePause() {
        TimerService.instance?.togglePause()
    }

    // ─── Settings ────────────────────────────────────────────────────────────

    fun updateSettings(s: Settings) {
        _state.update { it.copy(settings = s) }
        viewModelScope.launch(Dispatchers.IO) { localRepo.saveSettings(s) }
    }

    // ─── Tabs ────────────────────────────────────────────────────────────────

    fun setTab(tab: Int) = _state.update { it.copy(selectedTab = tab) }

    // ─── Registro ────────────────────────────────────────────────────────────

    private fun registrar(bloque: Bloque?, outcome: String) {
        if (bloque == null) return
        val entry = RegistroEntry(
            fecha   = hoyStr(),
            actId   = bloque.actId,
            nombre  = bloque.nombre,
            plan    = bloque.end - bloque.start,
            outcome = outcome,
            ts      = System.currentTimeMillis()
        )
        val nuevo = _state.value.registro + entry
        _state.update { it.copy(registro = nuevo) }
        saveRegistroAsync(nuevo)
    }

    private fun saveRegistroAsync(list: List<RegistroEntry>) {
        saveRegJob?.cancel()
        saveRegJob = viewModelScope.launch(Dispatchers.IO) {
            delay(600)
            localRepo.saveRegistro(list)
        }
    }

    // ─── Helpers ─────────────────────────────────────────────────────────────

    private fun horaActualSeg(): Int {
        val cal = Calendar.getInstance()
        return cal.get(Calendar.HOUR_OF_DAY) * 3600 +
               cal.get(Calendar.MINUTE) * 60 +
               cal.get(Calendar.SECOND)
    }

    fun hoyStr(): String = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Date())

    override fun onCleared() {
        saveActJob?.cancel()
        saveRegJob?.cancel()
        super.onCleared()
    }
}
