package com.example.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme = darkColorScheme(
    primary = NaturalOliveLight,
    onPrimary = NaturalDarkBackground,
    primaryContainer = NaturalOliveDark,
    onPrimaryContainer = NaturalSageLight,
    secondary = NaturalEarthLight,
    onSecondary = Color.Black,
    secondaryContainer = Color(0xFF3B2E21),
    onSecondaryContainer = NaturalEarthLight,
    tertiary = NaturalOchre,
    onTertiary = Color.Black,
    background = NaturalDarkBackground,
    onBackground = NaturalDarkTextPrimary,
    surface = NaturalDarkSurface,
    onSurface = NaturalDarkTextPrimary,
    surfaceVariant = NaturalDarkSurfaceVariant,
    onSurfaceVariant = NaturalDarkTextSecondary,
    outline = NaturalDarkBorder
)

private val LightColorScheme = lightColorScheme(
    primary = NaturalOlivePrimary,
    onPrimary = Color.White,
    primaryContainer = NaturalOliveContainer,
    onPrimaryContainer = NaturalTextPrimary,
    secondary = NaturalEarthBrown,
    onSecondary = Color.White,
    secondaryContainer = NaturalSageLight,
    onSecondaryContainer = NaturalTextSecondary,
    tertiary = NaturalOchre,
    onTertiary = Color.White,
    background = NaturalBackground,
    onBackground = NaturalTextPrimary,
    surface = NaturalSurface,
    onSurface = NaturalTextPrimary,
    surfaceVariant = NaturalSurfaceVariant,
    onSurfaceVariant = NaturalTextSecondary,
    outline = NaturalBorder
)

@Composable
fun EcoPulseTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false, // Keep distinctive Natural Tones branding
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}

