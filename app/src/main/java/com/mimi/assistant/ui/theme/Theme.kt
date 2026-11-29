package com.mimi.assistant.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val MimiColorScheme = darkColorScheme(
    primary = NeonBlue,
    onPrimary = Color.Black,
    secondary = NeonPurple,
    onSecondary = Color.White,
    background = Void,
    onBackground = TextHigh,
    surface = Panel,
    onSurface = TextHigh,
    surfaceVariant = PanelRaised,
    onSurfaceVariant = TextMuted,
    outline = Hairline
)

@Composable
fun MimiTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = MimiColorScheme,
        typography = MimiTypography,
        content = content
    )
}
