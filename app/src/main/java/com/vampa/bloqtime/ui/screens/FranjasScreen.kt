package com.vampa.bloqtime.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.vampa.bloqtime.data.*
import com.vampa.bloqtime.ui.theme.*

// ─── Screen principal ──────────────────────────────────────────────────────────

@Composable
fun FranjasScreen(
    mode: BibliotecaMode,
    franjaNombre: String,
    franjaWStart: Int,
    franjaWEnd: Int,
    actividades: List<Actividad>,
    rutinaItems: List<RutinaItem>,
    rutinaNombre: String,
    rutinaPresets: List<RutinaPreset>,
    franjas: List<Franja>,
    generando: Boolean,
    onSetMode: (BibliotecaMode) -> Unit,
    onSetFranjaNombre: (String) -> Unit,
    onSetFranjaWStart: (Int) -> Unit,
    onSetFranjaWEnd: (Int) -> Unit,
    onAddBloque: () -> Unit,
    onDeleteBloque: (String) -> Unit,
    onUpdateBloque: (Actividad) -> Unit,
    onCycleColorBloque: (String) -> Unit,
    onSetRutinaNombre: (String) -> Unit,
    onGuardarFranja: () -> Unit,
    onGuardarRutina: () -> Unit,
    onCargarRutina: (String) -> Unit,
    onEliminarRutina: (String) -> Unit,
    onEliminarFranja: (String) -> Unit,
    onAddBloqueARutina: () -> Unit,
    onCargarFranjaEnRutina: (Franja, Boolean) -> Unit,
    onRemoveRutinaItem: (Int) -> Unit,
    onUpdateBloqueEnRutina: (Actividad) -> Unit,
    onLimpiar: () -> Unit,
    onGenerarHoy: () -> Unit,
    onCargarEjemplo: () -> Unit
) {
    var cargarFranjaOpen    by remember { mutableStateOf(false) }
    var rutinasGuardadasOpen by remember { mutableStateOf(false) }

    Column(Modifier.fillMaxSize()) {

        // ─── Toggle ───────────────────────────────────────────────────────────
        ModeToggle(
            mode     = mode,
            onSelect = onSetMode,
            modifier = Modifier
                .padding(horizontal = 16.dp)
                .padding(top = 8.dp, bottom = 4.dp)
                .fillMaxWidth()
        )

        // ─── Contenido ────────────────────────────────────────────────────────
        AnimatedContent(
            targetState    = mode,
            transitionSpec = { fadeIn(tween(120)) togetherWith fadeOut(tween(80)) },
            modifier       = Modifier.weight(1f),
            label          = "mode"
        ) { currentMode ->
        LazyColumn(
            modifier            = Modifier.fillMaxSize(),
            contentPadding      = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            if (currentMode == BibliotecaMode.FRANJA) {
                item {
                    OutlinedTextField(
                        value         = franjaNombre,
                        onValueChange = onSetFranjaNombre,
                        modifier      = Modifier.fillMaxWidth(),
                        placeholder   = { Text("Nombre de la franja…", color = MutedColor, fontSize = 13.sp) },
                        singleLine    = true,
                        textStyle     = TextStyle(fontSize = 14.sp, fontWeight = FontWeight.SemiBold, color = TextColor),
                        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
                        colors        = fieldColors()
                    )
                }
                item {
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        TimeField("Desde", franjaWStart, Modifier.weight(1f)) { onSetFranjaWStart(it) }
                        TimeField("Hasta", franjaWEnd,   Modifier.weight(1f)) { onSetFranjaWEnd(it) }
                    }
                }
                if (actividades.isEmpty()) {
                    item {
                        EmptyHint(
                            text     = "Añadí bloques a esta franja.",
                            linkText = "Cargar ejemplo",
                            onLink   = onCargarEjemplo
                        )
                    }
                } else {
                    item {
                        ActividadList(
                            actividades  = actividades,
                            onDelete     = onDeleteBloque,
                            onUpdate     = onUpdateBloque,
                            onCycleColor = onCycleColorBloque
                        )
                    }
                }
            } else { // RUTINA
                item {
                    OutlinedTextField(
                        value         = rutinaNombre,
                        onValueChange = onSetRutinaNombre,
                        modifier      = Modifier.fillMaxWidth(),
                        placeholder   = { Text("Nombre de la rutina…", color = MutedColor, fontSize = 13.sp) },
                        singleLine    = true,
                        textStyle     = TextStyle(fontSize = 14.sp, fontWeight = FontWeight.SemiBold, color = TextColor),
                        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
                        colors        = fieldColors()
                    )
                }
                if (rutinaItems.isEmpty()) {
                    item {
                        EmptyHint(
                            text     = "Añadí franjas o bloques a esta rutina.",
                            linkText = null,
                            onLink   = {}
                        )
                    }
                } else {
                    itemsIndexed(
                        rutinaItems,
                        key = { _, item ->
                            when (item) {
                                is RutinaItem.GrupoFranja -> "g_${item.franja.id}"
                                is RutinaItem.BloqueLibre -> "b_${item.actividad.id}"
                            }
                        }
                    ) { index, item ->
                        when (item) {
                            is RutinaItem.GrupoFranja -> SwipeToDelete(onDelete = { onRemoveRutinaItem(index) }) {
                                FranjaGrupoCard(
                                    franja   = item.franja,
                                    onRemove = { onRemoveRutinaItem(index) }
                                )
                            }
                            is RutinaItem.BloqueLibre -> SwipeToDelete(onDelete = { onRemoveRutinaItem(index) }) {
                                ActividadCard(
                                    actividad    = item.actividad,
                                    onDelete     = { onRemoveRutinaItem(index) },
                                    onUpdate     = onUpdateBloqueEnRutina,
                                    onCycleColor = {
                                        val idx = PALETTE.indexOf(item.actividad.color)
                                        onUpdateBloqueEnRutina(item.actividad.copy(color = PALETTE[(idx + 1) % PALETTE.size]))
                                    }
                                )
                            }
                        }
                    }
                }
            }
        }
        } // close AnimatedContent

        // ─── Barra inferior ───────────────────────────────────────────────────
        Column(
            modifier            = Modifier.padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment     = Alignment.CenterVertically
            ) {
                TextButton(
                    onClick        = onLimpiar,
                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 6.dp)
                ) {
                    Text("Limpiar", color = DangerColor, fontWeight = FontWeight.SemiBold, fontSize = 13.sp)
                }

                if (mode == BibliotecaMode.FRANJA) {
                    Button(
                        onClick = onAddBloque,
                        colors  = ButtonDefaults.buttonColors(containerColor = Surface2Color, contentColor = TextColor),
                        shape   = RoundedCornerShape(10.dp)
                    ) { Text("+ Bloque", fontWeight = FontWeight.SemiBold) }

                    Button(
                        onClick  = onGuardarFranja,
                        enabled  = actividades.isNotEmpty(),
                        colors   = ButtonDefaults.buttonColors(containerColor = Surface2Color, contentColor = TextColor),
                        shape    = RoundedCornerShape(10.dp)
                    ) { Text("Guardar franja", fontWeight = FontWeight.SemiBold) }
                } else {
                    Button(
                        onClick = onAddBloqueARutina,
                        colors  = ButtonDefaults.buttonColors(containerColor = Surface2Color, contentColor = TextColor),
                        shape   = RoundedCornerShape(10.dp)
                    ) { Text("+ Bloque", fontWeight = FontWeight.SemiBold) }

                    Button(
                        onClick  = { cargarFranjaOpen = true },
                        enabled  = franjas.isNotEmpty(),
                        colors   = ButtonDefaults.buttonColors(containerColor = Surface2Color, contentColor = TextColor),
                        shape    = RoundedCornerShape(10.dp)
                    ) { Text("Franjas", fontWeight = FontWeight.SemiBold) }
                }
            }

            if (mode == BibliotecaMode.RUTINA) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment     = Alignment.CenterVertically
                ) {
                    Button(
                        onClick  = { rutinasGuardadasOpen = true },
                        enabled  = rutinaPresets.isNotEmpty(),
                        colors   = ButtonDefaults.buttonColors(containerColor = Surface2Color, contentColor = TextColor),
                        shape    = RoundedCornerShape(10.dp),
                        modifier = Modifier.weight(1f)
                    ) { Text("Rutinas guardadas", fontWeight = FontWeight.SemiBold) }

                    Button(
                        onClick  = onGuardarRutina,
                        enabled  = rutinaItems.isNotEmpty(),
                        colors   = ButtonDefaults.buttonColors(containerColor = Surface2Color, contentColor = TextColor),
                        shape    = RoundedCornerShape(10.dp),
                        modifier = Modifier.weight(1f)
                    ) { Text("Guardar rutina", fontWeight = FontWeight.SemiBold) }
                }
            }

            Button(
                onClick  = onGenerarHoy,
                modifier = Modifier.fillMaxWidth(),
                enabled  = !generando && if (mode == BibliotecaMode.FRANJA) actividades.isNotEmpty()
                           else rutinaItems.isNotEmpty(),
                colors   = ButtonDefaults.buttonColors(containerColor = AccentColor, contentColor = AccentOnColor),
                shape    = RoundedCornerShape(10.dp)
            ) {
                if (generando) {
                    CircularProgressIndicator(Modifier.size(16.dp), color = AccentOnColor, strokeWidth = 2.dp)
                    Spacer(Modifier.width(8.dp))
                }
                Text("Generar hoy →", fontWeight = FontWeight.SemiBold)
            }

            Spacer(Modifier.height(4.dp))
        }
    }

    if (cargarFranjaOpen) {
        CargarFranjaSheet(
            franjas         = franjas,
            onCargar        = { franja, expandir -> onCargarFranjaEnRutina(franja, expandir); cargarFranjaOpen = false },
            onEliminar      = onEliminarFranja,
            onDismiss       = { cargarFranjaOpen = false }
        )
    }

    if (rutinasGuardadasOpen) {
        RutinasGuardadasSheet(
            presets   = rutinaPresets,
            onCargar  = { id -> onCargarRutina(id); rutinasGuardadasOpen = false },
            onEliminar = onEliminarRutina,
            onDismiss  = { rutinasGuardadasOpen = false }
        )
    }
}

