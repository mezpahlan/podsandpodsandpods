package uk.co.mezpahlan.pods.core.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val DarkColourScheme = darkColorScheme(
    primary = Purple80,
    secondary = PurpleGrey80,
    tertiary = Pink80
)

private val LightColourScheme = lightColorScheme(
    primary = Purple40,
    secondary = PurpleGrey40,
    tertiary = Pink40

    /* Other default colours to override
    background = Color(0xFFFFFBFE),
    surface = Color(0xFFFFFBFE),
    onPrimary = Color.White,
    onSecondary = Color.White,
    onTertiary = Color.White,
    onBackground = Color(0xFF1C1B1F),
    onSurface = Color(0xFF1C1B1F),
    */
)

@Composable
internal expect fun platformDynamicColourScheme(darkTheme: Boolean): ColorScheme?

@Composable
fun PodsAndPodsAndPodsAndPodsTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+
    dynamicColour: Boolean = true,
    content: @Composable () -> Unit
) {
    val colourScheme = when {
        dynamicColour -> platformDynamicColourScheme(darkTheme)
            ?: if (darkTheme) DarkColourScheme else LightColourScheme

        darkTheme -> DarkColourScheme
        else -> LightColourScheme
    }

    MaterialTheme(
        colorScheme = colourScheme,
        typography = Typography,
        content = content
    )
}