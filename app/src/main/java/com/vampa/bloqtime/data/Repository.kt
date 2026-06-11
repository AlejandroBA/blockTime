package com.vampa.bloqtime.data

import android.content.Context
import android.content.SharedPreferences
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class Repository(context: Context) {
    private val prefs: SharedPreferences =
        context.getSharedPreferences("bloques", Context.MODE_PRIVATE)
    private val gson = Gson()
    private val db = AppDatabase.get(context)

    // ─── Actividades (SQLite) ─────────────────────────────────────────────────

    suspend fun saveActividades(list: List<Actividad>) {
        val entities = list.map { ActividadEntity(it.id, gson.toJson(it)) }
        db.actividadDao().deleteAll()
        db.actividadDao().insertAll(entities)
    }

    suspend fun loadActividades(): List<Actividad> =
        db.actividadDao().getAll().mapNotNull { json ->
            try { gson.fromJson(json, Actividad::class.java) } catch (_: Exception) { null }
        }

    // ─── Día generado (SQLite) ────────────────────────────────────────────────

    suspend fun saveDia(fecha: String, dia: DiaResult) {
        db.diaDao().insert(DiaEntity(fecha, gson.toJson(dia)))
    }

    suspend fun loadDia(fecha: String): DiaResult? {
        val json = db.diaDao().get(fecha) ?: return null
        return try {
            gson.fromJson(json, DiaResult::class.java)?.let { r ->
                DiaResult(r.bloques, r.avisos, r.pinned.toMutableList())
            }
        } catch (_: Exception) { null }
    }

    // ─── Registro (SQLite) ────────────────────────────────────────────────────

    suspend fun saveRegistro(list: List<RegistroEntry>) {
        val entries = list.takeLast(1000)
        val entities = entries.map { RegistroEntity(it.ts, gson.toJson(it)) }
        db.registroDao().deleteAll()
        db.registroDao().insertAll(entities)
    }

    suspend fun loadRegistro(): List<RegistroEntry> =
        db.registroDao().getAll().mapNotNull { json ->
            try { gson.fromJson(json, RegistroEntry::class.java) } catch (_: Exception) { null }
        }

    // ─── DiaPresets (SQLite) ──────────────────────────────────────────────────

    suspend fun saveDiaPreset(preset: DiaPreset) {
        db.diaPresetDao().insert(DiaPresetEntity(preset.id, preset.nombre, gson.toJson(preset.dia)))
    }

    suspend fun loadDiaPresets(): List<DiaPreset> =
        db.diaPresetDao().getAll().mapNotNull { entity ->
            try {
                val r = gson.fromJson(entity.json, DiaResult::class.java) ?: return@mapNotNull null
                DiaPreset(entity.id, entity.nombre, DiaResult(r.bloques, r.avisos, r.pinned.toMutableList()))
            } catch (_: Exception) { null }
        }

    suspend fun deleteDiaPreset(id: String) = db.diaPresetDao().delete(id)

    // ─── Franjas (SQLite) ─────────────────────────────────────────────────────

    suspend fun saveFranja(franja: Franja) {
        db.franjaDao().insert(FranjaEntity(franja.id, franja.nombre, franja.wStart, franja.wEnd, gson.toJson(franja.actividades)))
    }

    suspend fun loadFranjas(): List<Franja> {
        val type = object : TypeToken<List<Actividad>>() {}.type
        return db.franjaDao().getAll().mapNotNull { entity ->
            try {
                val actividades = gson.fromJson<List<Actividad>>(entity.json, type) ?: return@mapNotNull null
                Franja(entity.id, entity.nombre, entity.wStart, entity.wEnd, actividades)
            } catch (_: Exception) { null }
        }
    }

    suspend fun deleteFranja(id: String) = db.franjaDao().delete(id)

    // ─── RutinaPresets (SQLite) ───────────────────────────────────────────────

    private data class RutinaItemDto(
        val tipo: String,
        val franja: Franja? = null,
        val actividad: Actividad? = null
    )

    private fun RutinaItem.toDto() = when (this) {
        is RutinaItem.GrupoFranja -> RutinaItemDto("grupo", franja, null)
        is RutinaItem.BloqueLibre -> RutinaItemDto("bloque", null, actividad)
    }

    private fun RutinaItemDto.toItem(): RutinaItem? = when (tipo) {
        "grupo"  -> franja?.let { RutinaItem.GrupoFranja(it) }
        "bloque" -> actividad?.let { RutinaItem.BloqueLibre(it) }
        else     -> null
    }

    suspend fun saveRutinaPreset(preset: RutinaPreset) {
        val dtos = preset.items.map { it.toDto() }
        db.rutinaPresetDao().insert(RutinaPresetEntity(preset.id, preset.nombre, gson.toJson(dtos)))
    }

    suspend fun loadRutinaPresets(): List<RutinaPreset> {
        val type = object : TypeToken<List<RutinaItemDto>>() {}.type
        return db.rutinaPresetDao().getAll().mapNotNull { entity ->
            try {
                val dtos = gson.fromJson<List<RutinaItemDto>>(entity.json, type) ?: return@mapNotNull null
                RutinaPreset(entity.id, entity.nombre, dtos.mapNotNull { it.toItem() })
            } catch (_: Exception) { null }
        }
    }

    suspend fun deleteRutinaPreset(id: String) = db.rutinaPresetDao().delete(id)

    // ─── Settings (SharedPreferences, clave-valor simple) ────────────────────

    fun saveSettings(s: Settings) = prefs.edit()
        .putBoolean("horario",  s.showHorario)
        .putBoolean("duracion", s.showDuracion)
        .putBoolean("cuenta",   s.showCuenta)
        .putBoolean("sync",     s.syncActivo)
        .apply()

    fun loadSettings() = Settings(
        showHorario  = prefs.getBoolean("horario",  false),
        showDuracion = prefs.getBoolean("duracion", true),
        showCuenta   = prefs.getBoolean("cuenta",   false),
        syncActivo   = prefs.getBoolean("sync",     false)
    )
}
