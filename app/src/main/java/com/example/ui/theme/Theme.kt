package com.example.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val KidFriendlyColorScheme = lightColorScheme(
    primary = KidsPrimaryBlue,
    onPrimary = Color.White,
    primaryContainer = KidsPrimaryBlueSoft,
    onPrimaryContainer = Color(0xFF1E3A8A),
    secondary = KidsCoral,
    onSecondary = Color.White,
    secondaryContainer = KidsCoralSoft,
    onSecondaryContainer = Color(0xFF9A3412),
    tertiary = KidsTeal,
    onTertiary = Color.White,
    tertiaryContainer = KidsTealSoft,
    onTertiaryContainer = Color(0xFF115E59),
    background = WarmCanvas,
    onBackground = DeepInk,
    surface = PureCardSurface,
    onSurface = DeepInk,
    surfaceVariant = Color(0xFFEEF4FF),
    onSurfaceVariant = MutedSlate,
    outline = SoftBorder
)

@Composable
fun MyApplicationTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = KidFriendlyColorScheme,
        typography = Typography,
        content = content
    )
}
