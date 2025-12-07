package com.example.obfuscatormaster.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp

@Composable
fun CodeViewerCard(code: String) {
    Card(
        shape = RoundedCornerShape(8.dp),
        modifier = Modifier.padding(vertical = 8.dp)
    ) {
        Text(
            text = code,
            modifier = Modifier
                .background(Color(0xFF2B2B2B)) // Fondo oscuro tipo IDE
                .padding(16.dp)
                .horizontalScroll(rememberScrollState()),
            color = Color(0xFFCC7832), // Color tipo naranja Java/Kotlin
            fontFamily = FontFamily.Monospace,
            style = MaterialTheme.typography.bodySmall
        )
    }
}