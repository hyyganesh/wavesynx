package com.lastwave.app.ui.theme

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.graphics.luminance
import com.google.android.material.color.utilities.DynamicScheme
import com.google.android.material.color.utilities.Hct
import com.google.android.material.color.utilities.MaterialDynamicColors
import com.google.android.material.color.utilities.SchemeTonalSpot
import com.google.android.material.color.utilities.TonalPalette
import com.google.android.material.color.utilities.Variant
import kotlin.math.abs
import kotlin.math.roundToInt

/**
 * Builds Material Design 3 color schemes using the SchemeNeutral (reduced-chroma)
 * dynamic theming architecture from SleepTracker, tuned to deeply muted, dark obsidian
 * tones while preserving 100% cover art direction and contrast accessibility.
 */
object Md3SchemeBuilder {

    private val mdc = MaterialDynamicColors()

    // WAVESYNX deep black & midnight purple dark surfaces
    private val DarkBackground = Color(0xFF08090D)
    private val DarkSurface = Color(0xFF08090D)
    private val DarkSurfaceDim = Color(0xFF06070A)
    private val DarkSurfaceContainerLowest = Color(0xFF050609)
    private val DarkSurfaceContainerLow = Color(0xFF0E0F17)
    private val DarkSurfaceContainer = Color(0xFF151323)
    private val DarkSurfaceContainerHigh = Color(0xFF1D1A30)
    private val DarkSurfaceContainerHighest = Color(0xFF26223D)
    private val DarkSurfaceVariant = Color(0xFF1A172B)
    private val DarkSurfaceBright = Color(0xFF2D2847)

    // AMOLED tokens matching SleepTracker (deep true black)
    private val AmoledBlack = Color(0xFF000000)
    private val AmoledSurfaceContainerLow = Color(0xFF070707)
    private val AmoledSurfaceContainer = Color(0xFF0D0D0D)
    private val AmoledSurfaceContainerHigh = Color(0xFF141414)
    private val AmoledSurfaceContainerHighest = Color(0xFF1A1A1A)
    private val AmoledSurfaceVariant = Color(0xFF141414)
    private val AmoledSurfaceBright = Color(0xFF222222)

    private fun parseColor(hex: String, fallback: Int = 0xFFE03030.toInt()): Int {
        val clean = hex.trim()
        val formatted = if (clean.startsWith("#")) clean else "#$clean"
        return runCatching { android.graphics.Color.parseColor(formatted) }.getOrDefault(fallback)
    }

    /** Extracts just the hue (0-360) from a hex color. */
    fun hueOf(hex: String): Int {
        val clean = hex.removePrefix("#")
        if (clean.length < 6) return 0
        val rgb = clean.take(6).toIntOrNull(16) ?: return 0
        val r = ((rgb ushr 16) and 0xFF) / 255f
        val g = ((rgb ushr 8) and 0xFF) / 255f
        val b = (rgb and 0xFF) / 255f
        val max = maxOf(r, g, b)
        val min = minOf(r, g, b)
        if (max == min) return 0
        val d = max - min
        val h = when (max) {
            r -> ((g - b) / d + (if (g < b) 6f else 0f))
            g -> ((b - r) / d + 2f)
            else -> ((r - g) / d + 4f)
        } / 6f
        return (h * 360f).roundToInt().let { ((it % 360) + 360) % 360 }
    }

    /** HSL saturation (0-1) of a hex colour; 0 for anything unparseable. */
    private fun saturationOf(hex: String): Float {
        val rgb = hex.removePrefix("#").take(6).toIntOrNull(16) ?: return 0f
        val r = ((rgb ushr 16) and 0xFF) / 255f
        val g = ((rgb ushr 8) and 0xFF) / 255f
        val b = (rgb and 0xFF) / 255f
        val max = maxOf(r, g, b)
        val min = minOf(r, g, b)
        val span = 1f - abs(max + min - 1f)
        return if (span <= 0f) 0f else (max - min) / span
    }

    /** True for grey/black/white seeds: their hue is meaningless ([hueOf] gives 0, red). */
    fun isAchromatic(hex: String): Boolean = saturationOf(hex) < 0.1f

