package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

private val DarkColorScheme = darkColorScheme(
    primary = SparkOrange,
    onPrimary = TextOnDark,
    primaryContainer = SparkCrimson.copy(alpha = 0.22f),
    onPrimaryContainer = TextOnDark,
    secondary = CampusMint,
    onSecondary = DeepForestSurface,
    secondaryContainer = DeepForest,
    onSecondaryContainer = CampusMint,
    tertiary = AcidLime,
    onTertiary = TextOnLight,
    background = ObsidianBg,
    onBackground = TextOnDark,
    surface = ObsidianSurface,
    onSurface = TextOnDark,
    surfaceVariant = ObsidianSurfaceElevated,
    onSurfaceVariant = TextSecondaryDark,
    outline = ObsidianCardBorder,
    error = SparkRed,
    onError = TextOnDark
)

private val LightColorScheme = lightColorScheme(
    primary = SparkCrimson,
    onPrimary = LightSurface,
    primaryContainer = SparkOrange.copy(alpha = 0.14f),
    onPrimaryContainer = SparkCrimson,
    secondary = DeepForest,
    onSecondary = LightSurface,
    secondaryContainer = CampusMint.copy(alpha = 0.28f),
    onSecondaryContainer = DeepForestSurface,
    tertiary = SparkOrange,
    onTertiary = LightSurface,
    background = LightBg,
    onBackground = TextOnLight,
    surface = LightSurface,
    onSurface = TextOnLight,
    surfaceVariant = LightSurfaceVariant,
    onSurfaceVariant = TextSecondaryLight,
    outline = LightBorder,
    error = SparkRed,
    onError = LightSurface
)

val CodeSparkShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun TheCodeSparkTheme(
    darkTheme: Boolean = true,
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    MaterialTheme(
        colorScheme = colorScheme,
        typography = CodeSparkTypography,
        shapes = CodeSparkShapes,
        content = content
    )
}
