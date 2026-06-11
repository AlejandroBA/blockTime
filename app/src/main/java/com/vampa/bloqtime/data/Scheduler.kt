package com.vampa.bloqtime.data

import kotlin.math.ceil
import kotlin.math.max
import kotlin.math.min

fun rint(a: Int, b: Int): Int = if (a >= b) a else (a..b).random()

fun pickTotal(act: Actividad): Int =
    if (act.cupoMax <= act.cupoMin) act.cupoMin else rint(act.cupoMin, act.cupoMax)

fun splitIntoBlocks(
    total: Int, bmin: Int, bmax: Int,
    bminLast: Int, variable: Int, breach: Boolean
): List<Int> {
    val loHard = if (breach) max(1, bmin - variable) else bmin
    val hiHard = if (breach) bmax + variable else bmax
    val bminLastEff = if (bminLast > 0) bminLast else bmin
    val loLast = if (breach) max(1, bminLastEff - variable) else bminLastEff
    val hiLast = hiHard

    val validos = mutableListOf<Int>()
    if (total >= loLast && total <= hiLast) validos.add(1)
    val maxN = ceil(total.toDouble() / loLast).toInt() + 1
    for (n in 2..maxN) {
        val k = n - 1
        val lo = max(k * loHard, total - hiLast)
        val hi = min(k * hiHard, total - loLast)
        if (lo <= hi) validos.add(n)
    }
    if (validos.isEmpty()) return listOf(total)
    val n = validos[rint(0, validos.size - 1)]
    if (n == 1) return listOf(total)

    val blocks = mutableListOf<Int>()
    var remaining = total
    for (i in 0 until n - 1) {
        val r = n - 1 - i
        val lo = max(loHard, remaining - (r - 1) * hiHard - hiLast)
        val hi = min(hiHard, remaining - (r - 1) * loHard - loLast)
        val len = if (lo < hi) rint(lo, hi) else lo
        blocks.add(len)
        remaining -= len
    }
    blocks.add(remaining)
    return blocks
}

fun scheduleDay(activities: List<Actividad>, fixed: List<Bloque> = emptyList()): DiaResult {
    val quotaUsed = mutableMapOf<String, Int>()
    for (f in fixed) {
        val key = f.actId ?: continue
        quotaUsed[key] = (quotaUsed[key] ?: 0) + (f.end - f.start)
    }

    data class Pieza(val act: Actividad, val len: Int)

    val piezas = mutableListOf<Pieza>()
    for (act in activities) {
        val used = quotaUsed[act.id] ?: 0
        val adjMin = max(0, act.cupoMin - used)
        val adjMax = max(0, act.cupoMax - used)
        if (adjMax <= 0) continue
        val total = pickTotal(act.copy(cupoMin = adjMin, cupoMax = adjMax))
        if (total <= 0) continue
        if (act.entera) {
            piezas.add(Pieza(act, total))
        } else {
            splitIntoBlocks(total, act.bmin, act.bmax, act.bminLast, act.variable, act.breach)
                .forEach { piezas.add(Pieza(act, it)) }
        }
    }

    val fixedSorted = fixed.sortedBy { it.start }

    fun skipFixed(t: Int): Int {
        for (f in fixedSorted) if (f.start <= t && t < f.end) return f.end
        return t
    }

    fun overlapsFixed(s: Int, len: Int): Boolean {
        val e = s + len
        return fixedSorted.any { s < it.end && e > it.start }
    }

    val placed = fixedSorted.toMutableList()
    val avisos = mutableListOf<String>()
    var cursor = activities.minOfOrNull { it.wStart } ?: (24 * 60)
    cursor = skipFixed(cursor)

    val remaining = piezas.toMutableList()

    while (remaining.isNotEmpty()) {
        val ya = remaining.filter { p ->
            p.act.wStart <= cursor && cursor + p.len <= p.act.wEnd && !overlapsFixed(cursor, p.len)
        }

        if (ya.isEmpty()) {
            val fut = remaining.filter { p -> p.act.wStart > cursor && p.act.wStart + p.len <= p.act.wEnd }
            val nextFix = fixedSorted.find { it.end > cursor }
            val jumps = mutableListOf<Int>()
            if (fut.isNotEmpty()) jumps.add(fut.minOf { it.act.wStart })
            if (nextFix != null) jumps.add(nextFix.end)
            if (jumps.isNotEmpty()) { cursor = skipFixed(jumps.min()); continue }
            val faltan = mutableMapOf<String, Int>()
            for (p in remaining) faltan[p.act.nombre] = (faltan[p.act.nombre] ?: 0) + p.len
            for ((n, m) in faltan) avisos.add("A \"$n\" le faltaron ${fmtDur(m)}; no hay espacio en su franja.")
            break
        }

        // cuello de botella: salto aleatorio
        if (ya.size == 1 && Math.random() < 0.5) {
            val u = ya[0]
            val futs = remaining.filter { it.act.wStart > cursor }.map { it.act.wStart }
            if (futs.isNotEmpty()) {
                val prox = futs.min()
                val salto = prox - cursor
                if (salto > 10 && salto <= 120 && prox + u.len <= u.act.wEnd && !overlapsFixed(prox, u.len)) {
                    cursor = skipFixed(prox); continue
                }
            }
        }

        var pool = ya
        val ult = placed.lastOrNull()?.actId
        if (ult != null) {
            val dist = ya.filter { it.act.id != ult }
            val ultPermiteConsec = ya.any { it.act.id == ult && it.act.consecutivos }
                || activities.find { it.id == ult }?.consecutivos == true
            if (dist.isNotEmpty() && !ultPermiteConsec) pool = dist
        }

        val holg = { p: Pieza -> p.act.wEnd - (cursor + p.len) }
        val minH = pool.minOf { holg(it) }
        val tol = if (minH > 90) 300 else 60
        val cand = pool.filter { holg(it) <= minH + tol }
        val el = cand[rint(0, cand.size - 1)]

        placed.add(Bloque(cursor, cursor + el.len, el.act.id, el.act.nombre, el.act.color))
        cursor = skipFixed(cursor + el.len)
        remaining.remove(el)
    }

    placed.sortBy { it.start }
    val out = mutableListOf<Bloque>()
    var c = activities.minOfOrNull { it.wStart } ?: (24 * 60)
    val fin = activities.maxOfOrNull { it.wEnd } ?: 0
    for (b in placed) {
        if (b.start > c) out.add(Bloque(c, b.start, nombre = "Libre", color = "#3a4150", libre = true))
        out.add(b)
        c = max(c, b.end)
    }
    if (c < fin) out.add(Bloque(c, fin, nombre = "Libre", color = "#3a4150", libre = true))

    return DiaResult(bloques = out, avisos = avisos)
}

// ─── Formato de tiempos ───────────────────────────────────────────────────────

fun fmtHM(min: Int): String {
    val h = min / 60; val m = min % 60
    return "${h.toString().padStart(2, '0')}:${m.toString().padStart(2, '0')}"
}

fun fmtDur(min: Int): String {
    val h = min / 60; val m = min % 60
    return if (h > 0) "${h}h${if (m > 0) " ${m}m" else ""}" else "${m}m"
}

fun hmToMin(s: String): Int? {
    val match = Regex("""^(\d{1,2}):(\d{2})$""").find(s.trim()) ?: return null
    return match.groupValues[1].toInt() * 60 + match.groupValues[2].toInt()
}

fun minToClock(min: Int): String {
    val h = min / 60; val m = min % 60
    return "$h:${m.toString().padStart(2, '0')}"
}