// ─── Toggle de modo ───────────────────────────────────────────────────────────

@Composable
private fun ModeToggle(mode: BibliotecaMode, onSelect: (BibliotecaMode) -> Unit, modifier: Modifier = Modifier) {
    Row(
        modifier = modifier
            .clip(RoundedCornerShape(12.dp))
            .background(SurfaceColor)
            .padding(4.dp)
    ) {
        listOf(BibliotecaMode.FRANJA to "Franja", BibliotecaMode.RUTINA to "Rutina").forEach { (m, label) ->
            val isOn = mode == m
            Box(
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(9.dp))
                    .background(if (isOn) Surface2Color else Color.Transparent)
                    .clickable(indication = null, interactionSource = remember { MutableInteractionSource() }) { onSelect(m) }
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    label,
                    color      = if (isOn) TextColor else MutedColor,
                    fontWeight = FontWeight.SemiBold,
                    fontSize   = 14.sp
                )
            }
        }
    }
}

// ─── Estado vacío ─────────────────────────────────────────────────────────────

@Composable
private fun EmptyHint(text: String, linkText: String?, onLink: () -> Unit) {
    Column(
        modifier            = Modifier
            .fillMaxWidth()
            .padding(vertical = 48.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(text, color = MutedColor, fontSize = 14.sp, textAlign = TextAlign.Center)
        if (linkText != null) {
            TextButton(onClick = onLink) {
                Text(linkText, color = AccentColor, fontWeight = FontWeight.SemiBold, fontSize = 13.sp)
            }
        }
    }
}

// ─── Tarjeta de grupo franja (modo Rutina) ────────────────────────────────────

@Composable
private fun FranjaGrupoCard(franja: Franja, onRemove: () -> Unit) {
    OutlinedCard(
        modifier = Modifier.fillMaxWidth(),
        shape    = RoundedCornerShape(14.dp),
        colors   = CardDefaults.outlinedCardColors(containerColor = SurfaceColor),
        border   = BorderStroke(1.dp, AccentColor.copy(alpha = 0.35f))
    ) {
        Row(
            modifier              = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 12.dp),
            verticalAlignment     = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Column(Modifier.weight(1f)) {
                Text(franja.nombre, color = TextColor, fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
                Text(
                    "${minToClock(franja.wStart)} – ${minToClock(franja.wEnd)} · ${franja.actividades.size} bloque${if (franja.actividades.size != 1) "s" else ""}",
                    color    = MutedColor,
                    fontSize = 12.sp
                )
            }
            IconButton(onClick = onRemove, modifier = Modifier.size(32.dp)) {
                Icon(Icons.Default.Close, contentDescription = "Quitar", tint = DangerColor, modifier = Modifier.size(16.dp))
            }
        }
    }
}

// ─── Sheet para cargar franja en rutina ──────────────────────────────────────

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun CargarFranjaSheet(
    franjas: List<Franja>,
    onCargar: (Franja, Boolean) -> Unit,
    onEliminar: (String) -> Unit,
    onDismiss: () -> Unit
) {
    ModalBottomSheet(
        onDismissRequest = onDismiss,
        containerColor   = SurfaceColor,
        tonalElevation   = 0.dp
    ) {
        Column(
            modifier            = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp)
                .padding(bottom = 48.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text("Franjas guardadas", color = MutedColor, fontSize = 11.sp, fontWeight = FontWeight.SemiBold)
            Spacer(Modifier.height(4.dp))
            franjas.forEach { franja ->
                Row(
                    modifier              = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(10.dp))
                        .background(BgColor)
                        .padding(start = 14.dp, end = 4.dp, top = 8.dp, bottom = 8.dp),
                    verticalAlignment     = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Column(Modifier.weight(1f)) {
                        Text(franja.nombre, color = TextColor, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
                        Text(
                            "${minToClock(franja.wStart)} – ${minToClock(franja.wEnd)} · ${franja.actividades.size} bloques",
                            color = MutedColor, fontSize = 12.sp
                        )
                    }
                    TextButton(
                        onClick        = { onCargar(franja, false) },
                        contentPadding = PaddingValues(horizontal = 8.dp, vertical = 4.dp)
                    ) { Text("Grupo", color = AccentColor, fontWeight = FontWeight.SemiBold, fontSize = 13.sp) }
                    TextButton(
                        onClick        = { onCargar(franja, true) },
                        contentPadding = PaddingValues(horizontal = 8.dp, vertical = 4.dp)
                    ) { Text("Expandir", color = AccentColor, fontWeight = FontWeight.SemiBold, fontSize = 13.sp) }
                    IconButton(onClick = { onEliminar(franja.id) }, modifier = Modifier.size(32.dp)) {
                        Icon(Icons.Default.Close, contentDescription = "Eliminar", tint = DangerColor, modifier = Modifier.size(15.dp))
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun RutinasGuardadasSheet(
    presets: List<RutinaPreset>,
    onCargar: (String) -> Unit,
    onEliminar: (String) -> Unit,
    onDismiss: () -> Unit
) {
    ModalBottomSheet(
        onDismissRequest = onDismiss,
        containerColor   = SurfaceColor,
        tonalElevation   = 0.dp
    ) {
        Column(
            modifier            = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp)
                .padding(bottom = 48.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text("Rutinas guardadas", color = MutedColor, fontSize = 11.sp, fontWeight = FontWeight.SemiBold)
            Spacer(Modifier.height(4.dp))
            presets.forEach { preset ->
                Row(
                    modifier              = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(10.dp))
                        .background(BgColor)
                        .padding(start = 14.dp, end = 4.dp, top = 8.dp, bottom = 8.dp),
                    verticalAlignment     = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Column(Modifier.weight(1f)) {
                        Text(preset.nombre, color = TextColor, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
                        Text("${preset.items.size} ítem${if (preset.items.size != 1) "s" else ""}",
                            color = MutedColor, fontSize = 12.sp)
                    }
                    TextButton(
                        onClick        = { onCargar(preset.id) },
                        contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp)
                    ) { Text("Cargar", color = AccentColor, fontWeight = FontWeight.SemiBold, fontSize = 13.sp) }
                    IconButton(onClick = { onEliminar(preset.id) }, modifier = Modifier.size(32.dp)) {
                        Icon(Icons.Default.Close, contentDescription = "Eliminar", tint = DangerColor, modifier = Modifier.size(15.dp))
                    }
                }
            }
        }
    }
}

// ─── Lista de actividades (modo Franja) ───────────────────────────────────────

@Composable
private fun ActividadList(
    actividades: List<Actividad>,
    onDelete: (String) -> Unit,
    onUpdate: (Actividad) -> Unit,
    onCycleColor: (String) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        actividades.forEach { act ->
            key(act.id) {
                SwipeToDelete(onDelete = { onDelete(act.id) }) {
                    ActividadCard(
                        actividad    = act,
                        onDelete     = { onDelete(act.id) },
                        onUpdate     = onUpdate,
                        onCycleColor = { onCycleColor(act.id) }
                    )
                }
            }
        }
    }
}

@Composable
private fun ActividadCard(
    actividad: Actividad,
    onDelete: () -> Unit,
    onUpdate: (Actividad) -> Unit,
    onCycleColor: () -> Unit
) {
    var editOpen by remember { mutableStateOf(false) }

    OutlinedCard(
        modifier = Modifier.fillMaxWidth(),
        shape    = RoundedCornerShape(14.dp),
        colors   = CardDefaults.outlinedCardColors(containerColor = SurfaceColor),
        border   = BorderStroke(1.dp, LineColor)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clickable(indication = null, interactionSource = remember { MutableInteractionSource() }) { editOpen = true }
                .padding(12.dp),
            verticalAlignment     = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(22.dp)
                    .clip(RoundedCornerShape(5.dp))
                    .background(actividad.color.toColor())
                    .clickable(indication = null, interactionSource = remember { MutableInteractionSource() }) { onCycleColor() }
            )
            Text(
                text       = actividad.nombre,
                color      = TextColor,
                fontWeight = FontWeight.SemiBold,
                fontSize   = 14.sp,
                maxLines   = 1,
                overflow   = TextOverflow.Ellipsis,
                modifier   = Modifier.weight(1f)
            )
            IconButton(onClick = onDelete, modifier = Modifier.size(32.dp)) {
                Icon(Icons.Default.Close, contentDescription = "Eliminar", tint = DangerColor, modifier = Modifier.size(16.dp))
            }
        }
    }

    if (editOpen) {
        EditActividadSheet(
            actividad = actividad,
            onUpdate  = onUpdate,
            onDismiss = { editOpen = false }
        )
    }
}

// ─── Modal de edición de bloque ───────────────────────────────────────────────

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun EditActividadSheet(
    actividad: Actividad,
    onUpdate: (Actividad) -> Unit,
    onDismiss: () -> Unit
) {
    ModalBottomSheet(
        onDismissRequest = onDismiss,
        containerColor   = SurfaceColor,
        tonalElevation   = 0.dp
    ) {
        Column(
            modifier            = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp)
                .padding(bottom = 52.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                verticalAlignment     = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(26.dp)
                        .clip(RoundedCornerShape(7.dp))
                        .background(actividad.color.toColor())
                        .clickable(indication = null, interactionSource = remember { MutableInteractionSource() }) {
                            val idx = PALETTE.indexOf(actividad.color)
                            onUpdate(actividad.copy(color = PALETTE[(idx + 1) % PALETTE.size]))
                        }
                )
                Text("Editar bloque", color = MutedColor, fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
            }

            InlineTextField(
                value    = actividad.nombre,
                modifier = Modifier.fillMaxWidth(),
                onCommit = { onUpdate(actividad.copy(nombre = it.ifBlank { "Sin nombre" })) }
            )

            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment     = Alignment.CenterVertically
            ) {
                TimeField("Desde", actividad.wStart, Modifier.weight(1f)) { onUpdate(actividad.copy(wStart = it)) }
                TimeField("Hasta", actividad.wEnd,   Modifier.weight(1f)) { onUpdate(actividad.copy(wEnd   = it)) }
                TipoToggle(
                    entera   = actividad.entera,
                    onChange = { entera ->
                        val upd = if (entera)
                            actividad.copy(entera = true, cupoMax = actividad.cupoMin)
                        else actividad.copy(
                            entera = false,
                            bmin   = if (actividad.bmin == 0) 120 else actividad.bmin,
                            bmax   = if (actividad.bmax == 0) 180 else actividad.bmax
                        )
                        onUpdate(upd)
                    }
                )
            }

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                TimeField("Total mín", actividad.cupoMin, Modifier.weight(1f)) {
                    val upd = if (actividad.entera) actividad.copy(cupoMin = it, cupoMax = it)
                              else actividad.copy(cupoMin = it)
                    onUpdate(upd)
                }
                TimeField(
                    label    = "Total máx",
                    minutes  = actividad.cupoMax,
                    modifier = Modifier.weight(1f),
                    enabled  = !actividad.entera
                ) { onUpdate(actividad.copy(cupoMax = it)) }
            }

            if (!actividad.entera) {
                var advExpanded by remember { mutableStateOf(false) }

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable(indication = null, interactionSource = remember { MutableInteractionSource() }) { advExpanded = !advExpanded }
                        .padding(vertical = 2.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Avanzado", color = MutedColor, fontSize = 12.sp, fontWeight = FontWeight.Medium)
                    Spacer(Modifier.weight(1f))
                    Icon(
                        imageVector        = if (advExpanded) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown,
                        contentDescription = null,
                        tint               = MutedColor,
                        modifier           = Modifier.size(16.dp)
                    )
                }

                AnimatedVisibility(visible = advExpanded) {
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            TimeField("Bloque mín", actividad.bmin, Modifier.weight(1f)) { onUpdate(actividad.copy(bmin = it)) }
                            TimeField("Bloque máx", actividad.bmax, Modifier.weight(1f)) { onUpdate(actividad.copy(bmax = it)) }
                        }
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            TimeField("Variable ±", actividad.variable, Modifier.weight(1f)) { onUpdate(actividad.copy(variable = it)) }
                            TimeField(
                                label      = "Último mín",
                                minutes    = if (actividad.bminLast > 0 && actividad.bminLast != actividad.bmin) actividad.bminLast else 0,
                                modifier   = Modifier.weight(1f),
                                allowEmpty = true
                            ) { onUpdate(actividad.copy(bminLast = it)) }
                        }
                        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                            CheckField("Rango abierto", actividad.breach)       { onUpdate(actividad.copy(breach       = it)) }
                            CheckField("Consecutivos",  actividad.consecutivos) { onUpdate(actividad.copy(consecutivos = it)) }
                        }
                    }
                }
            }
        }
    }
}

