package com.acronyms.cybersecacronyms.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

// Dracula Theme
private val DraculaColorScheme = darkColorScheme(
    primary = DraculaPurple,
    secondary = DraculaCyan,
    tertiary = DraculaPink,
    background = DraculaBackground,
    surface = DraculaCurrentLine,
    onPrimary = DraculaBackground,
    onSecondary = DraculaBackground,
    onTertiary = DraculaBackground,
    onBackground = DraculaForeground,
    onSurface = DraculaForeground
)

// Palanight Theme
private val PalanightColorScheme = darkColorScheme(
    primary = PalanightPurple,
    secondary = PalanightCyan,
    tertiary = PalanightPink,
    background = PalanightBackground,
    surface = PalanightSurface,
    onPrimary = PalanightBackground,
    onSecondary = PalanightBackground,
    onTertiary = PalanightBackground,
    onBackground = PalanightForeground,
    onSurface = PalanightForeground
)

// Tokyo Night Theme
private val TokyoNightColorScheme = darkColorScheme(
    primary = TokyoPurple,
    secondary = TokyoCyan,
    tertiary = TokyoPink,
    background = TokyoBackground,
    surface = TokyoSurface,
    onPrimary = TokyoBackground,
    onSecondary = TokyoBackground,
    onTertiary = TokyoBackground,
    onBackground = TokyoForeground,
    onSurface = TokyoForeground
)

// Legacy themes (keeping for compatibility)
private val DarkColorScheme = darkColorScheme(
    primary = Purple80,
    secondary = PurpleGrey80,
    tertiary = Pink80
)

private val LightColorScheme = lightColorScheme(
    primary = Purple40,
    secondary = PurpleGrey40,
    tertiary = Pink40
)

@Composable
fun CyberSecAcronymsTheme(
    darkTheme: Boolean = true, // Always use dark themes
    dynamicColor: Boolean = false, // Disable dynamic colors to use our custom themes
    selectedTheme: String = "dracula",
    content: @Composable () -> Unit
) {
    val colorScheme = when (selectedTheme) {
        "dracula" -> DraculaColorScheme
        "palanight" -> PalanightColorScheme
        "tokyo" -> TokyoNightColorScheme
        else -> DraculaColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}