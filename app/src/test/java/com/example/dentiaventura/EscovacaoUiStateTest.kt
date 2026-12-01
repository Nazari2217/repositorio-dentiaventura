package com.example.dentiaventura

import com.example.dentiaventura.ui.escovacao.EscovacaoUiState
import org.junit.Assert.assertEquals
import org.junit.Test

class EscovacaoUiStateTest {
    @Test
    fun etapas_mudamConformeOTempo() {
        assertEquals(0, EscovacaoUiState(tempoRestante = 120).etapa)
        assertEquals(1, EscovacaoUiState(tempoRestante = 90).etapa)
        assertEquals(2, EscovacaoUiState(tempoRestante = 60).etapa)
        assertEquals(3, EscovacaoUiState(tempoRestante = 30).etapa)
    }

    @Test
    fun progresso_vaiDeZeroAUm() {
        assertEquals(0f, EscovacaoUiState(tempoRestante = 120).progresso, 0.001f)
        assertEquals(1f, EscovacaoUiState(tempoRestante = 0).progresso, 0.001f)
    }
}
