package com.aac.ai_integratedaacapplication.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

import com.aac.ai_integratedaacapplication.ui.theme.SenyOrange
import com.aac.ai_integratedaacapplication.ui.theme.SenyOrangeDeep
import com.aac.ai_integratedaacapplication.ui.theme.SenyWhite
import com.aac.ai_integratedaacapplication.ui.theme.SenyTextDark
import com.aac.ai_integratedaacapplication.ui.theme.SenyTextGray

private val DarkColorScheme = darkColorScheme(
    primary = SenyOrange,
    secondary = SenyOrangeDeep,
    tertiary = SenyOrangeDeep,
    background = Color(0xFF1C1B1F),
    surface = Color(0xFF2D2B30),
    onPrimary = SenyWhite,
    onSecondary = SenyWhite,
    onBackground = SenyWhite,
    onSurface = SenyWhite
)

private val LightColorScheme = lightColorScheme(
    primary = SenyOrange,
    secondary = SenyOrangeDeep,
    tertiary = SenyOrangeDeep,
    background = SenyWhite,
    surface = SenyWhite,
    onPrimary = SenyWhite,
    onSecondary = SenyWhite,
    onBackground = SenyTextDark,
    onSurface = SenyTextDark,
    onSurfaceVariant = SenyTextGray
)

@Composable
fun AIIntegratedAACApplicationTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}