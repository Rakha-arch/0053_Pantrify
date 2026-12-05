package com.example.pantrify.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private fun schemeOf(p: Palette, dark: Boolean) = if (dark) {
    darkColorScheme(
        primary = p.accent,
        onPrimary = p.onAccent,
        primaryContainer = p.accentSoft,
        onPrimaryContainer = p.accent,
        secondary = p.accent,
        onSecondary = p.onAccent,
        secondaryContainer = p.accentSoft,
        onSecondaryContainer = p.accent,
        tertiary = p.accent,
        onTertiary = p.onAccent,
        background = p.ink,
        onBackground = p.textMain,
        surface = p.panel,
        onSurface = p.textMain,
        surfaceVariant = p.panelDeep,
        onSurfaceVariant = p.textMuted,
        surfaceContainer = p.panel,
        surfaceContainerHigh = p.panel,
        surfaceContainerHighest = p.panelDeep,
        outline = p.line,
        outlineVariant = p.line,
        error = p.danger,
        onError = p.panel,
        errorContainer = p.dangerSoft,
        onErrorContainer = p.danger
    )
} else {
    lightColorScheme(
        primary = p.accent,
        onPrimary = p.onAccent,
        primaryContainer = p.accentSoft,
        onPrimaryContainer = p.accent,
        secondary = p.accent,
        onSecondary = p.onAccent,
        secondaryContainer = p.accentSoft,
        onSecondaryContainer = p.accent,
        tertiary = p.accent,
        onTertiary = p.onAccent,
        background = p.ink,
        onBackground = p.textMain,
        surface = p.panel,
        onSurface = p.textMain,
        surfaceVariant = p.panelDeep,
        onSurfaceVariant = p.textMuted,
        surfaceContainer = p.panel,
        surfaceContainerHigh = p.panel,
        surfaceContainerHighest = p.panelDeep,
        outline = p.line,
        outlineVariant = p.line,
        error = p.danger,
        onError = p.panel,
        errorContainer = p.dangerSoft,
        onErrorContainer = p.danger
    )
}

@Composable
fun PantrifyTheme(
    darkTheme: Boolean = ThemeState.dark,
    content: @Composable () -> Unit
) {
    val palette = if (darkTheme) DarkPalette else LightPalette
    MaterialTheme(
        colorScheme = schemeOf(palette, darkTheme),
        typography = Typography,
        content = content
    )
}
