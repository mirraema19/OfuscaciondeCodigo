package com.example.obfuscatormaster

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.example.obfuscatormaster.ui.navigation.AppNavigation
import com.example.obfuscatormaster.ui.theme.ObfuscatormasterTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Habilita el modo borde a borde (barra de estado transparente)
        enableEdgeToEdge()

        setContent {
            // Aplicamos el tema generado por Android Studio o el personalizado
            ObfuscatormasterTheme {
                // Surface actúa como el contenedor raíz con el color de fondo del tema
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    // Llamamos al sistema de navegación que gestiona:
                    // Home -> Ofuscador / Validador
                    AppNavigation()
                }
            }
        }
    }
}