package com.example.pantrify

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.pantrify.navigation.PantrifyApp
import com.example.pantrify.network.ServerConfig
import com.example.pantrify.notification.ExpiryNotification
import com.example.pantrify.ui.theme.PantrifyTheme
import com.example.pantrify.ui.theme.ThemeState

/**
 * Activity tunggal. Routing antar layar ada di navigation/AppNavigation.kt.
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        ServerConfig.init(this)
        ThemeState.init(this)
        ExpiryNotification.createChannel(this)
        setContent {
            PantrifyTheme {
                PantrifyApp()
            }
        }
    }
}
