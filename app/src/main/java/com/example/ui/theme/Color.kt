package com.example.ui.theme

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

// Brand Sheet Core Palette (เจ้าหลอกข่อย - JAOLOR KHOI)
val BrandPrimary = Color(0xFFE26F10)
val BrandSecondary = Color(0xFFFFAA52)
val BrandLight = Color(0xFFFFEFE0)
val BrandDark = Color(0xFFD96813)
val BrandBackground = Color(0xFFFAF2EA)
val BrandWhite = Color(0xFFFFFFFF)
val BrandDanger = Color(0xFFD32F4A)
val BrandDangerTint = Color(0xFFFDF0F2)
val BrandSuccess = Color(0xFF2E9D68)
val BrandSuccessTint = Color(0xFFEDF8F2)

// Warm Espresso Typography & Neutral Tokens
val BrandInk = Color(0xFF23140B)
val BrandInkSecondary = Color(0xFF5F4A3C)
val BrandInkMuted = Color(0xFF8C7566)
val BrandOutline = Color(0xFFEBD7C5)
val BrandNavBarBg = Color(0xFFFDF5EC)
val BrandNavPill = Color(0xFFFCE4CE)

// Call Guard & Smartwatch Deep Espresso Dark Palette
val CallGuardBackground = Color(0xFF26180E)
val CallGuardSurface = Color(0xFF3A281C)
val CallGuardWatchFace = Color(0xFF1D130B)
val CallGuardRingOuter = Color(0xFF4F3420)
val CallGuardMutedText = Color(0xFFCBB6A5)

@Immutable
data class JaolorExtendedColors(
    val primaryOrange: Color = BrandPrimary,
    val secondaryAmber: Color = BrandSecondary,
    val softPeach: Color = BrandLight,
    val deepOrange: Color = BrandDark,
    val creamBackground: Color = BrandBackground,
    val cardWhite: Color = BrandWhite,
    val dangerRed: Color = BrandDanger,
    val dangerTint: Color = BrandDangerTint,
    val successGreen: Color = BrandSuccess,
    val successTint: Color = BrandSuccessTint,
    val inkPrimary: Color = BrandInk,
    val inkSecondary: Color = BrandInkSecondary,
    val inkMuted: Color = BrandInkMuted,
    val warmOutline: Color = BrandOutline,
    val navBarBackground: Color = BrandNavBarBg,
    val navActivePill: Color = BrandNavPill,
    val callDarkBg: Color = CallGuardBackground,
    val callDarkSurface: Color = CallGuardSurface,
    val watchFaceBg: Color = CallGuardWatchFace,
    val callMutedText: Color = CallGuardMutedText
)

val LocalJaolorColors = staticCompositionLocalOf { JaolorExtendedColors() }
