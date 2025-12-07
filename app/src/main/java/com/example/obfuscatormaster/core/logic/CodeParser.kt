package com.example.obfuscatormaster.core.logic

import java.util.Base64

object CodeParser {

    /**
     * Intenta encontrar una cadena Base64 asignada a una variable y decodificarla.
     */
    fun extractAndDecode(code: String): Result<String> {
        return try {
            // Regex: Busca val algo = "CADENA_BASE64"
            // Captura el contenido dentro de las comillas
            val regex = Regex("val\\s+[a-zA-Z0-9_]+\\s*=\\s*\"([A-Za-z0-9+/=]+)\"")

            val matchResult = regex.find(code)

            if (matchResult != null) {
                val base64Found = matchResult.groupValues[1]
                val decodedBytes = Base64.getDecoder().decode(base64Found)
                Result.success(String(decodedBytes))
            } else {
                Result.failure(Exception("No se encontró una cadena Base64 válida."))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}