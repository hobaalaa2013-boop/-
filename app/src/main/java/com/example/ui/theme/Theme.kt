package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp

private val SadaqaDarkColorScheme = darkColorScheme(
    primary = AntiqueGold,
    onPrimary = OnGold,
    primaryContainer = GoldContainer,
    onPrimaryContainer = SoftGold,
    secondary = SoftGold,
    onSecondary = OnGold,
    secondaryContainer = EmeraldSurfaceElevated,
    onSecondaryContainer = WarmIvory,
    tertiary = SuccessJade,
    onTertiary = EmeraldVoid,
    background = EmeraldDeep,
    onBackground = WarmIvory,
    surface = EmeraldSurface,
    onSurface = WarmIvory,
    surfaceVariant = EmeraldSurfaceElevated,
    onSurfaceVariant = SoftSageText,
    surfaceContainerLowest = EmeraldVoid,
    surfaceContainerLow = EmeraldDeep,
    surfaceContainer = EmeraldSurface,
    surfaceContainerHigh = EmeraldSurfaceElevated,
    surfaceContainerHighest = EmeraldSurfaceHigh,
    outline = EmeraldOutline,
    outlineVariant = EmeraldOutlineSubtle,
    error = ErrorCoral,
    onError = EmeraldVoid,
    errorContainer = ErrorContainerDark,
    onErrorContainer = ErrorCoral,
)

val SadaqaShapes = Shapes(
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(18.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(32.dp),
)

@Composable
fun SadaqaJariyaTheme(
    content: @Composable () -> Unit,
) {
    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
        MaterialTheme(
            colorScheme = SadaqaDarkColorScheme,
            typography = SadaqaTypography,
            shapes = SadaqaShapes,
            content = content,
        )
    }
}