    private fun DynamicScheme.toComposeColorScheme(useLegacyColors: Boolean = false): ColorScheme {
        return if (this.isDark) {
            val bg = if (useLegacyColors) Color(mdc.background().getArgb(this)) else DarkBackground
            val surf = if (useLegacyColors) Color(mdc.surface().getArgb(this)) else DarkSurface
            val surfDim = if (useLegacyColors) Color(mdc.surfaceDim().getArgb(this)) else DarkSurfaceDim
            val surfBright = if (useLegacyColors) Color(mdc.surfaceBright().getArgb(this)) else DarkSurfaceBright
            val surfContainerLowest = if (useLegacyColors) Color(mdc.surfaceContainerLowest().getArgb(this)) else DarkSurfaceContainerLowest
            val surfContainerLow = if (useLegacyColors) Color(mdc.surfaceContainerLow().getArgb(this)) else DarkSurfaceContainerLow
            val surfContainer = if (useLegacyColors) Color(mdc.surfaceContainer().getArgb(this)) else DarkSurfaceContainer
            val surfContainerHigh = if (useLegacyColors) Color(mdc.surfaceContainerHigh().getArgb(this)) else DarkSurfaceContainerHigh
            val surfContainerHighest = if (useLegacyColors) Color(mdc.surfaceContainerHighest().getArgb(this)) else DarkSurfaceContainerHighest
            val surfVariant = if (useLegacyColors) Color(mdc.surfaceVariant().getArgb(this)) else DarkSurfaceVariant
            ColorScheme(
                primary = Color(mdc.primary().getArgb(this)),
                onPrimary = Color(mdc.onPrimary().getArgb(this)),
                primaryContainer = Color(mdc.primaryContainer().getArgb(this)),
                onPrimaryContainer = Color(mdc.onPrimaryContainer().getArgb(this)),
                inversePrimary = Color(mdc.inversePrimary().getArgb(this)),
                secondary = Color(mdc.secondary().getArgb(this)),
                onSecondary = Color(mdc.onSecondary().getArgb(this)),
                secondaryContainer = Color(mdc.secondaryContainer().getArgb(this)),
                onSecondaryContainer = Color(mdc.onSecondaryContainer().getArgb(this)),
                tertiary = Color(mdc.tertiary().getArgb(this)),
                onTertiary = Color(mdc.onTertiary().getArgb(this)),
                tertiaryContainer = Color(mdc.tertiaryContainer().getArgb(this)),
                onTertiaryContainer = Color(mdc.onTertiaryContainer().getArgb(this)),
                background = bg,
                onBackground = Color(mdc.onBackground().getArgb(this)),
                surface = surf,
                onSurface = Color(mdc.onSurface().getArgb(this)),
                surfaceVariant = surfVariant,
                onSurfaceVariant = Color(mdc.onSurfaceVariant().getArgb(this)),
                surfaceTint = Color(mdc.primary().getArgb(this)),
                inverseSurface = Color(mdc.inverseSurface().getArgb(this)),
                inverseOnSurface = Color(mdc.inverseOnSurface().getArgb(this)),
                error = Color(mdc.error().getArgb(this)),
                onError = Color(mdc.onError().getArgb(this)),
                errorContainer = Color(mdc.errorContainer().getArgb(this)),
                onErrorContainer = Color(mdc.onErrorContainer().getArgb(this)),
                outline = Color(mdc.outline().getArgb(this)),
                outlineVariant = Color(mdc.outlineVariant().getArgb(this)),
                scrim = Color.Black,
                surfaceBright = surfBright,
                surfaceContainer = surfContainer,
                surfaceContainerHigh = surfContainerHigh,
                surfaceContainerHighest = surfContainerHighest,
                surfaceContainerLow = surfContainerLow,
                surfaceContainerLowest = surfContainerLowest,
                surfaceDim = surfDim,
            )
        } else {
            ColorScheme(
                primary = Color(mdc.primary().getArgb(this)),
                onPrimary = Color(mdc.onPrimary().getArgb(this)),
                primaryContainer = Color(mdc.primaryContainer().getArgb(this)),
                onPrimaryContainer = Color(mdc.onPrimaryContainer().getArgb(this)),
                inversePrimary = Color(mdc.inversePrimary().getArgb(this)),
                secondary = Color(mdc.secondary().getArgb(this)),
                onSecondary = Color(mdc.onSecondary().getArgb(this)),
                secondaryContainer = Color(mdc.secondaryContainer().getArgb(this)),
                onSecondaryContainer = Color(mdc.onSecondaryContainer().getArgb(this)),
                tertiary = Color(mdc.tertiary().getArgb(this)),
                onTertiary = Color(mdc.onTertiary().getArgb(this)),
                tertiaryContainer = Color(mdc.tertiaryContainer().getArgb(this)),
                onTertiaryContainer = Color(mdc.onTertiaryContainer().getArgb(this)),
                background = Color(mdc.background().getArgb(this)),
                onBackground = Color(mdc.onBackground().getArgb(this)),
                surface = Color(mdc.surface().getArgb(this)),
                onSurface = Color(mdc.onSurface().getArgb(this)),
                surfaceVariant = Color(mdc.surfaceVariant().getArgb(this)),
                onSurfaceVariant = Color(mdc.onSurfaceVariant().getArgb(this)),
                surfaceTint = Color(mdc.primary().getArgb(this)),
                inverseSurface = Color(mdc.inverseSurface().getArgb(this)),
                inverseOnSurface = Color(mdc.inverseOnSurface().getArgb(this)),
                error = Color(mdc.error().getArgb(this)),
                onError = Color(mdc.onError().getArgb(this)),
                errorContainer = Color(mdc.errorContainer().getArgb(this)),
                onErrorContainer = Color(mdc.onErrorContainer().getArgb(this)),
                outline = Color(mdc.outline().getArgb(this)),
                outlineVariant = Color(mdc.outlineVariant().getArgb(this)),
                scrim = Color.Black,
                surfaceBright = Color(mdc.surfaceBright().getArgb(this)),
                surfaceContainer = Color(mdc.surfaceContainer().getArgb(this)),
                surfaceContainerHigh = Color(mdc.surfaceContainerHigh().getArgb(this)),
                surfaceContainerHighest = Color(mdc.surfaceContainerHighest().getArgb(this)),
                surfaceContainerLow = Color(mdc.surfaceContainerLow().getArgb(this)),
                surfaceContainerLowest = Color(mdc.surfaceContainerLowest().getArgb(this)),
                surfaceDim = Color(mdc.surfaceDim().getArgb(this)),
            )
        }
    }

