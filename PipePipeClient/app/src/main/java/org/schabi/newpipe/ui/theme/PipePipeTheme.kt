package org.schabi.newpipe.ui.theme

import android.content.Context
import android.os.Build
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import org.schabi.newpipe.util.ThemeHelper

private val FallbackLight = lightColorScheme(
    primary = Color(0xFFA93533),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFFFDAD6),
    onPrimaryContainer = Color(0xFF410005),
    secondary = Color(0xFF775653),
    onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFFFFDAD6),
    onSecondaryContainer = Color(0xFF2C1513),
    tertiary = Color(0xFF725B2E),
    onTertiary = Color(0xFFFFFFFF),
    tertiaryContainer = Color(0xFFFEDEA6),
    onTertiaryContainer = Color(0xFF261900),
    background = Color(0xFFFFF8F7),
    onBackground = Color(0xFF231919),
    surface = Color(0xFFFFF8F7),
    onSurface = Color(0xFF231919),
    surfaceVariant = Color(0xFFF5DDDB),
    onSurfaceVariant = Color(0xFF534342),
    surfaceDim = Color(0xFFE8D6D4),
    surfaceBright = Color(0xFFFFF8F7),
    surfaceContainerLowest = Color(0xFFFFFFFF),
    surfaceContainerLow = Color(0xFFFFF0EF),
    surfaceContainer = Color(0xFFFCEAE8),
    surfaceContainerHigh = Color(0xFFF6E4E2),
    surfaceContainerHighest = Color(0xFFF1DEDC),
    outline = Color(0xFF857371),
    outlineVariant = Color(0xFFD8C2BF),
)

private val FallbackDark = darkColorScheme(
    primary = Color(0xFFFFB3AD),
    onPrimary = Color(0xFF68000C),
    primaryContainer = Color(0xFF881D1E),
    onPrimaryContainer = Color(0xFFFFDAD6),
    secondary = Color(0xFFE7BDB9),
    onSecondary = Color(0xFF442927),
    secondaryContainer = Color(0xFF5D3F3C),
    onSecondaryContainer = Color(0xFFFFDAD6),
    tertiary = Color(0xFFE1C38C),
    onTertiary = Color(0xFF3F2D04),
    tertiaryContainer = Color(0xFF584419),
    onTertiaryContainer = Color(0xFFFEDEA6),
    background = Color(0xFF1A1111),
    onBackground = Color(0xFFF1DEDC),
    surface = Color(0xFF1A1111),
    onSurface = Color(0xFFF1DEDC),
    surfaceVariant = Color(0xFF534342),
    onSurfaceVariant = Color(0xFFD8C2BF),
    surfaceDim = Color(0xFF1A1111),
    surfaceBright = Color(0xFF423736),
    surfaceContainerLowest = Color(0xFF140C0C),
    surfaceContainerLow = Color(0xFF231919),
    surfaceContainer = Color(0xFF271D1D),
    surfaceContainerHigh = Color(0xFF322827),
    surfaceContainerHighest = Color(0xFF3D3231),
    outline = Color(0xFFA08C8A),
    outlineVariant = Color(0xFF534342),
)

/** App-wide Material 3 theme which follows the existing theme preferences. */
@Composable
fun PipePipeTheme(
    context: Context = LocalContext.current,
    content: @Composable () -> Unit
) {
    val configuration = LocalConfiguration.current
    val colors = remember(context, configuration) { colorSchemeFor(context) }
    MaterialTheme(colorScheme = colors, content = content)
}

private fun colorSchemeFor(context: Context): ColorScheme {
    val light = ThemeHelper.isLightThemeSelected(context)
    val base = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
        if (light) dynamicLightColorScheme(context) else dynamicDarkColorScheme(context)
    } else {
        if (light) FallbackLight else FallbackDark
    }
    if (light || !ThemeHelper.isBlackThemeSelected(context)) return base
    return base.copy(
        background = Color.Black,
        surface = Color.Black,
        surfaceDim = Color.Black,
        surfaceContainerLowest = Color.Black,
        surfaceContainerLow = Color(0xFF0A0A0A),
        surfaceContainer = Color(0xFF0F0F0F),
        surfaceContainerHigh = Color(0xFF171717),
        surfaceContainerHighest = Color(0xFF202020)
    )
}
