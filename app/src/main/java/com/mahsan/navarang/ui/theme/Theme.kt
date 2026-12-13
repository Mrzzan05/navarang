package com.mahsan.navarang.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val SkySoft = Color(0xFFEEF6FF)
val CreamWarm = Color(0xFFFFFAF2)
val RosePrimary = Color(0xFFD63031)
val AmberStar = Color(0xFFF59E0B)
val EmeraldGo = Color(0xFF10B981)
val SlateText = Color(0xFF1E293B)
val SlateMuted = Color(0xFF64748B)

private val NavaRangColorScheme = lightColorScheme(
    primary = RosePrimary,
    onPrimary = Color.White,
    secondary = Color(0xFF1D74D2),
    onSecondary = Color.White,
    tertiary = AmberStar,
    background = CreamWarm,
    surface = Color.White,
    onBackground = SlateText,
    onSurface = SlateText
)

@Composable
fun NavaRangTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = NavaRangColorScheme,
        content = content
    )
}
