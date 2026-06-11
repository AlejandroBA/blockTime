package com.vampa.bloqtime.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.vampa.bloqtime.data.Bloque
import com.vampa.bloqtime.data.DiaResult
import com.vampa.bloqtime.data.Settings
import com.vampa.bloqtime.data.fmtDur
import com.vampa.bloqtime.data.fmtHM
import com.vampa.bloqtime.ui.theme.*
import kotlinx.coroutines.delay
import java.util.Calendar

@Composable
fun DiaScreen(
    diaActual: DiaResult?,
    settings: Settings,
    generando: Boolean = false,
    onGenerar: () -> Unit,
    onRegen: () -> Unit,
    onEmpezar: () -> Unit,
    onTogglePin: (Bloque) -> Unit,
    isPinned: (Bloque) -> Boolean
) {
    var ahoraMin by remember {
        mutableStateOf(Calendar.getInstance().let { it.get(Calendar.HOUR_OF_DAY) * 60 + it.get(Calendar.MINUTE) })
    }
    LaunchedEffect(Unit) {
        while (true) {
            delay(60_000L)
            val cal = Calendar.getInstance()
            ahoraMin = cal.get(Calendar.HOUR_OF_DAY) * 60 + cal.get(Calendar.MINUTE)
        }
    }

    Column(Modifier.fillMaxSize()) {

        // ─── Botones ──────────────────────────────────────────────────────────
        Row(
            modifier              = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Button(
                onClick  = onGenerar,
                enabled  = !generando,
                colors   = ButtonDefaults.buttonColors(containerColor = AccentColor, contentColor = AccentOnColor),
                shape    = RoundedCornerShape(10.dp)
            ) {
                Box(Modifier.size(16.dp), contentAlignment = Alignment.Center) {
                    if (generando) CircularProgressIndicator(Modifier.fillMaxSize(), color = AccentOnColor, strokeWidth = 2.dp)
                }
                Spacer(Modifier.width(8.dp))
                Text("Generar día", fontWeight = FontWeight.SemiBold)
            }

            if (diaActual != null) {
                Button(
                    onClick = onRegen,
                    colors  = ButtonDefaults.buttonColors(containerColor = Surface2Color, contentColor = TextColor),
                    shape   = RoundedCornerShape(10.dp)
                ) { Text("Otra versión", fontWeight = FontWeight.SemiBold) }

                if (diaActual.bloques.any { !it.libre }) {
                    Button(
                        onClick = onEmpezar,
                        colors  = ButtonDefaults.buttonColors(containerColor = Surface2Color, contentColor = TextColor),
                        shape   = RoundedCornerShape(10.dp)
                    ) { Text("Empezar →", fontWeight = FontWeight.SemiBold) }
                }
            }

        }

        if (diaActual == null) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text(
                    "Generá un día a partir de tus franjas.\nCada vez sale distinto dentro de tus reglas.",
                    color     = MutedColor,
                    fontSize  = 14.sp,
                    textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                    modifier  = Modifier.padding(32.dp)
                )
            }
        } else {
            LazyColumn(
                contentPadding      = PaddingValues(horizontal = 16.dp, vertical = 4.dp),
                verticalArrangement = Arrangement.spacedBy(0.dp)
            ) {
                items(diaActual.avisos, key = { it }) { aviso ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 8.dp)
                            .clip(RoundedCornerShape(10.dp))
                            .background(Color(0x1FD98A8A))
                            .border(1.dp, Color(0x66D98A8A), RoundedCornerShape(10.dp))
                            .padding(horizontal = 13.dp, vertical = 10.dp)
                    ) {
                        Text("⚠ $aviso", color = Color(0xFFE9B3B3), fontSize = 13.sp)
                    }
                }

                items(diaActual.bloques, key = { it.start }) { bloque ->
                    val pinned    = isPinned(bloque)
                    val isPast    = bloque.end <= ahoraMin
                    val isCurrent = !bloque.libre && bloque.start <= ahoraMin && ahoraMin < bloque.end

                    TimelineRow(
                        bloque    = bloque,
                        pinned    = pinned,
                        isPast    = isPast,
                        isCurrent = isCurrent,
                        showTime  = settings.showHorario,
                        showDur   = settings.showDuracion,
                        onClick   = { if (!bloque.libre) onTogglePin(bloque) }
                    )
                }
            }
        }
    }

}

@Composable
private fun TimelineRow(
    bloque: Bloque,
    pinned: Boolean,
    isPast: Boolean,
    isCurrent: Boolean,
    showTime: Boolean,
    showDur: Boolean,
    onClick: () -> Unit
) {
    val alpha = if (isPast) 0.28f else 1f

    Row(
        modifier              = Modifier
            .fillMaxWidth()
            .padding(bottom = 7.dp),
        verticalAlignment     = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        if (showTime) {
            Text(
                "${fmtHM(bloque.start)}–${fmtHM(bloque.end)}",
                color      = MutedColor.copy(alpha = alpha),
                fontSize   = 12.sp,
                fontFamily = FontFamily.Monospace,
                modifier   = Modifier.width(96.dp)
            )
        }

        val barModifier = Modifier
            .weight(1f)
            .clip(RoundedCornerShape(9.dp))
            .then(
                if (bloque.libre) Modifier
                    .background(SurfaceColor.copy(alpha = alpha))
                    .border(1.dp, LineColor.copy(alpha = alpha), RoundedCornerShape(9.dp))
                else Modifier.background(bloque.color.toColor().copy(alpha = alpha))
            )
            .then(
                if (pinned) Modifier.border(2.dp, Color.White.copy(alpha = 0.45f * alpha), RoundedCornerShape(9.dp))
                else Modifier
            )
            .then(
                if (isCurrent) Modifier.border(BorderStroke(4.dp, Color.White.copy(alpha = 0.55f)), RoundedCornerShape(9.dp))
                else Modifier
            )
            .clickable(
                enabled           = !bloque.libre,
                indication        = null,
                interactionSource = remember { MutableInteractionSource() }
            ) { onClick() }
            .padding(horizontal = 14.dp, vertical = 11.dp)

        Row(
            modifier              = barModifier,
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment     = Alignment.CenterVertically
        ) {
            Row(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
                Text(
                    bloque.nombre,
                    color      = if (bloque.libre) MutedColor.copy(alpha = alpha) else Color(0xFF10131A).copy(alpha = alpha),
                    fontWeight = if (bloque.libre) FontWeight.Normal else FontWeight.SemiBold,
                    fontSize   = 14.sp
                )
                if (pinned) {
                    Text("fijo", color = Color(0xFF10131A).copy(alpha = 0.5f * alpha), fontSize = 11.sp)
                }
            }
            if (showDur) {
                Text(
                    fmtDur(bloque.end - bloque.start),
                    color      = if (bloque.libre) MutedColor.copy(alpha = alpha)
                                 else Color(0xFF10131A).copy(alpha = 0.7f * alpha),
                    fontFamily = FontFamily.Monospace,
                    fontWeight = FontWeight.Bold,
                    fontSize   = 12.sp
                )
            }
        }
    }
}
