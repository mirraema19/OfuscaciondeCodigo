package com.example.obfuscatormaster.ui.features.obfuscator

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.obfuscatormaster.ui.components.CodeViewerCard
import com.example.obfuscatormaster.ui.components.LottieLoader

@Composable
fun ObfuscatorScreen(viewModel: ObfuscatorViewModel = viewModel()) {
    val state by viewModel.uiState.collectAsState()
    val clipboardManager = LocalClipboardManager.current
    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(scrollState),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Generador de Ofuscación",
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary
        )

        OutlinedTextField(
            value = state.inputText,
            onValueChange = viewModel::onInputChange,
            label = { Text("Texto a ocultar") },
            modifier = Modifier.fillMaxWidth(),
            minLines = 3,
            leadingIcon = { Icon(Icons.Default.Lock, contentDescription = null) }
        )

        Button(
            onClick = { viewModel.obfuscate() },
            modifier = Modifier.fillMaxWidth(),
            enabled = !state.isLoading && state.inputText.isNotEmpty()
        ) {
            Text("OFUSCAR CÓDIGO")
        }

        // Zona de Animación y Resultados
        Box(modifier = Modifier.fillMaxWidth()) {
            if (state.isLoading) {
                // Animación de carga centrada en el Box
                LottieLoader(
                    fileName = "anim_loading_code.json",
                    modifier = Modifier
                        .size(200.dp)
                        .align(Alignment.Center)
                )
            } else {
                // SOLUCIÓN AL ERROR:
                // Envolvemos el resultado en una Column para que AnimatedVisibility
                // funcione correctamente dentro de ella.
                Column(modifier = Modifier.fillMaxWidth()) {
                    AnimatedVisibility(
                        visible = state.resultParams != null,
                        enter = fadeIn() + expandVertically()
                    ) {
                        state.resultParams?.let { code ->
                            Column {
                                CodeViewerCard(code = code)

                                Spacer(modifier = Modifier.height(8.dp))

                                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    OutlinedButton(
                                        onClick = {
                                            clipboardManager.setText(AnnotatedString(code))
                                        },
                                        modifier = Modifier.weight(1f)
                                    ) {
                                        Text("Copiar")
                                    }
                                    OutlinedButton(
                                        onClick = { /* Lógica futura de exportar */ },
                                        modifier = Modifier.weight(1f)
                                    ) {
                                        Text("Exportar .kt")
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}