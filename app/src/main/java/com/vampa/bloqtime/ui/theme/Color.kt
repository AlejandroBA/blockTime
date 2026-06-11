package com.vampa.bloqtime.ui.theme

import androidx.compose.ui.graphics.Color

val BgColor       = Color(0xFF13151B)
val SurfaceColor  = Color(0xFF1B1E26)
val Surface2Color = Color(0xFF232732)
val LineColor     = Color(0xFF2C313D)
val TextColor     = Color(0xFFE7E9F0)
val MutedColor    = Color(0xFF8B93A7)
val AccentColor   = Color(0xFFE0A458)
val DangerColor   = Color(0xFFD98A8A)
val AccentOnColor = Color(0xFF1A1206)

fun String.toColor(): Color = try {
    Color(android.graphics.Color.parseColor(this))
} catch (e: Exception) {
    Color.Gray
}
