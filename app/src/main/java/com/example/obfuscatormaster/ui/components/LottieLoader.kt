package com.example.obfuscatormaster.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import com.airbnb.lottie.compose.*

@Composable
fun LottieLoader(
    fileName: String, // Ej: "anim_success.json"
    modifier: Modifier = Modifier,
    iterations: Int = LottieConstants.IterateForever
) {
    val context = LocalContext.current

    // Convertir nombre de archivo (String) a Resource ID (Int) dinámicamente
    val rawResId = remember(fileName) {
        val nameWithoutExtension = fileName.substringBefore(".")
        context.resources.getIdentifier(nameWithoutExtension, "raw", context.packageName)
    }

    if (rawResId != 0) {
        val composition by rememberLottieComposition(LottieCompositionSpec.RawRes(rawResId))

        val progress by animateLottieCompositionAsState(
            composition = composition,
            iterations = iterations
        )

        LottieAnimation(
            composition = composition,
            progress = { progress },
            modifier = modifier
        )
    }
}