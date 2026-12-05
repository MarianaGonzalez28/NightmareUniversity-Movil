package com.mariana.nightmareuniversity

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.mariana.nightmareuniversity.navigation.AppNavigation
import com.mariana.nightmareuniversity.ui.theme.NightmareTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NightmareTheme {
                AppNavigation()
            }
        }
    }
}