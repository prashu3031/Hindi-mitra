package com.example.ui.theme

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.data.model.AccentPalette
import com.example.data.model.AppThemeMode
import com.example.data.model.FontSizeScale

val LocalFontScale = staticCompositionLocalOf { 1.0f }

enum class CardSurfaceStyle {
    ELEVATED_CLEAN, // Borderless pure white cards with subtle soft shadow on #F8F9FA canvas
    LIQUID_GLASS,   // Translucent frosted glass with specular white highlight rim
    SOFT_TOY        // Gentle uniform playful bottom-edge depth
}

@Immutable
data class HindiMitraStyleTokens(
    val themeMode: AppThemeMode,
    val cardStyle: CardSurfaceStyle,
    val isDark: Boolean,
    val isGlass: Boolean,
    val cardSurface: Color,
    val cardTinted: Color,
    val cardSubtleTint: Color,
    val cardBorder: Color,
    val cardLip: Color,
    val barContainer: Color,
    val accentPrimary: Color,
    val ctaAccent: Color,          // Warm Saffron/Marigold Orange (#F57C00) for primary CTAs & streaks
    val ctaOnAccent: Color,
    val ctaContainer: Color,
    val accentContainer: Color,
    val onAccentContainer: Color
)

val LocalHindiMitraStyle = staticCompositionLocalOf {
    HindiMitraStyleTokens(
        themeMode = AppThemeMode.GOOGLE_MATERIAL,
        cardStyle = CardSurfaceStyle.ELEVATED_CLEAN,
        isDark = false,
        isGlass = false,
        cardSurface = MaterialSurface,
        cardTinted = MaterialSurface,
        cardSubtleTint = MaterialSurfaceVariant,
        cardBorder = Color.Transparent,
        cardLip = Color.Transparent,
        barContainer = MaterialSurface,
        accentPrimary = DeepIndigoPrimary,
        ctaAccent = WarmSaffronCta,
        ctaOnAccent = WarmSaffronOnCta,
        ctaContainer = WarmSaffronContainer,
        accentContainer = DeepIndigoContainer,
        onAccentContainer = DeepIndigoOnContainer
    )
}

private val HindiMitraShapes = Shapes(
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(18.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(26.dp)
)

@Composable
fun HindiMitraTheme(
    themeMode: AppThemeMode = AppThemeMode.GOOGLE_MATERIAL,
    accentPalette: AccentPalette = AccentPalette.ROYAL_INDIGO,
    fontSizeScale: FontSizeScale = FontSizeScale.NORMAL,
    highContrast: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = buildColorScheme(themeMode, accentPalette, highContrast)
    val styleTokens = buildStyleTokens(themeMode, colorScheme, highContrast)
    val typography = buildHindiMitraTypography(fontSizeScale.multiplier)

    CompositionLocalProvider(
        LocalFontScale provides fontSizeScale.multiplier,
        LocalHindiMitraStyle provides styleTokens
    ) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = typography,
            shapes = HindiMitraShapes,
            content = content
        )
    }
}

/**
 * Full-bleed themed backdrop container.
 * In Liquid Glass mode, renders a soft glowing aurora backdrop behind translucent cards.
 * In all other themes, renders the clean off-white (#F8F9FA) or themed canvas.
 */
@Composable
fun HindiMitraBackdrop(
    modifier: Modifier = Modifier,
    content: @Composable BoxScope.() -> Unit
) {
    val style = LocalHindiMitraStyle.current
    val bg = MaterialTheme.colorScheme.background
    val primary = MaterialTheme.colorScheme.primary

    Box(modifier = modifier.fillMaxSize().background(bg)) {
        if (style.isGlass) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                drawRect(
                    brush = Brush.linearGradient(
                        colors = listOf(GlassBgTop, GlassBgMid, GlassBgBottom),
                        start = Offset.Zero,
                        end = Offset(size.width, size.height)
                    )
                )
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(GlassOrbCyan.copy(alpha = 0.55f), Color.Transparent),
                        center = Offset(size.width * 0.16f, size.height * 0.14f),
                        radius = size.minDimension * 0.62f
                    ),
                    radius = size.minDimension * 0.62f,
                    center = Offset(size.width * 0.16f, size.height * 0.14f)
                )
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(GlassOrbPeriwinkle.copy(alpha = 0.48f), Color.Transparent),
                        center = Offset(size.width * 0.88f, size.height * 0.36f),
                        radius = size.minDimension * 0.68f
                    ),
                    radius = size.minDimension * 0.68f,
                    center = Offset(size.width * 0.88f, size.height * 0.36f)
                )
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(GlassOrbMint.copy(alpha = 0.50f), Color.Transparent),
                        center = Offset(size.width * 0.28f, size.height * 0.84f),
                        radius = size.minDimension * 0.64f
                    ),
                    radius = size.minDimension * 0.64f,
                    center = Offset(size.width * 0.28f, size.height * 0.84f)
                )
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(primary.copy(alpha = 0.16f), Color.Transparent),
                        center = Offset(size.width * 0.80f, size.height * 0.88f),
                        radius = size.minDimension * 0.52f
                    ),
                    radius = size.minDimension * 0.52f,
                    center = Offset(size.width * 0.80f, size.height * 0.88f)
                )
            }
        }
        content()
    }
}

