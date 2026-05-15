package com.example.budakattu_sante.ui.theme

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

private val DarkColorScheme = darkColorScheme(
    primary = EarthGreen80,
    secondary = EarthBrown80,
    tertiary = Sand80,
    background = DeepBrown,
    surface = DeepBrown,
    onPrimary = DeepBrown,
    onSecondary = DeepBrown,
    onTertiary = DeepBrown,
    onBackground = LightEarth,
    onSurface = LightEarth
)

private val LightColorScheme = lightColorScheme(
    primary = EarthGreen40,
    secondary = EarthBrown40,
    tertiary = Sand40,
    background = LightEarth,
    surface = LightEarth,
    onPrimary = LightEarth,
    onSecondary = LightEarth,
    onTertiary = LightEarth,
    onBackground = DeepBrown,
    onSurface = DeepBrown
)

@Composable
fun Budakattu_SanteTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is disabled by default to keep the earthy theme
    dynamicColor: Boolean = false,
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