package com.example.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val SportyDarkColorScheme = darkColorScheme(
    primary = PitchNeon,
    onPrimary = DarkNavy,
    secondary = SoccerGold,
    onSecondary = DarkNavy,
    background = DarkNavy,
    onBackground = TextWhite,
    surface = DarkSurface,
    onSurface = TextWhite,
    surfaceVariant = DarkCard,
    onSurfaceVariant = TextGray
)

@Composable
fun MyApplicationTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = SportyDarkColorScheme,
        typography = Typography,
        content = content
    )
}
