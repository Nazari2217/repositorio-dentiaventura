package com.example.dentiaventura.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.ui.graphics.vector.ImageVector

sealed class Rota(val rota: String, val rotulo: String, val icone: ImageVector?) {
    data object Inicio : Rota("inicio", "Início", Icons.Filled.Home)
    data object Rotina : Rota("rotina", "Rotina", Icons.Filled.CalendarMonth)
    data object Medalhas : Rota("medalhas", "Medalhas", Icons.Filled.EmojiEvents)
    data object Quiz : Rota("quiz", "Quiz", Icons.Filled.Quiz)
    data object Perfil : Rota("perfil", "Perfil", Icons.Filled.Person)

    /** Tela cheia (sem barra de navegação), aberta por cima do Início. */
    data object Escovacao : Rota("escovacao", "Escovação", null)

    companion object {
        val abas = listOf(Inicio, Rotina, Medalhas, Quiz, Perfil)
    }
}
