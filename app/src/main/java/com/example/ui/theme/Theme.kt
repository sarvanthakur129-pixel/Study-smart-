package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

private val StudySmartColorScheme = darkColorScheme(
    primary = ElectricViolet,
    onPrimary = TextWhite,
    primaryContainer = RoyalPurple,
    onPrimaryContainer = BrightLavender,
    secondary = NeonOrchid,
    onSecondary = ObsidianBlack,
    secondaryContainer = SoftIris,
    onSecondaryContainer = BrightLavender,
    tertiary = SkyAccent,
    onTertiary = ObsidianBlack,
    background = ObsidianBlack,
    onBackground = TextWhite,
    surface = CharcoalSurface,
    onSurface = TextWhite,
    surfaceVariant = ElevatedSurface,
    onSurfaceVariant = TextSecondaryGrey,
    surfaceContainerLowest = ObsidianBlack,
    surfaceContainerLow = CharcoalSurface,
    surfaceContainer = ElevatedSurface,
    surfaceContainerHigh = DeepPlumContainer,
    surfaceContainerHighest = HighestSurface,
    outline = OutlinePurple,
    outlineVariant = OutlineSubtle,
    error = CoralError,
    onError = ObsidianBlack
)

val StudySmartShapes = Shapes(
    extraSmall = RoundedCornerShape(8.dp),
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun StudySmartTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = StudySmartColorScheme,
        typography = StudySmartTypography,
        shapes = StudySmartShapes,
        content = content
    )
}
