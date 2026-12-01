package com.example.dentiaventura.domain

/** Regras puras (sem Android) para decidir quais medalhas o jogador ganhou. */
object CalculadoraMedalhas {

    const val DIAS_SEQUENCIA = 3
    const val ESCOVACOES_POR_DIA = 3

    fun calcular(
        totalEscovacoes: Int,
        diasCompletos: Int,
        sequenciaAtual: Int,
        quizPerfeitos: Int
    ): List<Medalha> = listOf(
        Medalha("🥇", "Primeira escovação", "Faça sua primeira escovação guiada.", totalEscovacoes >= 1),
        Medalha("🌟", "Dia completo", "Escove de manhã, de tarde e de noite no mesmo dia.", diasCompletos >= 1),
        Medalha("🔥", "Grande sequência", "Escove em $DIAS_SEQUENCIA dias seguidos.", sequenciaAtual >= DIAS_SEQUENCIA),
        Medalha("🏅", "Mestre do quiz", "Acerte todas as perguntas do quiz.", quizPerfeitos >= 1)
    )

    /**
     * Quantos dias seguidos o jogador escovou, contando de hoje (ou de ontem, se ainda
     * não escovou hoje) para trás. [dias] são números de dia (epoch day) distintos.
     */
    fun sequenciaAtual(dias: Collection<Long>, hoje: Long): Int {
        val conjunto = dias.toSet()
        var dia = when {
            hoje in conjunto -> hoje
            hoje - 1 in conjunto -> hoje - 1
            else -> return 0
        }
        var total = 0
        while (dia in conjunto) {
            total++
            dia--
        }
        return total
    }
}
