package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

private val OsintDarkColorScheme =
  darkColorScheme(
    primary = OsintPrimaryAccent,
    onPrimary = OsintTextPrimary,
    primaryContainer = OsintPrimaryAccentContainer,
    onPrimaryContainer = OsintTextPrimary,
    secondary = OsintSecondaryAccent,
    onSecondary = OsintBackground,
    secondaryContainer = OsintSecondaryAccentContainer,
    onSecondaryContainer = OsintSecondaryAccent,
    tertiary = OsintSecondaryAccent,
    onTertiary = OsintBackground,
    background = OsintBackground,
    onBackground = OsintTextPrimary,
    surface = OsintSecondaryBackground,
    onSurface = OsintTextPrimary,
    surfaceVariant = OsintCardSurface,
    onSurfaceVariant = OsintTextSecondary,
    surfaceContainerLowest = OsintBackground,
    surfaceContainerLow = OsintSecondaryBackground,
    surfaceContainer = OsintCardSurface,
    surfaceContainerHigh = OsintCardElevated,
    surfaceContainerHighest = OsintCardElevated,
    outline = OsintBorderSubtle,
    outlineVariant = OsintDivider,
    error = OsintError,
    onError = OsintBackground,
    errorContainer = OsintErrorContainer,
    onErrorContainer = OsintError,
  )

val OsintShapes =
  Shapes(
    extraSmall = RoundedCornerShape(6.dp),
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(14.dp),
    large = RoundedCornerShape(18.dp),
    extraLarge = RoundedCornerShape(24.dp),
  )

@Composable
fun OsintPlatformTheme(content: @Composable () -> Unit) {
  MaterialTheme(
    colorScheme = OsintDarkColorScheme,
    typography = OsintTypography,
    shapes = OsintShapes,
    content = content,
  )
}
