package com.example.obfuscatormaster.ui.features.validator

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.obfuscatormaster.ui.components.LottieLoader

@Composable
fun ValidatorScreen(viewModel: ValidatorViewModel = viewModel()) {
    val state by viewModel.uiState.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Verificador de Código",
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.secondary
        )

        OutlinedTextField(
            value = state.inputCode,
            onValueChange = viewModel::onCodeChange,
            label = { Text("Pega el código ofuscado aquí") },
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp),
            placeholder = { Text("import java.util.Base64...") }
        )

        Button(
            onClick = { viewModel.validateCode() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("VERIFICAR Y DECODIFICAR")
        }

        // Resultados
        if (state.isValidated) {
            Card(
                colors = CardDefaults.cardColors(
                    // Fondo Verde claro si es éxito, Rojo claro si es error
                    containerColor = if (state.isSuccess) Color(0xFFE8F5E9) else Color(0xFFFFEBEE)
                ),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Animación Check o Error
                    LottieLoader(
                        fileName = if (state.isSuccess) "anim_success.json" else "anim_error.json",
                        modifier = Modifier.size(50.dp),
                        iterations = 1
                    )

                    Spacer(modifier = Modifier.width(16.dp))

                    Column {
                        // Título (Válido / Error)
                        Text(
                            text = if (state.isSuccess) "Código Válido" else "Error",
                            style = MaterialTheme.typography.titleMedium,
                            color = if (state.isSuccess) Color(0xFF2E7D32) else Color(0xFFC62828)
                        )

                        // Mensaje Decodificado (Ej: "emanuel")
                        Text(
                            text = state.decodedMessage,
                            style = MaterialTheme.typography.bodyMedium,
                            // CORRECCIÓN AQUÍ: Forzamos el color negro para que contraste con el fondo claro
                            color = Color.Black
                        )
                    }
                }
            }
        }
    }
}