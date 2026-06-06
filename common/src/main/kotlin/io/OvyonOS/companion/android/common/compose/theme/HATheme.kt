package io.OvyonOS.companion.android.common.compose.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.unit.TextUnit

object HADimens {
    val SPACE1: Dp = 4.dp
    val SPACE2: Dp = 8.dp
    val SPACE3: Dp = 12.dp
    val SPACE4: Dp = 16.dp
    val SPACE5: Dp = 20.dp
    val SPACE6: Dp = 24.dp
    val SPACE8: Dp = 32.dp
}

object HATextStyle {
    val Body: TextStyle = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp,
    )
    val BodyMedium: TextStyle = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Medium,
        fontSize = 14.sp,
    )
    val Headline: TextStyle = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Bold,
        fontSize = 20.sp,
    )
    val HeadlineMedium: TextStyle = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Bold,
        fontSize = 16.sp,
    )
    val Link: TextStyle = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp,
    )
    val UserInput: TextStyle = TextStyle(
        fontFamily = FontFamily.Monospace,
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp,
    )
    val Button: TextStyle = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Medium,
        fontSize = 14.sp,
    )
}

object HAFontSize {
    val S: TextUnit = 12.sp
}

object HARadius {
    val XL: Dp = 12.dp
}

object HASize {
    val X5L: Dp = 56.dp
}

object HABorderWidth {
    val S: Dp = 1.dp
}

object HABrandColors {
    val Blue: Color = Color(0xFFFF6B35)
    val Background: Color = Color(0xFFF5F5F5)
}

val MaxButtonWidth: Dp = 400.dp

private val haLightMaterial3 = lightColorScheme(
    primary = Color(0xFFFF6B35),
    onPrimary = Color.White,
    secondary = Color(0xFF0F3460),
    onSecondary = Color.White,
    background = Color(0xFFFAFAFA),
    onBackground = Color(0xFF1A1A2E),
    surface = Color(0xFFFAFAFA),
    onSurface = Color(0xFF1A1A2E),
    error = Color(0xFFE94560),
    onError = Color.White,
)

private val haDarkMaterial3 = darkColorScheme(
    primary = Color(0xFFFF6B35),
    onPrimary = Color.White,
    secondary = Color(0xFF0F3460),
    onSecondary = Color.White,
    background = Color(0xFF1A1A2E),
    onBackground = Color(0xFFFFDBCA),
    surface = Color(0xFF121212),
    onSurface = Color(0xFFFFDBCA),
    error = Color(0xFFE94560),
    onError = Color.White,
)

@Composable
fun HATheme(content: @Composable () -> Unit) {
    val isDark = isSystemInDarkTheme()
    val haColorScheme = if (isDark) DarkHAColorScheme else LightHAColorScheme
    val materialColors = if (isDark) haDarkMaterial3 else haLightMaterial3

    MaterialTheme(
        colorScheme = materialColors,
        content = {
            CompositionLocalProvider(
                LocalHAColorScheme provides haColorScheme,
                content = content,
            )
        },
    )
}

@Composable
fun HAThemeForPreview(content: @Composable () -> Unit) {
    HATheme(content = content)
}