// ─── Swipe para eliminar ──────────────────────────────────────────────────────

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun SwipeToDelete(onDelete: () -> Unit, content: @Composable () -> Unit) {
    val state = rememberSwipeToDismissBoxState(
        confirmValueChange = { value ->
            if (value == SwipeToDismissBoxValue.EndToStart) onDelete()
            false
        }
    )
    SwipeToDismissBox(
        state                       = state,
        enableDismissFromStartToEnd = false,
        backgroundContent = {
            val bg by animateColorAsState(
                targetValue = if (state.targetValue == SwipeToDismissBoxValue.EndToStart)
                    DangerColor else DangerColor.copy(alpha = 0.45f),
                animationSpec = tween(150),
                label         = "swipe_bg"
            )
            Box(
                modifier         = Modifier
                    .fillMaxSize()
                    .clip(RoundedCornerShape(14.dp))
                    .background(bg),
                contentAlignment = Alignment.CenterEnd
            ) {
                Icon(
                    imageVector        = Icons.Default.Delete,
                    contentDescription = "Eliminar",
                    tint               = Color.White,
                    modifier           = Modifier.padding(end = 18.dp)
                )
            }
        }
    ) { content() }
}

// ─── TimeField ────────────────────────────────────────────────────────────────

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TimeField(
    label: String,
    minutes: Int,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    allowEmpty: Boolean = false,
    onCommit: (Int) -> Unit = {}
) {
    var open by remember { mutableStateOf(false) }

    OutlinedCard(
        modifier = modifier
            .height(56.dp)
            .then(
                if (enabled) Modifier.clickable(
                    indication        = null,
                    interactionSource = remember { MutableInteractionSource() }
                ) { open = true } else Modifier
            ),
        shape  = RoundedCornerShape(8.dp),
        colors = CardDefaults.outlinedCardColors(containerColor = BgColor),
        border = BorderStroke(1.dp, if (enabled) LineColor else LineColor.copy(alpha = 0.3f))
    ) {
        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.CenterStart) {
            Column(Modifier.padding(horizontal = 12.dp)) {
                Text(label, color = if (enabled) MutedColor else MutedColor.copy(alpha = 0.4f), fontSize = 10.sp)
                Text(
                    text       = if (minutes == 0 && allowEmpty) "—" else minToClock(minutes),
                    color      = if (enabled) TextColor else TextColor.copy(alpha = 0.3f),
                    fontSize   = 13.sp,
                    fontFamily = FontFamily.Monospace,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }
    }

    if (open && enabled) {
        TimeInputSheet(
            label      = label,
            initial    = minutes,
            allowEmpty = allowEmpty,
            onDismiss  = { open = false },
            onConfirm  = { v -> onCommit(v); open = false }
        )
    }
}

// ─── TimeInputSheet ───────────────────────────────────────────────────────────

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun TimeInputSheet(
    label: String,
    initial: Int,
    allowEmpty: Boolean,
    onDismiss: () -> Unit,
    onConfirm: (Int) -> Unit
) {
    val initialText    = if (initial == 0 && allowEmpty) "" else minToClock(initial)
    var text           by remember { mutableStateOf(initialText) }
    val focusRequester = remember { FocusRequester() }
    val focusManager   = LocalFocusManager.current

    LaunchedEffect(Unit) { focusRequester.requestFocus() }

    fun commit() {
        if (text.isBlank() && allowEmpty) { onConfirm(0); return }
        hmToMin(text)?.let { onConfirm(it) }
    }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        containerColor   = SurfaceColor,
        tonalElevation   = 0.dp
    ) {
        Column(
            modifier            = Modifier
                .fillMaxWidth()
                .padding(horizontal = 28.dp)
                .padding(bottom = 52.dp),
            verticalArrangement = Arrangement.spacedBy(28.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(label, color = MutedColor, fontSize = 13.sp, fontWeight = FontWeight.SemiBold)

            OutlinedTextField(
                value         = text,
                onValueChange = { text = it },
                modifier      = Modifier
                    .fillMaxWidth()
                    .focusRequester(focusRequester),
                singleLine    = true,
                textStyle     = TextStyle(
                    fontSize   = 40.sp,
                    color      = TextColor,
                    fontFamily = FontFamily.Monospace,
                    fontWeight = FontWeight.Bold,
                    textAlign  = TextAlign.Center
                ),
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Number,
                    imeAction    = ImeAction.Done
                ),
                keyboardActions = KeyboardActions(onDone = { commit(); focusManager.clearFocus() }),
                colors          = fieldColors()
            )

            Row(
                modifier              = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment     = Alignment.CenterVertically
            ) {
                TextButton(onClick = onDismiss) {
                    Text("Cancelar", color = MutedColor, fontWeight = FontWeight.SemiBold, fontSize = 15.sp)
                }
                Button(
                    onClick = ::commit,
                    colors  = ButtonDefaults.buttonColors(containerColor = AccentColor, contentColor = AccentOnColor),
                    shape   = RoundedCornerShape(12.dp),
                    contentPadding = PaddingValues(horizontal = 32.dp, vertical = 14.dp)
                ) {
                    Text("OK", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                }
            }
        }
    }
}

// ─── Componentes auxiliares ───────────────────────────────────────────────────

@Composable
fun InlineTextField(value: String, modifier: Modifier = Modifier, onCommit: (String) -> Unit) {
    var text         by remember(value) { mutableStateOf(value) }
    val focusManager  = LocalFocusManager.current
    OutlinedTextField(
        value           = text,
        onValueChange   = { text = it },
        modifier        = modifier.onFocusChanged { if (!it.isFocused && text != value) onCommit(text) },
        singleLine      = true,
        textStyle       = TextStyle(fontSize = 14.sp, fontWeight = FontWeight.SemiBold, color = TextColor),
        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
        keyboardActions = KeyboardActions(onDone = { onCommit(text); focusManager.clearFocus() }),
        colors          = fieldColors()
    )
}

@Composable
fun TipoToggle(entera: Boolean, onChange: (Boolean) -> Unit) {
    Row(
        modifier = Modifier
            .clip(RoundedCornerShape(7.dp))
            .border(1.dp, LineColor, RoundedCornerShape(7.dp))
    ) {
        TipoBtn("≋", !entera) { onChange(false) }
        TipoBtn("▬", entera)  { onChange(true) }
    }
}

@Composable
private fun TipoBtn(label: String, active: Boolean, onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .background(if (active) Surface2Color else BgColor)
            .clickable(indication = null, interactionSource = remember { MutableInteractionSource() }) { onClick() }
            .padding(horizontal = 10.dp, vertical = 8.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(label, color = if (active) TextColor else MutedColor, fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
    }
}

@Composable
fun CheckField(label: String, checked: Boolean, onChange: (Boolean) -> Unit) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier          = Modifier.clickable { onChange(!checked) }
    ) {
        Checkbox(
            checked         = checked,
            onCheckedChange = onChange,
            modifier        = Modifier.size(20.dp),
            colors          = CheckboxDefaults.colors(
                checkedColor   = AccentColor,
                checkmarkColor = AccentOnColor,
                uncheckedColor = MutedColor
            )
        )
        Spacer(Modifier.width(6.dp))
        Text(label, color = MutedColor, fontSize = 12.sp)
    }
}

@Composable
fun fieldColors() = OutlinedTextFieldDefaults.colors(
    focusedBorderColor      = AccentColor,
    unfocusedBorderColor    = LineColor,
    disabledBorderColor     = LineColor.copy(alpha = 0.3f),
    focusedLabelColor       = AccentColor,
    unfocusedLabelColor     = MutedColor,
    disabledLabelColor      = MutedColor.copy(alpha = 0.3f),
    focusedTextColor        = TextColor,
    unfocusedTextColor      = TextColor,
    disabledTextColor       = TextColor.copy(alpha = 0.3f),
    cursorColor             = AccentColor,
    unfocusedContainerColor = BgColor,
    focusedContainerColor   = BgColor,
    disabledContainerColor  = BgColor
)
