package com.example.dentiaventura.data.repository

import com.example.dentiaventura.data.local.PerguntasLocais
import com.example.dentiaventura.data.local.QuizDao
import com.example.dentiaventura.data.local.QuizResultadoEntity
import com.example.dentiaventura.data.remote.PerguntaDto
import com.example.dentiaventura.data.remote.QuizApi
import com.example.dentiaventura.domain.Pergunta
import java.io.IOException

class QuizRepository(
    private val api: QuizApi,
    private val quizDao: QuizDao
) {

    /** Busca as perguntas na API. Lança exceção se a rede falhar ou a resposta for inválida. */
    suspend fun buscarPerguntas(): List<Pergunta> {
        val perguntas = api.buscarPerguntas().mapNotNull { it.paraDominio() }
        if (perguntas.isEmpty()) throw IOException("A API não retornou perguntas válidas")
        return perguntas
    }

    fun perguntasOffline(): List<Pergunta> = PerguntasLocais.lista

    suspend fun salvarResultado(acertos: Int, total: Int) {
        quizDao.inserir(
            QuizResultadoEntity(acertos = acertos, total = total, timestamp = System.currentTimeMillis())
        )
    }

    private fun PerguntaDto.paraDominio(): Pergunta? {
        val texto = pergunta?.takeIf { it.isNotBlank() } ?: return null
        val opcoes = alternativas?.takeIf { it.size >= 2 } ?: return null
        val correta = respostaCorreta?.takeIf { it in opcoes.indices } ?: return null
        return Pergunta(texto, opcoes, correta, explicacao.orEmpty())
    }
}
