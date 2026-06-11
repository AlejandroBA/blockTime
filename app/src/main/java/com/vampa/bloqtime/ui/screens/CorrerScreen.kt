package com.vampa.bloqtime.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.vampa.bloqtime.data.DoneTally
import com.vampa.bloqtime.data.RunState
import com.vampa.bloqtime.data.Settings
import com.vampa.bloqtime.data.fmtDur
import com.vampa.bloqtime.ui.theme.*

@Composable
fun CorrerScreen(
    runState: RunState?,
    doneTally: DoneTally?,
    settings: Settings,
    onListo: () -> Unit,
    onConfirmar: (String) -> Unit,
    onPause: () -> Unit,
    onGoToDia: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 20.dp),
        contentAlignment = Alignment.Center
    ) {
        when {
            runState != null && runState.esperandoConfirm && runState.actual != null ->
                ConfirmacionView(bloque = runState.actual, nextNombre = runState.cola.firstOrNull()?.nombre, onConfirmar = onConfirmar)

            runState != null && runState.actual != null ->
                ActiveRunView(run = runState, settings = settings, onListo = onListo, onPause = onPause)

            doneTally != null ->
                TallyView(tally = doneTally)

            else ->
                EmptyRunView(onGoToDia = onGoToDia)
        }
    }
}

// ─── Vista activa ─────────────────────────────────────────────────────────────

@Composable
private fun ActiveRunView(run: RunState, settings: Settings, onListo: () -> Unit, onPause: () -> Unit) {
    val actual = run.actual ?: return
    val blockColor = actual.color.toColor()
    val progress = if (run.totalSeg > 0) run.restanteSeg.toFloat() / run.totalSeg.toFloat() else 0f
    val animProg by animateFloatAsState(progress, tween(500), label = "prog")

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(0.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        // Eyebrow
        Text(
            "AHORA",
            color = MutedColor,
            fontSize = 12.sp,
            fontWeight = FontWeight.SemiBold,
            letterSpacing = 1.5.sp
        )

        Spacer(Modifier.height(10.dp))

        // Nombre del bloque
        Text(
            actual.nombre,
            color = blockColor,
            fontSize = 34.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
            lineHeight = 38.sp
        )

        Spacer(Modifier.height(20.dp))

        if (settings.showCuenta) {
            // Modo preciso: reloj grande + barra fina
            val s = run.restanteSeg
            val mm = s / 60; val ss = s % 60
            Text(
                "${mm.toString().padStart(2, '0')}:${ss.toString().padStart(2, '0')}",
                color = TextColor,
                fontSize = 72.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.Monospace,
                lineHeight = 72.sp
            )
            Spacer(Modifier.height(26.dp))
            ProgressBar(progress = animProg, color = blockColor, height = 8.dp)
        } else {
            // Modo ambiente: barra ancha
            AmbientBar(progress = animProg, color = blockColor)
            Spacer(Modifier.height(20.dp))
            // Ribbon de bloques siguientes
            if (run.cola.isNotEmpty()) {
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    contentPadding = PaddingValues(horizontal = 4.dp)
                ) {
                    items(run.cola.take(5)) { b ->
                        Row(
                            modifier = Modifier
                                .clip(CircleShape)
                                .background(SurfaceColor)
                                .border(1.dp, LineColor, CircleShape)
                                .padding(start = 8.dp, end = 12.dp, top = 5.dp, bottom = 5.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(7.dp)
                        ) {
                            Box(Modifier.size(10.dp).clip(RoundedCornerShape(3.dp)).background(b.color.toColor()))
                            Text(b.nombre, color = TextColor, fontSize = 13.sp)
                        }
                    }
                }
            }
        }

        Spacer(Modifier.height(22.dp))

        // Siguiente bloque
        val sig = run.cola.firstOrNull()
        Text(
            if (sig != null) "Sigue: ${sig.nombre}${if (settings.showDuracion) " · ${fmtDur(sig.end - sig.start)}" else ""}"
            else "Es el último bloque",
            color = MutedColor,
            fontSize = 14.sp,
            textAlign = TextAlign.Center
        )

        Spacer(Modifier.height(30.dp))

        // Controles
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            OutlinedButton(
                onClick = onPause,
                shape  = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = TextColor),
                border = BorderStroke(1.dp, LineColor)
            ) { Text(if (run.pausado) "Reanudar" else "Pausar", fontWeight = FontWeight.SemiBold) }

            Button(
                onClick = onListo,
                colors  = ButtonDefaults.buttonColors(containerColor = AccentColor, contentColor = AccentOnColor),
                shape   = RoundedCornerShape(10.dp)
            ) { Text("Listo, terminé", fontWeight = FontWeight.SemiBold) }
        }
    }
}

