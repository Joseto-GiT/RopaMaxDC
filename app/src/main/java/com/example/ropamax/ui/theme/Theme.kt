package com.example.ropamax.ui.theme

import android.app.Activity
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

// Paleta personalizada para el Tema Oscuro
private val DarkColorScheme = darkColorScheme(
    primary = AccentRed,
    secondary = SecondaryText,
    background = DarkBackground,
    surface = DarkSurface,
    onPrimary = TextOnDark,
    onSecondary = DarkBackground,
    onBackground = TextOnDark,
    onSurface = TextOnDark
)

// Paleta de respaldo para el Tema Claro
private val LightColorScheme = lightColorScheme(
    primary = AccentRed,
    secondary = DarkSurface,
    background = Color.White,
    surface = Color(0xFFF5F5F5), // Un gris muy claro para superficies
    onPrimary = Color.White,
    onSecondary = Color.White,
    onBackground = Color(0xFF1C1B1F),
    onSurface = Color(0xFF1C1B1F)
)

@Composable
fun AutoEliteTheme(
    darkTheme: Boolean = true,
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            // Hacemos que la barra de estado tenga el mismo color que el fondo.
            window.statusBarColor = colorScheme.background.toArgb()
            // Controla si los iconos de la barra de estado son oscuros o claros.
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !darkTheme
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
