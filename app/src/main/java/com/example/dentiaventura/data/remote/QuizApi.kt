package com.example.dentiaventura.data.remote

import retrofit2.http.GET

data class PerguntaDto(
    val pergunta: String? = null,
    val alternativas: List<String>? = null,
    val respostaCorreta: Int? = null,
    val explicacao: String? = null
)

interface QuizApi {
    @GET("perguntas.json")
    suspend fun buscarPerguntas(): List<PerguntaDto>
}
