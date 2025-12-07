package com.example.obfuscatormaster.ui.features.validator


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.obfuscatormaster.core.logic.CodeParser
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ValidatorViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(ValidatorUiState())
    val uiState = _uiState.asStateFlow()

    fun onCodeChange(code: String) {
        // Reseteamos el estado de validación al escribir nuevo código
        _uiState.value = _uiState.value.copy(
            inputCode = code,
            isValidated = false,
            isSuccess = false,
            decodedMessage = ""
        )
    }

    fun validateCode() {
        val code = _uiState.value.inputCode
        if (code.isBlank()) return

        viewModelScope.launch {
            // Simulamos un pequeño delay para dar sensación de procesamiento
            delay(500)

            val result = CodeParser.extractAndDecode(code)

            if (result.isSuccess) {
                _uiState.value = _uiState.value.copy(
                    isValidated = true,
                    isSuccess = true,
                    decodedMessage = result.getOrDefault("")
                )
            } else {
                _uiState.value = _uiState.value.copy(
                    isValidated = true,
                    isSuccess = false,
                    decodedMessage = "No se encontró una cadena Base64 válida o el formato es incorrecto."
                )
            }
        }
    }
}

data class ValidatorUiState(
    val inputCode: String = "",
    val isValidated: Boolean = false,
    val isSuccess: Boolean = false,
    val decodedMessage: String = ""
)