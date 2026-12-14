package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import com.example.myapplication.ui.CafeScreen

// Actividad principal: es lo primero que lanza Android al abrir la app.
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Define el contenido de la pantalla usando Jetpack Compose.
        setContent {
            // Envuelve la app en el tema visual de Material Design 3.
            MaterialTheme {
                // Carga nuestra pantalla principal delegándole toda la responsabilidad.
                CafeScreen()
            }
        }
    }
}