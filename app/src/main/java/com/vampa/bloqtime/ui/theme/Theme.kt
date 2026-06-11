package com.vampa.bloqtime.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val DarkColors = darkColorScheme(
    background       = BgColor,
    surface          = SurfaceColor,
    surfaceVariant   = Surface2Color,
    primary          = AccentColor,
    onPrimary        = AccentOnColor,
    onBackground     = TextColor,
    onSurface        = TextColor,
    onSurfaceVariant = MutedColor,
    outline          = LineColor,
    error            = DangerColor
)

@Composable
fun BloqtimeTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = DarkColors,
        typography  = Typography,
        content     = content
    )
}