@Composable
private fun AmbientBar(progress: Float, color: Color) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(72.dp)
            .clip(RoundedCornerShape(14.dp))
            .background(Surface2Color)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth(maxOf(0f, progress))
                .fillMaxHeight()
                .clip(RoundedCornerShape(11.dp))
                .background(color)
        )
    }
}

@Composable
private fun ProgressBar(progress: Float, color: Color, height: androidx.compose.ui.unit.Dp) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(height)
            .clip(RoundedCornerShape(99.dp))
            .background(Surface2Color)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth(maxOf(0f, progress))
                .fillMaxHeight()
                .clip(RoundedCornerShape(99.dp))
                .background(color)
        )
    }
}

// ─── Confirmación ─────────────────────────────────────────────────────────────

@Composable
private fun ConfirmacionView(
    bloque: com.vampa.bloqtime.data.Bloque,
    nextNombre: String?,
    onConfirmar: (String) -> Unit
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(0.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Text("TERMINÓ EL BLOQUE", color = MutedColor, fontSize = 12.sp, fontWeight = FontWeight.SemiBold, letterSpacing = 1.5.sp)
        Spacer(Modifier.height(10.dp))
        Text(bloque.nombre, color = bloque.color.toColor(), fontSize = 34.sp, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)
        Spacer(Modifier.height(28.dp))
        Text("¿Lo hiciste?", color = TextColor, fontSize = 22.sp, fontWeight = FontWeight.SemiBold)
        Spacer(Modifier.height(28.dp))
        Column(verticalArrangement = Arrangement.spacedBy(10.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Button(
                onClick = { onConfirmar("hecho") },
                modifier = Modifier.fillMaxWidth(0.75f),
                colors  = ButtonDefaults.buttonColors(containerColor = AccentColor, contentColor = AccentOnColor),
                shape   = RoundedCornerShape(10.dp)
            ) { Text("Sí, lo hice", fontWeight = FontWeight.SemiBold) }

            OutlinedButton(
                onClick = { onConfirmar("medias") },
                modifier = Modifier.fillMaxWidth(0.75f),
                shape   = RoundedCornerShape(10.dp),
                colors  = ButtonDefaults.outlinedButtonColors(contentColor = TextColor),
                border  = BorderStroke(1.dp, LineColor)
            ) { Text("A medias", fontWeight = FontWeight.SemiBold) }

            TextButton(
                onClick = { onConfirmar("no") },
                modifier = Modifier.fillMaxWidth(0.75f)
            ) { Text("No", color = MutedColor, fontWeight = FontWeight.SemiBold) }
        }
        Spacer(Modifier.height(26.dp))
        Text(
            if (nextNombre != null) "Sigue: $nextNombre" else "Era el último bloque",
            color = MutedColor,
            fontSize = 14.sp
        )
    }
}

// ─── Resumen final ────────────────────────────────────────────────────────────

@Composable
private fun TallyView(tally: DoneTally) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text("Terminaste el día.", color = TextColor, fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(16.dp))
        Row(verticalAlignment = Alignment.Bottom) {
            Text(
                "${tally.hechos}",
                color = TextColor,
                fontSize = 58.sp,
                fontWeight = FontWeight.Bold,
                lineHeight = 58.sp
            )
            Text(
                "/${tally.total}",
                color = MutedColor,
                fontSize = 32.sp,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.padding(bottom = 6.dp)
            )
        }
        Text("bloques cumplidos", color = MutedColor, fontSize = 14.sp)
        if (tally.medias > 0 || tally.no > 0) {
            val partes = buildList {
                if (tally.medias > 0) add("${tally.medias} a medias")
                if (tally.no > 0)     add("${tally.no} sin hacer")
            }
            Text(partes.joinToString(" · "), color = MutedColor, fontSize = 13.sp)
        }
    }
}

// ─── Estado vacío ─────────────────────────────────────────────────────────────

@Composable
private fun EmptyRunView(onGoToDia: () -> Unit) {
    Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Text(
            "Generá y empezá un día desde la pestaña Hoy.",
            color = MutedColor,
            fontSize = 14.sp,
            textAlign = TextAlign.Center
        )
        OutlinedButton(
            onClick = onGoToDia,
            shape   = RoundedCornerShape(10.dp),
            colors  = ButtonDefaults.outlinedButtonColors(contentColor = TextColor),
            border  = BorderStroke(1.dp, LineColor)
        ) { Text("Ir a Hoy →", fontWeight = FontWeight.SemiBold) }
    }
}
