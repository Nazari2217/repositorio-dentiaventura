package com.example.dentiaventura.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val AzulDenti = Color(0xFF087EA4)
val FundoDenti = Color(0xFFEAF9FF)
val VerdeAcerto = Color(0xFF2E9E5B)
val VermelhoErro = Color(0xFFD9534F)

private val Cores = lightColorScheme(
    primary = AzulDenti,
    background = FundoDenti,
    surface = FundoDenti
)

@Composable
fun DentiAventuraTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = Cores, content = content)
}
