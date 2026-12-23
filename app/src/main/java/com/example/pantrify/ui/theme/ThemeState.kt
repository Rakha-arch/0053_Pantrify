package com.example.pantrify.ui.theme

import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

/**
 * Menyimpan pilihan mode tampilan (gelap / terang) dan menyimpannya ke
 * SharedPreferences agar tetap dipakai saat aplikasi dibuka kembali.
 */
object ThemeState {
    private const val PREFS = "pantrify_settings"
    private const val KEY_DARK = "dark_mode"

    var dark by mutableStateOf(true)
        private set

    fun init(context: Context) {
        val prefs = context.applicationContext.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        dark = prefs.getBoolean(KEY_DARK, true)
    }

    fun set(context: Context, value: Boolean) {
        dark = value
        context.applicationContext
            .getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .edit()
            .putBoolean(KEY_DARK, value)
            .apply()
    }

    fun toggle(context: Context) = set(context, !dark)
}
