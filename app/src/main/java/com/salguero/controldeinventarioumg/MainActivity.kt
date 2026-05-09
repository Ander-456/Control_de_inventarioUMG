package com.salguero.controldeinventarioumg

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.salguero.controldeinventarioumg.ui.navigation.AppNavigation
import com.salguero.controldeinventarioumg.ui.theme.ControlDeInventarioUMGTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ControlDeInventarioUMGTheme {

                AppNavigation()
            }
        }
    }
}