data class ThemePreviewColors(
    val bgTop: Color,
    val bgBottom: Color,
    val cardColor: Color,
    val accentColor: Color,
    val isGlass: Boolean = false
)

fun previewColorsForTheme(mode: AppThemeMode, accent: AccentPalette): ThemePreviewColors {
    val accentCol = accentPrimaryColor(accent)
    return when (mode) {
        AppThemeMode.GOOGLE_MATERIAL -> ThemePreviewColors(
            bgTop = MaterialBg,
            bgBottom = MaterialSurfaceVariant,
            cardColor = MaterialSurface,
            accentColor = accentCol
        )
        AppThemeMode.LIQUID_GLASS -> ThemePreviewColors(
            bgTop = GlassBgTop,
            bgBottom = GlassBgBottom,
            cardColor = Color.White.copy(alpha = 0.66f),
            accentColor = accentCol,
            isGlass = true
        )
        AppThemeMode.SUNNY_KIDS -> ThemePreviewColors(
            bgTop = WarmCreamBg,
            bgBottom = WarmCreamSurfaceVariant,
            cardColor = WarmCreamSurface,
            accentColor = if (accent == AccentPalette.ROYAL_INDIGO) WarmSaffronCta else accentCol
        )
        AppThemeMode.OCEAN_BREEZE -> ThemePreviewColors(
            bgTop = OceanBg,
            bgBottom = OceanSurfaceVariant,
            cardColor = OceanSurface,
            accentColor = if (accent == AccentPalette.ROYAL_INDIGO) OceanPrimary else accentCol
        )
        AppThemeMode.FOREST_MINT -> ThemePreviewColors(
            bgTop = ForestBg,
            bgBottom = ForestSurfaceVariant,
            cardColor = ForestSurface,
            accentColor = if (accent == AccentPalette.ROYAL_INDIGO) ForestPrimary else accentCol
        )
        AppThemeMode.MIDNIGHT_DARK -> ThemePreviewColors(
            bgTop = TwilightBg,
            bgBottom = TwilightSurfaceVariant,
            cardColor = TwilightSurface,
            accentColor = accentCol.lighten(0.28f)
        )
    }
}

fun accentPrimaryColor(accent: AccentPalette): Color = when (accent) {
    AccentPalette.ROYAL_INDIGO -> DeepIndigoPrimary
    AccentPalette.GOOGLE_BLUE -> GoogleBluePrimary
    AccentPalette.SAFFRON -> SaffronPrimary
    AccentPalette.PEACOCK_TEAL -> PeacockPrimary
    AccentPalette.LOTUS_ROSE -> LotusPrimary
}

