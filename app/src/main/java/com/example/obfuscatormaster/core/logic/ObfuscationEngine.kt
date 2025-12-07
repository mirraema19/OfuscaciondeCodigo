package com.example.obfuscatormaster.core.logic

import java.util.Base64
import kotlin.random.Random

object ObfuscationEngine {

    fun obfuscateText(input: String): String {
        // 1. Codificar a Base64
        val encodedBytes = Base64.getEncoder().encode(input.toByteArray())
        val base64String = String(encodedBytes)

        // 2. Generar nombres de variables aleatorios (Ej: _0xA1)
        val var1 = generateRandomHexName()
        var var2 = generateRandomHexName()

        // Evitar colisiones de nombres
        while (var1 == var2) { var2 = generateRandomHexName() }

        // 3. Construir el código Kotlin
        return """
            import java.util.Base64
            
            fun main() {
                val $var1 = "$base64String"
                val $var2 = String(Base64.getDecoder().decode($var1))
                println($var2)
            }
        """.trimIndent()
    }

    private fun generateRandomHexName(): String {
        val hexChars = "0123456789ABCDEF"
        val suffix = (1..2).map { hexChars[Random.nextInt(hexChars.length)] }.joinToString("")
        return "_0x$suffix"
    }
}