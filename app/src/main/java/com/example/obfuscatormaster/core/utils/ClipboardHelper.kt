package com.example.obfuscatormaster.core.utils

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.widget.Toast

object ClipboardHelper {
    fun copyToClipboard(context: Context, label: String, text: String) {
        val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
        val clip = ClipData.newPlainText(label, text)
        clipboard.setPrimaryClip(clip)

        // Feedback visual nativo si se desea, aunque la UI suele manejar su propio feedback
        Toast.makeText(context, "Copiado al portapapeles", Toast.LENGTH_SHORT).show()
    }
}