    private fun generateDynamicScheme(
        seedHex: String,
        isDark: Boolean,
    ): DynamicScheme {
        val argb = parseColor(seedHex)
        if (isAchromatic(seedHex)) {
            val greyHct = Hct.fromInt(argb)
            return DynamicScheme(
                greyHct, Variant.NEUTRAL, isDark, 0.0,
                TonalPalette.fromHueAndChroma(greyHct.hue, 0.0),
                TonalPalette.fromHueAndChroma(greyHct.hue, 0.0),
                TonalPalette.fromHueAndChroma(greyHct.hue, 0.0),
                TonalPalette.fromHueAndChroma(greyHct.hue, 0.0),
                TonalPalette.fromHueAndChroma(greyHct.hue, 0.0),
            )
        }
        val hct = Hct.fromInt(argb)
        val baseScheme = SchemeTonalSpot(hct, isDark, 0.0)
        val priChroma = hct.chroma.coerceIn(16.0, 48.0)
        val priPalette = TonalPalette.fromHueAndChroma(hct.hue, priChroma)

        return DynamicScheme(
            baseScheme.sourceColorHct,
            baseScheme.variant,
            baseScheme.isDark,
            baseScheme.contrastLevel,
            priPalette,
            baseScheme.secondaryPalette,
            baseScheme.tertiaryPalette,
            baseScheme.neutralPalette,
            baseScheme.neutralVariantPalette,
        )
    }

    fun applyDarkSurfaces(scheme: ColorScheme): ColorScheme = scheme.copy(
        background = DarkBackground,
        surface = DarkSurface,
        surfaceDim = DarkSurfaceDim,
        surfaceContainerLowest = DarkSurfaceContainerLowest,
        surfaceContainerLow = DarkSurfaceContainerLow,
        surfaceContainer = DarkSurfaceContainer,
        surfaceContainerHigh = DarkSurfaceContainerHigh,
        surfaceContainerHighest = DarkSurfaceContainerHighest,
        surfaceVariant = DarkSurfaceVariant,
        surfaceBright = DarkSurfaceBright,
    )

