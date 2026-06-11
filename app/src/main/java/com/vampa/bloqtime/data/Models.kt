package com.vampa.bloqtime.data

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.Stable

@Immutable
data class Actividad(
    val id: String,
    val nombre: String,
    val color: String,
    val wStart: Int,
    val wEnd: Int,
    val entera: Boolean,
    val cupoMin: Int,
    val cupoMax: Int,
    val bmin: Int = 0,
    val bmax: Int = 0,
    val bminLast: Int = 0,
    val variable: Int = 0,
    val breach: Boolean = false,
    val consecutivos: Boolean = false
)

@Immutable
data class Bloque(
    val start: Int,
    val end: Int,
    val actId: String? = null,
    val nombre: String,
    val color: String,
    val libre: Boolean = false
)

@Stable
data class DiaResult(
    val bloques: List<Bloque>,
    val avisos: List<String>,
    val pinned: MutableList<Bloque> = mutableListOf()
)

@Immutable
data class Settings(
    val showHorario: Boolean = false,
    val showDuracion: Boolean = true,
    val showCuenta: Boolean = false,
    val syncActivo: Boolean = false
)

@Immutable
data class RegistroEntry(
    val fecha: String,
    val actId: String?,
    val nombre: String,
    val plan: Int,
    val outcome: String,
    val ts: Long
)

@Stable
data class RunState(
    val cola: List<Bloque>,
    val actual: Bloque?,
    val totalSeg: Int = 0,
    val pausado: Boolean = false,
    val restanteSeg: Int = 0,
    val blockEndTimeMs: Long = 0L,
    val esperandoConfirm: Boolean = false,
    val restanteAlPausar: Int = 0
)

@Stable
data class DiaPreset(
    val id: String,
    val nombre: String,
    val dia: DiaResult
)

@Immutable
data class Franja(
    val id: String,
    val nombre: String,
    val wStart: Int,
    val wEnd: Int,
    val actividades: List<Actividad>
)

@Immutable
data class DoneTally(
    val total: Int,
    val hechos: Int,
    val medias: Int,
    val no: Int
)

enum class BibliotecaMode { FRANJA, RUTINA }

@Stable
sealed class RutinaItem {
    data class GrupoFranja(val franja: Franja) : RutinaItem()
    data class BloqueLibre(val actividad: Actividad) : RutinaItem()
}

@Immutable
data class RutinaPreset(
    val id: String,
    val nombre: String,
    val items: List<RutinaItem>
)

val PALETTE = listOf(
    "#6b7bd6", "#6fbf8b", "#d9a25a", "#d98a8a",
    "#5fb5b5", "#9d7bd6", "#5a6172"
)

val EJEMPLO = listOf(
    Actividad("trab", "Trabajo",   "#6b7bd6", 480, 1080, false, 360, 360, 120, 175, 30,  0, false, false),
    Actividad("des",  "Desayuno",  "#5fb5b5", 420,  720,  true,  30,  30),
    Actividad("alm",  "Almuerzo",  "#d98a8a", 780, 1080,  true,  60,  60),
    Actividad("ejer", "Ejercicio", "#6fbf8b", 480, 1200,  true,  60,  60),
    Actividad("leer", "Leer",      "#d9a25a", 480, 1440,  true,  60,  60)
)
