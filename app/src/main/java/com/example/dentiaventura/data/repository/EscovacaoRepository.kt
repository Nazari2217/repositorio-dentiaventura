package com.example.dentiaventura.data.repository

import com.example.dentiaventura.data.local.EscovacaoDao
import com.example.dentiaventura.data.local.EscovacaoEntity
import com.example.dentiaventura.data.local.QuizDao
import com.example.dentiaventura.domain.CalculadoraMedalhas
import com.example.dentiaventura.domain.Medalha
import com.example.dentiaventura.domain.Periodo
import com.example.dentiaventura.util.diaLocal
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map

class EscovacaoRepository(
    private val escovacaoDao: EscovacaoDao,
    private val quizDao: QuizDao
) {

    /** Períodos (manhã/tarde/noite) já escovados hoje. */
    fun periodosDeHoje(): Flow<Set<Periodo>> =
        escovacaoDao.observarPeriodosDoDia(diaLocal()).map { nomes ->
            nomes.mapNotNull { nome -> Periodo.entries.firstOrNull { it.name == nome } }.toSet()
        }

    val medalhas: Flow<List<Medalha>> = combine(
        escovacaoDao.observarTotal(),
        escovacaoDao.observarDiasCompletos(),
        escovacaoDao.observarDias(),
        quizDao.observarPerfeitos()
    ) { total, diasCompletos, dias, quizPerfeitos ->
        CalculadoraMedalhas.calcular(
            totalEscovacoes = total,
            diasCompletos = diasCompletos,
            sequenciaAtual = CalculadoraMedalhas.sequenciaAtual(dias, diaLocal()),
            quizPerfeitos = quizPerfeitos
        )
    }

    suspend fun registrarEscovacao(periodo: Periodo = Periodo.agora()) {
        escovacaoDao.inserir(
            EscovacaoEntity(
                dia = diaLocal(),
                periodo = periodo.name,
                timestamp = System.currentTimeMillis()
            )
        )
    }

    suspend fun apagarHistorico() {
        escovacaoDao.limpar()
        quizDao.limpar()
    }
}
