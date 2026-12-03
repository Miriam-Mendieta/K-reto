package com.mimera.kreto.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

// 1. Esquema Oscuro (Configurado con colores vibrantes y superficies oscuras)
private val DarkColorScheme = darkColorScheme(
    primary = kretoPurpleBrand,             // #7F52FF (Morado vibrante)
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = primaryContainerDark,
    onPrimaryContainer = onPrimaryContainerDark,
    secondary = kretoOrangeBrand,           // #FF8A00 (Naranja puro)
    onSecondary = Color(0xFF121218),
    secondaryContainer = secondaryContainerDark,
    onSecondaryContainer = onSecondaryContainerDark,
    tertiary = tertiaryDark,
    onTertiary = onTertiaryDark,
    tertiaryContainer = tertiaryContainerDark,
    onTertiaryContainer = onTertiaryContainerDark,
    error = errorBrand,                     // #DC2626 (Rojo fallo)
    onError = Color(0xFFFFFFFF),
    errorContainer = errorContainerDark,
    onErrorContainer = onErrorContainerDark,
    background = kretoBackgroundDark,       // #121218 (Fondo base)
    onBackground = onBackgroundDark,
    surface = kretoSurfaceDark,             // #1E1E2A (Tarjetas y código)
    onSurface = onSurfaceDark,
    surfaceVariant = surfaceVariantDark,
    onSurfaceVariant = onSurfaceVariantDark,
    outline = outlineDark,
    outlineVariant = outlineVariantDark,
    surfaceContainer = kretoSurfaceDark
)

// 2. Esquema Claro (Conectado a los colores generados por Material Theme Builder)
private val LightColorScheme = lightColorScheme(
    primary = kretoPurpleBrand,
    onPrimary = onPrimaryLight,
    primaryContainer = primaryContainerLight,
    onPrimaryContainer = onPrimaryContainerLight,
    secondary = kretoOrangeBrand,
    onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = secondaryContainerLight,
    onSecondaryContainer = onSecondaryContainerLight,
    tertiary = tertiaryLight,
    onTertiary = onTertiaryLight,
    tertiaryContainer = tertiaryContainerLight,
    onTertiaryContainer = onTertiaryContainerLight,
    error = errorBrand,
    onError = onErrorLight,
    errorContainer = errorContainerLight,
    onErrorContainer = onErrorContainerLight,
    background = backgroundLight,
    onBackground = onBackgroundLight,
    surface = surfaceLight,
    onSurface = onSurfaceLight,
    surfaceVariant = surfaceVariantLight,
    onSurfaceVariant = onSurfaceVariantLight,
    outline = outlineLight,
    outlineVariant = outlineVariantLight
)

// 3. Colores Extendidos de Gamificación (Para el verde de Acierto +10 pts)
@Immutable
data class ExtendedColors(
    val success: Color,
    val onSuccess: Color,
    val successContainer: Color,
    val onSuccessContainer: Color
)

val LocalExtendedColors = staticCompositionLocalOf {
    ExtendedColors(
        success = Color.Unspecified,
        onSuccess = Color.Unspecified,
        successContainer = Color.Unspecified,
        onSuccessContainer = Color.Unspecified
    )
}

@Composable
fun KretoTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false, // Desactivado para mantener los colores de Kreto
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

    val extendedColors = if (darkTheme) {
        ExtendedColors(
            success = successDark,
            onSuccess = onSuccessDark,
            successContainer = successContainerDark,
            onSuccessContainer = onSuccessContainerDark
        )
    } else {
        ExtendedColors(
            success = successLight,
            onSuccess = onSuccessLight,
            successContainer = successContainerLight,
            onSuccessContainer = onSuccessContainerLight
        )
    }

    CompositionLocalProvider(LocalExtendedColors provides extendedColors) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = Typography,
            content = content
        )
    }
}

// Objeto de acceso rápido para usar KretoTheme.extendedColors.success en tus pantallas
object KretoTheme {
    val extendedColors: ExtendedColors
        @Composable
        get() = LocalExtendedColors.current
}