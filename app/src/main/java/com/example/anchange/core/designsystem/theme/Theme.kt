package com.example.anchange.core.designsystem.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable

private val MaterialLightScheme = lightColorScheme(
    primary = LightColorTokens.primary,
    onPrimary = LightColorTokens.onPrimary,
    primaryContainer = LightColorTokens.primaryContainer,
    onPrimaryContainer = LightColorTokens.onPrimaryContainer,
    secondary = LightColorTokens.secondary,
    onSecondary = LightColorTokens.onSecondary,
    secondaryContainer = LightColorTokens.secondaryContainer,
    onSecondaryContainer = LightColorTokens.onSecondaryContainer,
    background = LightColorTokens.background,
    onBackground = LightColorTokens.onBackground,
    surface = LightColorTokens.surface,
    onSurface = LightColorTokens.onSurface,
    surfaceVariant = LightColorTokens.surfaceVariant,
    onSurfaceVariant = LightColorTokens.onSurfaceVariant,
    outline = LightColorTokens.outline,
    outlineVariant = LightColorTokens.outlineVariant,
    error = LightColorTokens.error,
    onError = LightColorTokens.onError
)

private val MaterialDarkScheme = darkColorScheme(
    primary = DarkColorTokens.primaryAccent,
    onPrimary = DarkColorTokens.primary,
    primaryContainer = DarkColorTokens.primaryContainer,
    onPrimaryContainer = DarkColorTokens.onPrimaryContainer,
    secondary = DarkColorTokens.secondary,
    onSecondary = DarkColorTokens.onSecondary,
    secondaryContainer = DarkColorTokens.secondaryContainer,
    onSecondaryContainer = DarkColorTokens.onSecondaryContainer,
    background = DarkColorTokens.background,
    onBackground = DarkColorTokens.onBackground,
    surface = DarkColorTokens.surface,
    onSurface = DarkColorTokens.onSurface,
    surfaceVariant = DarkColorTokens.surfaceVariant,
    onSurfaceVariant = DarkColorTokens.onSurfaceVariant,
    outline = DarkColorTokens.outline,
    outlineVariant = DarkColorTokens.outlineVariant,
    error = DarkColorTokens.error,
    onError = DarkColorTokens.onError
)

@Composable
fun AnChangeTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colors = if (darkTheme) DarkColorTokens else LightColorTokens
    val materialScheme = if (darkTheme) MaterialDarkScheme else MaterialLightScheme

    CompositionLocalProvider(
        LocalAnChangeColors provides colors
    ) {
        MaterialTheme(
            colorScheme = materialScheme,
            typography = AnChangeTypography,
            shapes = AnChangeShapes,
            content = content
        )
    }
}

object AnChangeTheme {
    val colors: AnChangeColors
        @Composable
        @ReadOnlyComposable
        get() = LocalAnChangeColors.current

    val typography = AnChangeTypography
    val spacing = SpacingTokens
    val shapes = ShapeTokens
}
