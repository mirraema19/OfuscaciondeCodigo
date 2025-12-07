package com.example.obfuscatormaster.ui.features.obfuscator

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.obfuscatormaster.core.logic.ObfuscationEngine
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ObfuscatorViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(ObfuscatorUiState())
    val uiState = _uiState.asStateFlow()

    fun onInputChange(text: String) {
        _uiState.value = _uiState.value.copy(inputText = text)
    }

    fun obfuscate() {
        if (_uiState.value.inputText.isBlank()) return

        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, resultParams = null)

            // Simular proceso complejo para mostrar animación Lottie
            delay(1500)

            val resultCode = ObfuscationEngine.obfuscateText(_uiState.value.inputText)

            _uiState.value = _uiState.value.copy(
                isLoading = false,
                resultParams = resultCode
            )
        }
    }
}

data class ObfuscatorUiState(
    val inputText: String = "",
    val isLoading: Boolean = false,
    val resultParams: String? = null
)