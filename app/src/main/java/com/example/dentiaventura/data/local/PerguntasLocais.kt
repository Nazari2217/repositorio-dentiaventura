package com.example.dentiaventura.data.local

import com.example.dentiaventura.domain.Pergunta

/** Perguntas embutidas no app: usadas quando a API não responde (modo offline). */
object PerguntasLocais {
    val lista = listOf(
        Pergunta(
            "Qual destes lanches é melhor para os seus dentes?",
            listOf("🍎 Maçã", "🍬 Bala mole", "🥤 Refrigerante"),
            0,
            "Frutas são uma opção mais saudável para os dentes."
        ),
        Pergunta(
            "Quando devemos escovar os dentes?",
            listOf("Só quando doer", "Depois de comer e antes de dormir", "Uma vez por semana"),
            1,
            "Escovar todos os dias ajuda a remover restos de comida e proteger os dentes."
        ),
        Pergunta(
            "O que usamos para limpar os dentes?",
            listOf("Escova e pasta de dentes", "Apenas água", "Uma toalha"),
            0,
            "A escova e a pasta ajudam na higiene dos dentes."
        ),
        Pergunta(
            "Quanto tempo dura a escovação guiada?",
            listOf("30 segundos", "1 minuto", "2 minutos"),
            2,
            "A escovação guiada do DentiAventura dura 2 minutos."
        ),
        Pergunta(
            "Também devemos limpar a língua?",
            listOf("Sim", "Não", "Somente uma vez por mês"),
            0,
            "A língua também faz parte da higiene da boca."
        )
    )
}
