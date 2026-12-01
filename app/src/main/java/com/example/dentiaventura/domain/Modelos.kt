package com.example.dentiaventura.domain

import java.util.Calendar

enum class Periodo(val rotulo: String) {
    MANHA("Manhã"),
    TARDE("Tarde"),
    NOITE("Noite");

    companion object {
        fun deHora(hora: Int): Periodo = when (hora) {
            in 0..11 -> MANHA
            in 12..17 -> TARDE
            else -> NOITE
        }

        fun agora(): Periodo = deHora(Calendar.getInstance().get(Calendar.HOUR_OF_DAY))
    }
}

data class Perfil(
    val nome: String = NOME_PADRAO,
    val avatar: String = AVATAR_PADRAO
) {
    companion object {
        const val NOME_PADRAO = "Aventureiro"
        const val AVATAR_PADRAO = "🦷"
        const val TAMANHO_MAX_NOME = 20
        val AVATARES = listOf("🦷", "🐰", "🦁", "🐼", "🐸", "🐯")
    }
}

data class Pergunta(
    val pergunta: String,
    val alternativas: List<String>,
    val respostaCorreta: Int,
    val explicacao: String
)

data class Medalha(
    val emoji: String,
    val titulo: String,
    val descricao: String,
    val desbloqueada: Boolean
)
