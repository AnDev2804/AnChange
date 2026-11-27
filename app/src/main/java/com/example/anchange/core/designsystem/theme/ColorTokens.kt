package com.example.anchange.core.designsystem.theme

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

@Immutable
data class AnChangeColors(
    val primary: Color,
    val onPrimary: Color,
    val primaryAccent: Color,
    val primaryContainer: Color,
    val onPrimaryContainer: Color,
    val secondary: Color,
    val onSecondary: Color,
    val secondaryContainer: Color,
    val onSecondaryContainer: Color,
    val background: Color,
    val onBackground: Color,
    val surface: Color,
    val onSurface: Color,
    val surfaceVariant: Color,
    val onSurfaceVariant: Color,
    val cardBackground: Color,
    val cardBorder: Color,
    val outline: Color,
    val outlineVariant: Color,
    val success: Color,
    val onSuccess: Color,
    val successContainer: Color,
    val warning: Color,
    val onWarning: Color,
    val warningContainer: Color,
    val error: Color,
    val onError: Color,
    val isDark: Boolean
)

// Light tokens generated based on Primary #00008B (DarkBlue)
val LightColorTokens = AnChangeColors(
    primary = Color(0xFF00008B),
    onPrimary = Color(0xFFFFFFFF),
    primaryAccent = Color(0xFF00008B),
    primaryContainer = Color(0xFFE4E7FC),
    onPrimaryContainer = Color(0xFF00084D),
    secondary = Color(0xFF1E3A8A),
    onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFFDBEAFE),
    onSecondaryContainer = Color(0xFF1E3A8A),
    background = Color(0xFFF7F8FC),
    onBackground = Color(0xFF0F172A),
    surface = Color(0xFFFFFFFF),
    onSurface = Color(0xFF0F172A),
    surfaceVariant = Color(0xFFEEF2F7),
    onSurfaceVariant = Color(0xFF475569),
    cardBackground = Color(0xFFFFFFFF),
    cardBorder = Color(0xFFE2E8F0),
    outline = Color(0xFFCBD5E1),
    outlineVariant = Color(0xFFE2E8F0),
    success = Color(0xFF059669),
    onSuccess = Color(0xFFFFFFFF),
    successContainer = Color(0xFFDCFCE7),
    warning = Color(0xFFD97706),
    onWarning = Color(0xFFFFFFFF),
    warningContainer = Color(0xFFFEF3C7),
    error = Color(0xFFDC2626),
    onError = Color(0xFFFFFFFF),
    isDark = false
)

// Dark tokens generated based on Primary #000038 (Midnight Navy)
val DarkColorTokens = AnChangeColors(
    primary = Color(0xFF000038),
    onPrimary = Color(0xFFF1F5F9),
    primaryAccent = Color(0xFF818CF8),
    primaryContainer = Color(0xFF0D143D),
    onPrimaryContainer = Color(0xFFD4DAFC),
    secondary = Color(0xFF60A5FA),
    onSecondary = Color(0xFF0F172A),
    secondaryContainer = Color(0xFF1E293B),
    onSecondaryContainer = Color(0xFF93C5FD),
    background = Color(0xFF060914),
    onBackground = Color(0xFFF8FAFC),
    surface = Color(0xFF0D1326),
    onSurface = Color(0xFFF8FAFC),
    surfaceVariant = Color(0xFF151D36),
    onSurfaceVariant = Color(0xFF94A3B8),
    cardBackground = Color(0xFF0D1326),
    cardBorder = Color(0xFF1E294B),
    outline = Color(0xFF26335C),
    outlineVariant = Color(0xFF1B2442),
    success = Color(0xFF10B981),
    onSuccess = Color(0xFF064E3B),
    successContainer = Color(0xFF064E3B),
    warning = Color(0xFFF59E0B),
    onWarning = Color(0xFF78350F),
    warningContainer = Color(0xFF78350F),
    error = Color(0xFFEF4444),
    onError = Color(0xFFFFFFFF),
    isDark = true
)

val LocalAnChangeColors = staticCompositionLocalOf { LightColorTokens }
