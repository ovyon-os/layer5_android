package io.OvyonOS.companion.android.common.compose.theme

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

@Immutable
data class HAColorScheme(
    val colorSurfaceDefault: Color,
    val colorSurfaceLow: Color,
    val colorTextPrimary: Color,
    val colorTextSecondary: Color,
    val colorTextDisabled: Color,
    val colorFillPrimaryLoudResting: Color,
    val colorFillPrimaryLoudHover: Color,
    val colorFillPrimaryNormalResting: Color,
    val colorFillNeutralNormalResting: Color,
    val colorBorderDangerNormal: Color,
    val colorBorderNeutralQuiet: Color,
    val colorOnPrimaryNormal: Color,
    val colorOnNeutralNormal: Color,
    val colorOnNeutralQuiet: Color,
    val colorOnDangerNormal: Color,
    val colorOnDangerQuiet: Color,
    val colorOnSuccessNormal: Color,
)

val LightHAColorScheme = HAColorScheme(
    colorSurfaceDefault = Color(0xFFFAFAFA),
    colorSurfaceLow = Color(0xFFF0F0F0),
    colorTextPrimary = Color(0xFF1A1A2E),
    colorTextSecondary = Color(0xFF5A5A7A),
    colorTextDisabled = Color(0xFF9E9EB0),
    colorFillPrimaryLoudResting = Color(0xFFFF6B35),
    colorFillPrimaryLoudHover = Color(0xFFE55A2B),
    colorFillPrimaryNormalResting = Color(0xFFFFF0E8),
    colorFillNeutralNormalResting = Color(0xFFF0F0F0),
    colorBorderDangerNormal = Color(0xFFE94560),
    colorBorderNeutralQuiet = Color(0xFFD0D0DC),
    colorOnPrimaryNormal = Color(0xFFFFFFFF),
    colorOnNeutralNormal = Color(0xFF1A1A2E),
    colorOnNeutralQuiet = Color(0xFF5A5A7A),
    colorOnDangerNormal = Color(0xFFFFFFFF),
    colorOnDangerQuiet = Color(0xFFE94560),
    colorOnSuccessNormal = Color(0xFF2ECC71),
)

val DarkHAColorScheme = HAColorScheme(
    colorSurfaceDefault = Color(0xFF121212),
    colorSurfaceLow = Color(0xFF1A1A2E),
    colorTextPrimary = Color(0xFFFFDBCA),
    colorTextSecondary = Color(0xFF9E9EB0),
    colorTextDisabled = Color(0xFF5A5A7A),
    colorFillPrimaryLoudResting = Color(0xFFFF6B35),
    colorFillPrimaryLoudHover = Color(0xFFE55A2B),
    colorFillPrimaryNormalResting = Color(0xFF2A1A10),
    colorFillNeutralNormalResting = Color(0xFF2A2A3A),
    colorBorderDangerNormal = Color(0xFFE94560),
    colorBorderNeutralQuiet = Color(0xFF3A3A4A),
    colorOnPrimaryNormal = Color(0xFFFFFFFF),
    colorOnNeutralNormal = Color(0xFFFFDBCA),
    colorOnNeutralQuiet = Color(0xFF9E9EB0),
    colorOnDangerNormal = Color(0xFFFFFFFF),
    colorOnDangerQuiet = Color(0xFFE94560),
    colorOnSuccessNormal = Color(0xFF2ECC71),
)

val LocalHAColorScheme = staticCompositionLocalOf { LightHAColorScheme }