private fun buildStyleTokens(
    mode: AppThemeMode,
    scheme: ColorScheme,
    highContrast: Boolean
): HindiMitraStyleTokens {
    val ctaOrange = if (mode == AppThemeMode.MIDNIGHT_DARK) Color(0xFFFF9800) else WarmSaffronCta
    val ctaContainer = if (mode == AppThemeMode.MIDNIGHT_DARK) Color(0xFF3E2912) else WarmSaffronContainer

    return when (mode) {
        AppThemeMode.LIQUID_GLASS -> HindiMitraStyleTokens(
            themeMode = mode,
            cardStyle = CardSurfaceStyle.LIQUID_GLASS,
            isDark = false,
            isGlass = true,
            cardSurface = Color.White.copy(alpha = if (highContrast) 0.86f else 0.62f),
            cardTinted = Color.White.copy(alpha = if (highContrast) 0.90f else 0.72f),
            cardSubtleTint = Color.White.copy(alpha = if (highContrast) 0.80f else 0.48f),
            cardBorder = Color.White.copy(alpha = 0.90f),
            cardLip = Color.Transparent,
            barContainer = Color.White.copy(alpha = 0.70f),
            accentPrimary = scheme.primary,
            ctaAccent = ctaOrange,
            ctaOnAccent = Color.White,
            ctaContainer = ctaContainer.copy(alpha = 0.85f),
            accentContainer = scheme.primaryContainer.copy(alpha = 0.78f),
            onAccentContainer = scheme.onPrimaryContainer
        )

        AppThemeMode.GOOGLE_MATERIAL -> HindiMitraStyleTokens(
            themeMode = mode,
            cardStyle = CardSurfaceStyle.ELEVATED_CLEAN,
            isDark = false,
            isGlass = false,
            cardSurface = MaterialSurface,
            cardTinted = MaterialSurface,
            cardSubtleTint = MaterialSurfaceVariant,
            cardBorder = if (highContrast) MaterialInk.copy(alpha = 0.5f) else Color.Transparent,
            cardLip = Color.Transparent,
            barContainer = MaterialSurface,
            accentPrimary = scheme.primary,
            ctaAccent = ctaOrange,
            ctaOnAccent = Color.White,
            ctaContainer = ctaContainer,
            accentContainer = scheme.primaryContainer,
            onAccentContainer = scheme.onPrimaryContainer
        )

        AppThemeMode.SUNNY_KIDS -> HindiMitraStyleTokens(
            themeMode = mode,
            cardStyle = CardSurfaceStyle.SOFT_TOY,
            isDark = false,
            isGlass = false,
            cardSurface = scheme.surface,
            cardTinted = scheme.surface,
            cardSubtleTint = scheme.surfaceVariant,
            cardBorder = scheme.primary.copy(alpha = if (highContrast) 0.65f else 0.14f),
            cardLip = scheme.primary.copy(alpha = 0.16f),
            barContainer = scheme.surface,
            accentPrimary = scheme.primary,
            ctaAccent = ctaOrange,
            ctaOnAccent = Color.White,
            ctaContainer = ctaContainer,
            accentContainer = scheme.primaryContainer,
            onAccentContainer = scheme.onPrimaryContainer
        )

        AppThemeMode.OCEAN_BREEZE -> HindiMitraStyleTokens(
            themeMode = mode,
            cardStyle = CardSurfaceStyle.ELEVATED_CLEAN,
            isDark = false,
            isGlass = false,
            cardSurface = scheme.surface,
            cardTinted = scheme.surface,
            cardSubtleTint = scheme.surfaceVariant,
            cardBorder = if (highContrast) scheme.outline else Color.Transparent,
            cardLip = Color.Transparent,
            barContainer = scheme.surface,
            accentPrimary = scheme.primary,
            ctaAccent = ctaOrange,
            ctaOnAccent = Color.White,
            ctaContainer = ctaContainer,
            accentContainer = scheme.primaryContainer,
            onAccentContainer = scheme.onPrimaryContainer
        )

        AppThemeMode.FOREST_MINT -> HindiMitraStyleTokens(
            themeMode = mode,
            cardStyle = CardSurfaceStyle.ELEVATED_CLEAN,
            isDark = false,
            isGlass = false,
            cardSurface = scheme.surface,
            cardTinted = scheme.surface,
            cardSubtleTint = scheme.surfaceVariant,
            cardBorder = if (highContrast) scheme.outline else Color.Transparent,
            cardLip = Color.Transparent,
            barContainer = scheme.surface,
            accentPrimary = scheme.primary,
            ctaAccent = ctaOrange,
            ctaOnAccent = Color.White,
            ctaContainer = ctaContainer,
            accentContainer = scheme.primaryContainer,
            onAccentContainer = scheme.onPrimaryContainer
        )

        AppThemeMode.MIDNIGHT_DARK -> HindiMitraStyleTokens(
            themeMode = mode,
            cardStyle = CardSurfaceStyle.ELEVATED_CLEAN,
            isDark = true,
            isGlass = false,
            cardSurface = scheme.surface,
            cardTinted = TwilightSurfaceVariant,
            cardSubtleTint = TwilightSurfaceVariant,
            cardBorder = if (highContrast) TwilightOutline else TwilightOutline.copy(alpha = 0.35f),
            cardLip = Color.Transparent,
            barContainer = scheme.surface,
            accentPrimary = scheme.primary,
            ctaAccent = ctaOrange,
            ctaOnAccent = Color(0xFF1F1200),
            ctaContainer = ctaContainer,
            accentContainer = scheme.primaryContainer,
            onAccentContainer = scheme.onPrimaryContainer
        )
    }
}

