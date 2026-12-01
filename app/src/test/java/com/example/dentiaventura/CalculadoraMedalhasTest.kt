package com.example.dentiaventura

import com.example.dentiaventura.domain.CalculadoraMedalhas
import com.example.dentiaventura.domain.Periodo
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class CalculadoraMedalhasTest {

    @Test
    fun semHistorico_todasBloqueadas() {
        val medalhas = CalculadoraMedalhas.calcular(0, 0, 0, 0)
        assertTrue(medalhas.none { it.desbloqueada })
    }

    @Test
    fun primeiraEscovacao_desbloqueiaApenasPrimeira() {
        val medalhas = CalculadoraMedalhas.calcular(1, 0, 1, 0)
        assertTrue(medalhas[0].desbloqueada)
        assertFalse(medalhas[1].desbloqueada)
    }

    @Test
    fun sequenciaDeTresDias_desbloqueiaGrandeSequencia() {
        assertTrue(CalculadoraMedalhas.calcular(3, 0, 3, 0)[2].desbloqueada)
        assertFalse(CalculadoraMedalhas.calcular(2, 0, 2, 0)[2].desbloqueada)
    }

    @Test
    fun sequenciaAtual_contaDiasSeguidosAteHoje() {
        assertEquals(3, CalculadoraMedalhas.sequenciaAtual(listOf(10L, 9L, 8L, 5L), hoje = 10L))
    }

    @Test
    fun sequenciaAtual_aindaValeSeSoEscovouOntem() {
        assertEquals(2, CalculadoraMedalhas.sequenciaAtual(listOf(9L, 8L), hoje = 10L))
    }

    @Test
    fun sequenciaAtual_quebraQuandoPassaUmDia() {
        assertEquals(0, CalculadoraMedalhas.sequenciaAtual(listOf(8L, 7L), hoje = 10L))
    }

    @Test
    fun periodo_deHora() {
        assertEquals(Periodo.MANHA, Periodo.deHora(7))
        assertEquals(Periodo.TARDE, Periodo.deHora(12))
        assertEquals(Periodo.NOITE, Periodo.deHora(18))
        assertEquals(Periodo.NOITE, Periodo.deHora(23))
    }
}