    fun applyAmoledTheme(scheme: ColorScheme): ColorScheme = scheme.copy(
        background = AmoledBlack,
        surface = AmoledBlack,
        surfaceDim = AmoledBlack,
        surfaceContainerLowest = AmoledBlack,
        surfaceContainerLow = lerp(scheme.surfaceContainerLow, AmoledBlack, 0.72f),
        surfaceContainer = lerp(scheme.surfaceContainer, AmoledBlack, 0.56f),
        surfaceContainerHigh = lerp(scheme.surfaceContainerHigh, AmoledBlack, 0.40f),
        surfaceContainerHighest = lerp(scheme.surfaceContainerHighest, AmoledBlack, 0.25f),
        surfaceVariant = lerp(scheme.surfaceVariant, AmoledBlack, 0.50f),
        surfaceBright = lerp(scheme.surfaceBright, AmoledBlack, 0.40f),
    )

    /**
     * (dark, light) schemes for now-playing artwork using a single major dominant color.
     */
    fun buildArtworkSchemes(
        seed: String,
        @Suppress("UNUSED_PARAMETER") second: String? = null,
        amoled: Boolean,
        useLegacyColors: Boolean = false,
    ): Pair<ColorScheme, ColorScheme> {
        val darkScheme = generateDynamicScheme(seed, isDark = true).toComposeColorScheme(useLegacyColors).let {
            if (amoled) applyAmoledTheme(it) else it
        }
        val lightScheme = generateDynamicScheme(seed, isDark = false).toComposeColorScheme(useLegacyColors)
        return darkScheme to lightScheme
    }

    /** Full dynamic dark scheme, seeded from [hex]. */
    @Suppress("UNUSED_PARAMETER")
    fun buildScheme(hex: String, amoled: Boolean, liquidGlass: Boolean = false, useLegacyColors: Boolean = false): ColorScheme =
        buildDarkScheme(hex, amoled, liquidGlass, useLegacyColors)

    /** Dark scheme, seeded from [hex]. */
    @Suppress("UNUSED_PARAMETER")
    fun buildDarkScheme(hex: String, amoled: Boolean, liquidGlass: Boolean = false, useLegacyColors: Boolean = false): ColorScheme {
        val darkScheme = generateDynamicScheme(hex, isDark = true).toComposeColorScheme(useLegacyColors)
        return if (amoled) applyAmoledTheme(darkScheme) else darkScheme
    }

    /** Full dynamic light scheme, seeded from [hex]. */
    @Suppress("UNUSED_PARAMETER")
    fun buildLightScheme(hex: String, liquidGlass: Boolean = false): ColorScheme =
        generateDynamicScheme(hex, isDark = false).toComposeColorScheme()

    /** Pure grayscale dark scheme. */
    @Suppress("UNUSED_PARAMETER")
    fun buildMonochromeScheme(amoled: Boolean, liquidGlass: Boolean = false, useLegacyColors: Boolean = false): ColorScheme =
        buildMonochromeDarkScheme(amoled, liquidGlass, useLegacyColors)

    /** Pure grayscale dark scheme. */
    @Suppress("UNUSED_PARAMETER")
    fun buildMonochromeDarkScheme(amoled: Boolean, liquidGlass: Boolean = false, useLegacyColors: Boolean = false): ColorScheme =
        buildDarkScheme("#777777", amoled, liquidGlass, useLegacyColors)

    /** Pure grayscale light scheme. */
    @Suppress("UNUSED_PARAMETER")
    fun buildMonochromeLightScheme(liquidGlass: Boolean = false): ColorScheme =
        buildLightScheme("#777777", liquidGlass)

