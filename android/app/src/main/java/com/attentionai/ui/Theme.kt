package com.attentionai.ui

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val BlueDark = Color(0xFF1B3B7A)
private val Blue = Color(0xFF2E5AAC)
private val BlueBright = Color(0xFF4F82E8)
private val BlueLight = Color(0xFF9EC1FF)
private val BlueSoft = Color(0xFFDCE7FF)

private val LightColors = lightColorScheme(
    primary = Blue,
    onPrimary = Color.White,
    primaryContainer = BlueSoft,
    onPrimaryContainer = BlueDark,
    secondary = Color(0xFF4A6572),
    tertiary = Color(0xFF9C4146),
)

private val DarkColors = darkColorScheme(
    primary = BlueLight,
    onPrimary = Color(0xFF0A1F44),
    primaryContainer = Color(0xFF24467F),
    onPrimaryContainer = BlueSoft,
    secondary = BlueBright,
    tertiary = Color(0xFFFFB3B4),
)

@Composable
fun AttentionTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    // A fixed blue palette, not wallpaper-derived dynamic colours, so the priority
    // tier accents stay consistent across devices.
    val colors = if (darkTheme) DarkColors else LightColors
    MaterialTheme(colorScheme = colors, content = content)
}
