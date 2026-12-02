package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val LightColorScheme = lightColorScheme(
    primary = LabTealPrimary,
    onPrimary = Color.White,
    primaryContainer = LabTealLight,
    onPrimaryContainer = LabTealDark,
    secondary = SunnyAmberSecondary,
    onSecondary = Color.White,
    secondaryContainer = SunnyAmberContainer,
    onSecondaryContainer = SunnyAmberDark,
    tertiary = SkyCobaltTertiary,
    onTertiary = Color.White,
    tertiaryContainer = SkyCobaltContainer,
    onTertiaryContainer = Color(0xFF0D47A1),
    background = WarmCanvasBg,
    onBackground = Color(0xFF142422),
    surface = PureCardSurface,
    onSurface = Color(0xFF142422),
    surfaceVariant = SoftMintSurfaceVariant,
    onSurfaceVariant = Color(0xFF3E524F),
    outline = Color(0xFFB8CECA)
)

private val DarkColorScheme = darkColorScheme(
    primary = DarkPrimary,
    onPrimary = Color(0xFF003731),
    primaryContainer = Color(0xFF005047),
    onPrimaryContainer = Color(0xFFA7F2E7),
    secondary = DarkSecondary,
    onSecondary = Color(0xFF452600),
    secondaryContainer = Color(0xFF633900),
    onSecondaryContainer = Color(0xFFFFDCBA),
    tertiary = DarkTertiary,
    onTertiary = Color(0xFF003258),
    tertiaryContainer = Color(0xFF00497D),
    onTertiaryContainer = Color(0xFFD1E4FF),
    background = DarkBg,
    onBackground = Color(0xFFE0ECEA),
    surface = DarkSurface,
    onSurface = Color(0xFFE0ECEA),
    surfaceVariant = DarkSurfaceVariant,
    onSurfaceVariant = Color(0xFFBACAC7),
    outline = Color(0xFF465E5B)
)

val AppShapes = Shapes(
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(18.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(30.dp)
)

@Composable
fun ScienceQuestTheme(
    isSinhala: Boolean = false,
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    val typography = buildTypography(isSinhala = isSinhala)

    MaterialTheme(
        colorScheme = colorScheme,
        typography = typography,
        shapes = AppShapes,
        content = content
    )
}
