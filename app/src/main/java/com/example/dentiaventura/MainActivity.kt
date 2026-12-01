package com.example.dentiaventura

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.dentiaventura.ui.AppViewModelFactory
import com.example.dentiaventura.ui.navigation.DentiAventuraApp
import com.example.dentiaventura.ui.theme.DentiAventuraTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val container = (application as DentiAventuraApplication).container
        val factory = AppViewModelFactory(container)
        setContent {
            DentiAventuraTheme {
                DentiAventuraApp(factory)
            }
        }
    }
}
