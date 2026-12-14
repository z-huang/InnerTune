package com.zionhuang.music.ui.theme

import android.graphics.Bitmap
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.material3.Shapes
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.runtime.saveable.Saver
import androidx.compose.runtime.saveable.SaverScope
import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.palette.graphics.Palette
import com.google.material.color.dynamiccolor.DynamicScheme
import com.google.material.color.hct.Hct
import com.google.material.color.scheme.SchemeTonalSpot
import com.google.material.color.score.Score

val DefaultThemeColor = Color(0xFF4285F4)

enum class VisualTheme {
    DEFAULT,
    IOS_BUBBLE
}

val LocalVisualTheme = staticCompositionLocalOf { VisualTheme.DEFAULT }

private val IOSBubbleLightColorScheme = lightColorScheme(
    primary = Color(0xFF647FFF),
    onPrimary = Color.White,
    primaryContainer = Color(0xFFE2E8FF),
    onPrimaryContainer = Color(0xFF263B7D),
    secondary = Color(0xFF9277DE),
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFECE5FF),
    onSecondaryContainer = Color(0xFF392664),
    tertiary = Color(0xFFD98CB2),
    onTertiary = Color.White,
    tertiaryContainer = Color(0xFFFFE1EF),
    onTertiaryContainer = Color(0xFF5A2942),
    background = Color(0xFFF6F7FF),
    onBackground = Color(0xFF202239),
    surface = Color(0xFFFCFCFF),
    onSurface = Color(0xFF202239),
    surfaceVariant = Color(0xFFE9EAF5),
    onSurfaceVariant = Color(0xFF5B5D73),
    outline = Color(0xFFB4B7CC),
    outlineVariant = Color(0xFFD9DBE9),
)

private val IOSBubbleDarkColorScheme = darkColorScheme(
    primary = Color(0xFFB8C5FF),
    onPrimary = Color(0xFF253A7A),
    primaryContainer = Color(0xFF3B5192),
    onPrimaryContainer = Color(0xFFE1E7FF),
    secondary = Color(0xFFD0BCFF),
    onSecondary = Color(0xFF3B2A63),
    secondaryContainer = Color(0xFF514078),
    onSecondaryContainer = Color(0xFFECE3FF),
    tertiary = Color(0xFFFFB1D0),
    onTertiary = Color(0xFF5A2942),
    tertiaryContainer = Color(0xFF773E5B),
    onTertiaryContainer = Color(0xFFFFD9E9),
    background = Color(0xFF171824),
    onBackground = Color(0xFFE7E7F5),
    surface = Color(0xFF1D1E2B),
    onSurface = Color(0xFFE7E7F5),
    surfaceVariant = Color(0xFF424354),
    onSurfaceVariant = Color(0xFFC4C5D8),
    outline = Color(0xFF8E90A6),
    outlineVariant = Color(0xFF424354),
)

@Composable
fun InnerTuneTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    pureBlack: Boolean = false,
    themeColor: Color = DefaultThemeColor,
    visualTheme: VisualTheme = VisualTheme.DEFAULT,
    content: @Composable () -> Unit,
) {
    val context = LocalContext.current
    val colorScheme = remember(darkTheme, pureBlack, themeColor, visualTheme) {
        when (visualTheme) {
            VisualTheme.IOS_BUBBLE -> {
                (if (darkTheme) IOSBubbleDarkColorScheme else IOSBubbleLightColorScheme)
                    .pureBlack(darkTheme && pureBlack)
            }

            VisualTheme.DEFAULT -> {
                if (themeColor == DefaultThemeColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                    if (darkTheme) dynamicDarkColorScheme(context).pureBlack(pureBlack)
                    else dynamicLightColorScheme(context)
                } else {
                    SchemeTonalSpot(Hct.fromInt(themeColor.toArgb()), darkTheme, 0.0)
                        .toColorScheme()
                        .pureBlack(darkTheme && pureBlack)
                }
            }
        }
    }
    val shapes = remember(visualTheme) {
        if (visualTheme == VisualTheme.IOS_BUBBLE) {
            Shapes(
                small = RoundedCornerShape(24.dp),
                medium = RoundedCornerShape(26.dp),
                large = RoundedCornerShape(28.dp),
            )
        } else {
            Shapes()
        }
    }

    CompositionLocalProvider(LocalVisualTheme provides visualTheme) {
        MaterialTheme(
            colorScheme = colorScheme,
            shapes = shapes,
            typography = MaterialTheme.typography,
            content = content
        )
    }
}

fun Bitmap.extractThemeColor(): Color {
    val colorsToPopulation = Palette.from(this)
        .maximumColorCount(8)
        .generate()
        .swatches
        .associate { it.rgb to it.population }
    val rankedColors = Score.score(colorsToPopulation)
    return Color(rankedColors.first())
}

fun DynamicScheme.toColorScheme() = ColorScheme(
    primary = Color(primary),
    onPrimary = Color(onPrimary),
    primaryContainer = Color(primaryContainer),
    onPrimaryContainer = Color(onPrimaryContainer),
    inversePrimary = Color(inversePrimary),
    secondary = Color(secondary),
    onSecondary = Color(onSecondary),
    secondaryContainer = Color(secondaryContainer),
    onSecondaryContainer = Color(onSecondaryContainer),
    tertiary = Color(tertiary),
    onTertiary = Color(onTertiary),
    tertiaryContainer = Color(tertiaryContainer),
    onTertiaryContainer = Color(onTertiaryContainer),
    background = Color(background),
    onBackground = Color(onBackground),
    surface = Color(surface),
    onSurface = Color(onSurface),
    surfaceVariant = Color(surfaceVariant),
    onSurfaceVariant = Color(onSurfaceVariant),
    surfaceTint = Color(primary),
    inverseSurface = Color(inverseSurface),
    inverseOnSurface = Color(inverseOnSurface),
    error = Color(error),
    onError = Color(onError),
    errorContainer = Color(errorContainer),
    onErrorContainer = Color(onErrorContainer),
    outline = Color(outline),
    outlineVariant = Color(outlineVariant),
    scrim = Color(scrim),
    surfaceBright = Color(surfaceBright),
    surfaceDim = Color(surfaceDim),
    surfaceContainer = Color(surfaceContainer),
    surfaceContainerHigh = Color(surfaceContainerHigh),
    surfaceContainerHighest = Color(surfaceContainerHighest),
    surfaceContainerLow = Color(surfaceContainerLow),
    surfaceContainerLowest = Color(surfaceContainerLowest)
)

fun ColorScheme.pureBlack(apply: Boolean) =
    if (apply) copy(
        surface = Color.Black,
        background = Color.Black
    ) else this

val ColorSaver = object : Saver<Color, Int> {
    override fun restore(value: Int): Color = Color(value)
    override fun SaverScope.save(value: Color): Int = value.toArgb()
}