    /**
     * WAVESYNX Midnight Blue + Silver Glassmorphism Dark Scheme:
     * Midnight Navy (#061326), Deep Blue (#091A31), Ice Blue (#5CA9FF), Silver (#C5D2DF),
     * White (#EDF5FF) & Muted Silver (#9EAFC4).
     */
    fun buildLastWaveDarkScheme(
        amoled: Boolean,
        @Suppress("UNUSED_PARAMETER") liquidGlass: Boolean = false,
        useLegacyColors: Boolean = false,
    ): ColorScheme {
        val iceBlue = Color(0xFF5CA9FF)
        val silver = Color(0xFFC5D2DF)
        val midnightNavy = Color(0xFF061326)
        val deepBlue = Color(0xFF091A31)

        val backgroundCol = if (amoled) Color.Black else midnightNavy
        val surfaceCol = if (amoled) Color.Black else midnightNavy
        val surfaceLowCol = if (amoled) Color.Black else Color(0xFF08162B)
        val surfaceLowestCol = if (amoled) Color.Black else Color(0xFF040D1B)

        return darkColorScheme(
            primary = iceBlue,
            onPrimary = Color(0xFF041022),
            primaryContainer = Color(0xFF12325C),
            onPrimaryContainer = Color(0xFFDCEEFF),

            secondary = silver,
            onSecondary = midnightNavy,
            secondaryContainer = Color(0xFF18314E),
            onSecondaryContainer = Color(0xFFEDF5FF),

            tertiary = Color(0xFF8CC5FF),
            onTertiary = Color(0xFF041022),
            tertiaryContainer = Color(0xFF112947),
            onTertiaryContainer = Color(0xFFE0F0FF),

            error = Color(0xFFFF6B81),
            errorContainer = Color(0xFF5E1624),
            onErrorContainer = Color(0xFFFFDADE),
            onError = Color(0xFF3B000C),

            background = backgroundCol,
            onBackground = Color(0xFFEDF5FF),
            surface = surfaceCol,
            onSurface = Color(0xFFEDF5FF),
            surfaceContainer = if (amoled) AmoledSurfaceContainer else deepBlue,
            surfaceContainerHigh = if (amoled) AmoledSurfaceContainerHigh else Color(0xFF0E2442),
            surfaceContainerHighest = if (amoled) AmoledSurfaceContainerHighest else Color(0xFF143056),
            surfaceContainerLow = surfaceLowCol,
            surfaceContainerLowest = surfaceLowestCol,
            surfaceVariant = if (amoled) AmoledSurfaceVariant else Color(0xFF0F2544),
            onSurfaceVariant = Color(0xFF9EAFC4),

            outline = Color(0xFF28466E),
            outlineVariant = Color(0xFF172E4D),

            inverseSurface = Color(0xFFEDF5FF),
            inverseOnSurface = midnightNavy,
            inversePrimary = Color(0xFF2563EB),
            scrim = Color.Black,
        )
    }

    /**
     * WAVESYNX Minimalist Luxury Light Scheme:
     * Pure White (#FFFFFF), Soft Grey (#F5F5F7), Deep Violet (#3E2F84), Soft Lavender (#A78BFA),
     * Near Black (#111827) & Cool Grey (#6B7280).
     */
    fun buildLastWaveLightScheme(@Suppress("UNUSED_PARAMETER") liquidGlass: Boolean = false): ColorScheme {
        val deepViolet = Color(0xFF3E2F84)
        val softLavender = Color(0xFFA78BFA)
        val nearBlack = Color(0xFF111827)
        val coolGrey = Color(0xFF6B7280)

        return lightColorScheme(
            primary = deepViolet,
            onPrimary = Color.White,
            primaryContainer = Color(0xFFEDE9FE),
            onPrimaryContainer = Color(0xFF2E1065),

            secondary = softLavender,
            onSecondary = nearBlack,
            secondaryContainer = Color(0xFFF3F0FF),
            onSecondaryContainer = deepViolet,

            tertiary = Color(0xFF6366F1),
            onTertiary = Color.White,
            tertiaryContainer = Color(0xFFE0E7FF),
            onTertiaryContainer = Color(0xFF1E1B4B),

            error = Color(0xFFDC2626),
            errorContainer = Color(0xFFFEE2E2),
            onErrorContainer = Color(0xFF7F1D1D),
            onError = Color.White,

            background = Color(0xFFFFFFFF),
            onBackground = nearBlack,
            surface = Color(0xFFFFFFFF),
            onSurface = nearBlack,
            surfaceContainer = Color(0xFFF5F5F7),
            surfaceContainerHigh = Color(0xFFEEEEF2),
            surfaceContainerHighest = Color(0xFFE5E5EC),
            surfaceContainerLow = Color(0xFFFAFAFC),
            surfaceContainerLowest = Color(0xFFFFFFFF),
            surfaceVariant = Color(0xFFF3F4F6),
            onSurfaceVariant = coolGrey,

            outline = Color(0xFFD1D5DB),
            outlineVariant = Color(0xFFE5E7EB),

            inverseSurface = nearBlack,
            inverseOnSurface = Color.White,
            inversePrimary = softLavender,
            scrim = Color.Black,
        )
    }

    internal fun contrast(a: Color, b: Color): Double {
        val la = a.luminance() + 0.05
        val lb = b.luminance() + 0.05
        return maxOf(la, lb) / minOf(la, lb)
    }
}

/** Kept for readability at call sites that only care about hue distance. */
internal fun hueDelta(a: Int, b: Int): Int = abs(a - b).let { minOf(it, 360 - it) }
