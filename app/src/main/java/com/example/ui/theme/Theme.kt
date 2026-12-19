package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.unit.dp

private val JaolorLightColorScheme = lightColorScheme(
    primary = BrandPrimary,
    onPrimary = BrandWhite,
    primaryContainer = BrandLight,
    onPrimaryContainer = BrandDark,
    secondary = BrandSecondary,
    onSecondary = BrandInk,
    secondaryContainer = BrandNavPill,
    onSecondaryContainer = BrandDark,
    tertiary = BrandSuccess,
    onTertiary = BrandWhite,
    tertiaryContainer = BrandSuccessTint,
    onTertiaryContainer = BrandSuccess,
    background = BrandBackground,
    onBackground = BrandInk,
    surface = BrandWhite,
    onSurface = BrandInk,
    surfaceVariant = BrandLight,
    onSurfaceVariant = BrandInkSecondary,
    outline = BrandOutline,
    outlineVariant = BrandLight,
    error = BrandDanger,
    onError = BrandWhite,
    errorContainer = BrandDangerTint,
    onErrorContainer = BrandDanger
)

val JaolorShapes = Shapes(
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(18.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(30.dp)
)

@Composable
fun JaolorKhoiTheme(
    content: @Composable () -> Unit
) {
    val extendedColors = JaolorExtendedColors()
    CompositionLocalProvider(LocalJaolorColors provides extendedColors) {
        MaterialTheme(
            colorScheme = JaolorLightColorScheme,
            typography = Typography,
            shapes = JaolorShapes,
            content = content
        )
    }
}

@Composable
fun MyApplicationTheme(
    darkTheme: Boolean = false,
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    JaolorKhoiTheme(content = content)
}
