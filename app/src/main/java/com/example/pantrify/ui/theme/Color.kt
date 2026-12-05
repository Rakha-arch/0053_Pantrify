package com.example.pantrify.ui.theme

import androidx.compose.ui.graphics.Color

/**
 * Palet warna Pantrify. Dua palet (gelap & terang) memakai nama token yang sama
 * sehingga seluruh layar otomatis ikut berubah saat mode diganti.
 */
data class Palette(
    val ink: Color,
    val panel: Color,
    val panelDeep: Color,
    val line: Color,
    val textMain: Color,
    val textMuted: Color,
    val accent: Color,
    val onAccent: Color,
    val accentSoft: Color,
    val amber: Color,
    val amberSoft: Color,
    val danger: Color,
    val dangerSoft: Color,
    val success: Color,
    val successSoft: Color,
    val disabledContainer: Color,
    val disabledContent: Color
)

val DarkPalette = Palette(
    ink = Color(0xFF16181D),
    panel = Color(0xFF20242B),
    panelDeep = Color(0xFF1A1D23),
    line = Color(0xFF323843),
    textMain = Color(0xFFF4F6FA),
    textMuted = Color(0xFFA8B0BE),
    accent = Color(0xFF5B8DEF),
    onAccent = Color(0xFFFFFFFF),
    accentSoft = Color(0xFF1E2A3F),
    amber = Color(0xFFFBBF24),
    amberSoft = Color(0xFF33291A),
    danger = Color(0xFFF87171),
    dangerSoft = Color(0xFF3A1D1D),
    success = Color(0xFF4ADE80),
    successSoft = Color(0xFF17301F),
    disabledContainer = Color(0xFF3A404B),
    disabledContent = Color(0xFF7C8593)
)

val LightPalette = Palette(
    ink = Color(0xFFF6F8FC),
    panel = Color(0xFFFFFFFF),
    panelDeep = Color(0xFFF1F4FA),
    line = Color(0xFFE2E8F0),
    textMain = Color(0xFF0F172A),
    textMuted = Color(0xFF64748B),
    accent = Color(0xFF2563EB),
    onAccent = Color(0xFFFFFFFF),
    accentSoft = Color(0xFFDBEAFE),
    amber = Color(0xFFB45309),
    amberSoft = Color(0xFFFEF3C7),
    danger = Color(0xFFDC2626),
    dangerSoft = Color(0xFFFEE2E2),
    success = Color(0xFF15803D),
    successSoft = Color(0xFFDCFCE7),
    disabledContainer = Color(0xFFCBD5E1),
    disabledContent = Color(0xFF94A3B8)
)

internal val currentPalette: Palette
    get() = if (ThemeState.dark) DarkPalette else LightPalette

// Token warna dipakai seluruh layar; otomatis mengikuti mode aktif
val Ink: Color get() = currentPalette.ink
val Panel: Color get() = currentPalette.panel
val PanelDeep: Color get() = currentPalette.panelDeep
val Line: Color get() = currentPalette.line
val TextMain: Color get() = currentPalette.textMain
val TextMuted: Color get() = currentPalette.textMuted
val Accent: Color get() = currentPalette.accent
val OnAccent: Color get() = currentPalette.onAccent
val AccentSoft: Color get() = currentPalette.accentSoft
val Amber: Color get() = currentPalette.amber
val AmberSoft: Color get() = currentPalette.amberSoft
val Danger: Color get() = currentPalette.danger
val DangerSoft: Color get() = currentPalette.dangerSoft
val Success: Color get() = currentPalette.success
val SuccessSoft: Color get() = currentPalette.successSoft
val DisabledContainer: Color get() = currentPalette.disabledContainer
val DisabledContent: Color get() = currentPalette.disabledContent