private fun buildColorScheme(
    themeMode: AppThemeMode,
    accent: AccentPalette,
    highContrast: Boolean
): ColorScheme {
    val baseAccent = when (accent) {
        AccentPalette.ROYAL_INDIGO -> Quad(DeepIndigoPrimary, DeepIndigoOnPrimary, DeepIndigoContainer, DeepIndigoOnContainer)
        AccentPalette.GOOGLE_BLUE -> Quad(GoogleBluePrimary, GoogleBlueOnPrimary, GoogleBlueContainer, GoogleBlueOnContainer)
        AccentPalette.SAFFRON -> Quad(SaffronPrimary, SaffronOnPrimary, SaffronContainer, SaffronOnContainer)
        AccentPalette.PEACOCK_TEAL -> Quad(PeacockPrimary, PeacockOnPrimary, PeacockContainer, PeacockOnContainer)
        AccentPalette.LOTUS_ROSE -> Quad(LotusPrimary, LotusOnPrimary, LotusContainer, LotusOnContainer)
    }

    val resolvedAccent = when {
        accent != AccentPalette.ROYAL_INDIGO -> baseAccent
        themeMode == AppThemeMode.SUNNY_KIDS -> Quad(SaffronPrimary, SaffronOnPrimary, SaffronContainer, SaffronOnContainer)
        themeMode == AppThemeMode.OCEAN_BREEZE -> Quad(OceanPrimary, Color.White, OceanContainer, OceanOnContainer)
        themeMode == AppThemeMode.FOREST_MINT -> Quad(ForestPrimary, Color.White, ForestContainer, ForestOnContainer)
        else -> baseAccent
    }

    val (primary, onPrimary, primaryContainer, onPrimaryContainer) = resolvedAccent

    return when (themeMode) {
        AppThemeMode.MIDNIGHT_DARK -> darkColorScheme(
            primary = primary.lighten(0.36f),
            onPrimary = Color(0xFF0A1226),
            primaryContainer = primary.darken(0.38f),
            onPrimaryContainer = Color(0xFFEAF0FF),
            secondary = WarmSaffronCta.lighten(0.15f),
            onSecondary = Color(0xFF2B1600),
            secondaryContainer = Color(0xFF3E2912),
            onSecondaryContainer = Color(0xFFFFE4C4),
            tertiary = StarGold,
            onTertiary = Color(0xFF2B1900),
            tertiaryContainer = Color(0xFF3E2D10),
            onTertiaryContainer = Color(0xFFFFE5A8),
            background = if (highContrast) Color(0xFF05080F) else TwilightBg,
            onBackground = Color.White,
            surface = if (highContrast) Color(0xFF101726) else TwilightSurface,
            onSurface = Color.White,
            surfaceVariant = TwilightSurfaceVariant,
            onSurfaceVariant = if (highContrast) Color(0xFFE6ECF5) else TwilightInkMuted,
            outline = if (highContrast) Color(0xFF93A5C9) else TwilightOutline
        )

        AppThemeMode.LIQUID_GLASS -> lightColorScheme(
            primary = primary,
            onPrimary = onPrimary,
            primaryContainer = primaryContainer,
            onPrimaryContainer = onPrimaryContainer,
            secondary = WarmSaffronCta,
            onSecondary = Color.White,
            secondaryContainer = WarmSaffronContainer,
            onSecondaryContainer = WarmSaffronOnContainer,
            tertiary = WarmSaffronCta,
            onTertiary = Color.White,
            tertiaryContainer = WarmSaffronContainer,
            onTertiaryContainer = WarmSaffronOnContainer,
            background = Color.Transparent,
            onBackground = if (highContrast) Color.Black else GlassInk,
            surface = Color.White.copy(alpha = 0.68f),
            onSurface = if (highContrast) Color.Black else GlassInk,
            surfaceVariant = Color.White.copy(alpha = 0.50f),
            onSurfaceVariant = if (highContrast) Color(0xFF102033) else GlassInkMuted,
            outline = if (highContrast) Color(0xFF4A6484) else Color.White.copy(alpha = 0.85f)
        )

        AppThemeMode.GOOGLE_MATERIAL -> lightColorScheme(
            primary = primary,
            onPrimary = onPrimary,
            primaryContainer = primaryContainer,
            onPrimaryContainer = onPrimaryContainer,
            secondary = WarmSaffronCta,
            onSecondary = Color.White,
            secondaryContainer = WarmSaffronContainer,
            onSecondaryContainer = WarmSaffronOnContainer,
            tertiary = WarmSaffronCta,
            onTertiary = Color.White,
            tertiaryContainer = WarmSaffronContainer,
            onTertiaryContainer = WarmSaffronOnContainer,
            background = MaterialBg,
            onBackground = if (highContrast) Color.Black else MaterialInk,
            surface = MaterialSurface,
            onSurface = if (highContrast) Color.Black else MaterialInk,
            surfaceVariant = MaterialSurfaceVariant,
            onSurfaceVariant = if (highContrast) Color(0xFF222834) else MaterialInkMuted,
            outline = if (highContrast) Color(0xFF3A4454) else MaterialOutline
        )

        AppThemeMode.SUNNY_KIDS -> lightColorScheme(
            primary = primary,
            onPrimary = onPrimary,
            primaryContainer = primaryContainer,
            onPrimaryContainer = onPrimaryContainer,
            secondary = WarmSaffronCta,
            onSecondary = Color.White,
            secondaryContainer = WarmSaffronContainer,
            onSecondaryContainer = WarmSaffronOnContainer,
            tertiary = DeepIndigoPrimary,
            onTertiary = Color.White,
            tertiaryContainer = DeepIndigoContainer,
            onTertiaryContainer = DeepIndigoOnContainer,
            background = WarmCreamBg,
            onBackground = if (highContrast) Color.Black else WarmInk,
            surface = WarmCreamSurface,
            onSurface = if (highContrast) Color.Black else WarmInk,
            surfaceVariant = WarmCreamSurfaceVariant,
            onSurfaceVariant = if (highContrast) Color(0xFF241D18) else WarmInkMuted,
            outline = if (highContrast) Color(0xFF4B3F35) else WarmOutline
        )

        AppThemeMode.OCEAN_BREEZE -> lightColorScheme(
            primary = primary,
            onPrimary = onPrimary,
            primaryContainer = primaryContainer,
            onPrimaryContainer = onPrimaryContainer,
            secondary = WarmSaffronCta,
            onSecondary = Color.White,
            secondaryContainer = WarmSaffronContainer,
            onSecondaryContainer = WarmSaffronOnContainer,
            tertiary = OceanPrimary,
            onTertiary = Color.White,
            tertiaryContainer = OceanSurfaceVariant,
            onTertiaryContainer = OceanOnContainer,
            background = OceanBg,
            onBackground = if (highContrast) Color.Black else MaterialInk,
            surface = OceanSurface,
            onSurface = if (highContrast) Color.Black else MaterialInk,
            surfaceVariant = OceanSurfaceVariant,
            onSurfaceVariant = if (highContrast) Color(0xFF1D3042) else Color(0xFF4A6278),
            outline = if (highContrast) Color(0xFF33526E) else Color(0xFFC5DCEB)
        )

        AppThemeMode.FOREST_MINT -> lightColorScheme(
            primary = primary,
            onPrimary = onPrimary,
            primaryContainer = primaryContainer,
            onPrimaryContainer = onPrimaryContainer,
            secondary = WarmSaffronCta,
            onSecondary = Color.White,
            secondaryContainer = WarmSaffronContainer,
            onSecondaryContainer = WarmSaffronOnContainer,
            tertiary = ForestPrimary,
            onTertiary = Color.White,
            tertiaryContainer = ForestSurfaceVariant,
            onTertiaryContainer = ForestOnContainer,
            background = ForestBg,
            onBackground = if (highContrast) Color.Black else Color(0xFF13261E),
            surface = ForestSurface,
            onSurface = if (highContrast) Color.Black else Color(0xFF13261E),
            surfaceVariant = ForestSurfaceVariant,
            onSurfaceVariant = if (highContrast) Color(0xFF1D3B2E) else Color(0xFF476659),
            outline = if (highContrast) Color(0xFF2D5947) else Color(0xFFC2DDD0)
        )
    }
}

private data class Quad<A, B, C, D>(val first: A, val second: B, val third: C, val fourth: D)

private fun Color.lighten(factor: Float): Color = Color(
    red = (red + (1f - red) * factor).coerceIn(0f, 1f),
    green = (green + (1f - green) * factor).coerceIn(0f, 1f),
    blue = (blue + (1f - blue) * factor).coerceIn(0f, 1f),
    alpha = alpha
)

private fun Color.darken(factor: Float): Color = Color(
    red = (red * (1f - factor)).coerceIn(0f, 1f),
    green = (green * (1f - factor)).coerceIn(0f, 1f),
    blue = (blue * (1f - factor)).coerceIn(0f, 1f),
    alpha = alpha
)
