package com.vampa.bloqtime

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.vampa.bloqtime.data.Settings
import com.vampa.bloqtime.ui.screens.CorrerScreen
import com.vampa.bloqtime.ui.screens.DiaScreen
import com.vampa.bloqtime.ui.screens.FranjasScreen
import com.vampa.bloqtime.ui.theme.*

class MainActivity : ComponentActivity() {
    private val vm: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            BloqtimeTheme {
                val state by vm.state.collectAsState()
                BloqtimeApp(state = state, vm = vm)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BloqtimeApp(state: UiState, vm: MainViewModel) {
    var settingsOpen by remember { mutableStateOf(false) }

    // Flows separados: el timer solo recompone CorrerScreen
    val runState by vm.runState.collectAsState()
    val doneTally by vm.doneTally.collectAsState()

    Scaffold(
        containerColor = BgColor,
        topBar = {
            Column {
                TopAppBar(
                    title = {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Text("Bloques", fontWeight = FontWeight.Bold, fontSize = 22.sp, color = TextColor)
                            Text("deja el reloj, vive en bloques", color = MutedColor, fontSize = 12.sp)
                        }
                    },
                    actions = {
                        IconButton(onClick = { settingsOpen = true }) {
                            Icon(Icons.Default.Menu, contentDescription = "Ajustes", tint = TextColor)
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(containerColor = BgColor)
                )
                BloqtimeTabs(selected = state.selectedTab, onSelect = vm::setTab)
            }
        }
    ) { padding ->
        AnimatedContent(
            targetState    = state.selectedTab,
            transitionSpec = { fadeIn(tween(120)) togetherWith fadeOut(tween(80)) },
            modifier       = Modifier.padding(padding).fillMaxSize(),
            label          = "tab"
        ) { tab ->
            when (tab) {
                0 -> FranjasScreen(
                    mode                   = state.bibliotecaMode,
                    franjaNombre           = state.franjaNombre,
                    franjaWStart           = state.franjaWStart,
                    franjaWEnd             = state.franjaWEnd,
                    actividades            = state.actividades,
                    rutinaItems            = state.rutinaItems,
                    rutinaNombre           = state.rutinaNombre,
                    rutinaPresets          = state.rutinaPresets,
                    franjas                = state.franjas,
                    generando              = state.generando,
                    onSetMode              = vm::setBibliotecaMode,
                    onSetFranjaNombre      = vm::setFranjaNombre,
                    onSetFranjaWStart      = vm::setFranjaWStart,
                    onSetFranjaWEnd        = vm::setFranjaWEnd,
                    onSetRutinaNombre      = vm::setRutinaNombre,
                    onAddBloque            = vm::addActividad,
                    onDeleteBloque         = vm::deleteActividad,
                    onUpdateBloque         = vm::updateActividad,
                    onCycleColorBloque     = vm::cycleColor,
                    onGuardarFranja        = vm::guardarFranja,
                    onGuardarRutina        = vm::guardarRutina,
                    onCargarRutina         = vm::cargarRutina,
                    onEliminarRutina       = vm::eliminarRutina,
                    onEliminarFranja       = vm::eliminarFranja,
                    onAddBloqueARutina     = vm::addBloqueARutina,
                    onCargarFranjaEnRutina = vm::cargarFranjaEnRutina,
                    onRemoveRutinaItem     = vm::removeRutinaItem,
                    onUpdateBloqueEnRutina = vm::updateBloqueEnRutina,
                    onLimpiar              = vm::limpiarBiblioteca,
                    onGenerarHoy           = { vm.generarHoy(true); vm.setTab(1) },
                    onCargarEjemplo        = vm::cargarEjemplo
                )

                1 -> DiaScreen(
                    diaActual   = state.diaActual,
                    settings    = state.settings,
                    generando   = state.generando,
                    onGenerar   = { vm.generarHoy(true) },
                    onRegen     = { vm.generarHoy(false) },
                    onEmpezar   = { vm.empezarRun() },
                    onTogglePin = vm::togglePin,
                    isPinned    = vm::isPinned
                )
                2 -> CorrerScreen(
                    runState    = runState,
                    doneTally   = doneTally,
                    settings    = state.settings,
                    onListo     = vm::listoAntes,
                    onConfirmar = vm::confirmarBloque,
                    onPause     = vm::togglePause,
                    onGoToDia   = { vm.setTab(1) }
                )
            }
        }
    }


    if (settingsOpen) {
        SettingsSheet(
            settings  = state.settings,
            onDismiss = { settingsOpen = false },
            onUpdate  = vm::updateSettings
        )
    }
}

@Composable
fun BloqtimeTabs(selected: Int, onSelect: (Int) -> Unit) {
    val tabs = listOf("Biblioteca", "Hoy", "En curso")
    Row(
        modifier = Modifier
            .padding(horizontal = 16.dp, vertical = 4.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(SurfaceColor)
            .padding(4.dp),
        horizontalArrangement = Arrangement.spacedBy(2.dp)
    ) {
        tabs.forEachIndexed { i, label ->
            val isOn = i == selected
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(9.dp))
                    .background(if (isOn) Surface2Color else androidx.compose.ui.graphics.Color.Transparent)
                    .clickable(
                        indication = null,
                        interactionSource = remember { MutableInteractionSource() }
                    ) { onSelect(i) }
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    label,
                    color = if (isOn) TextColor else MutedColor,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 14.sp
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsSheet(settings: Settings, onDismiss: () -> Unit, onUpdate: (Settings) -> Unit) {
    ModalBottomSheet(onDismissRequest = onDismiss, containerColor = SurfaceColor) {
        Column(Modifier.padding(start = 24.dp, end = 24.dp, bottom = 40.dp)) {
            SettingsSectionLabel("Pantalla")
            SettingsCheckRow("Mostrar horario",  settings.showHorario)  { onUpdate(settings.copy(showHorario  = it)) }
            SettingsCheckRow("Mostrar duración", settings.showDuracion) { onUpdate(settings.copy(showDuracion = it)) }
            SettingsCheckRow("Cuenta regresiva", settings.showCuenta)   { onUpdate(settings.copy(showCuenta   = it)) }
            Spacer(Modifier.height(8.dp))
            SettingsSectionLabel("Al empezar")
            SettingsCheckRow("Sincronizar con la hora actual", settings.syncActivo) {
                onUpdate(settings.copy(syncActivo = it))
            }
        }
    }
}

@Composable
private fun SettingsSectionLabel(text: String) {
    Text(
        text,
        color = MutedColor,
        fontSize = 11.sp,
        fontWeight = FontWeight.SemiBold,
        modifier = Modifier.padding(top = 14.dp, bottom = 10.dp)
    )
}

@Composable
private fun SettingsCheckRow(label: String, checked: Boolean, onChange: (Boolean) -> Unit) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onChange(!checked) }
            .padding(vertical = 4.dp)
    ) {
        Checkbox(
            checked = checked,
            onCheckedChange = onChange,
            colors = CheckboxDefaults.colors(
                checkedColor   = AccentColor,
                checkmarkColor = AccentOnColor
            )
        )
        Spacer(Modifier.width(6.dp))
        Text(label, color = TextColor, fontSize = 14.sp)
    }
}
