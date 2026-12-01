package com.example.dentiaventura.ui.escovacao

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.dentiaventura.data.repository.EscovacaoRepository
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class EscovacaoUiState(
    val tempoRestante: Int = DURACAO_SEGUNDOS,
    val pausado: Boolean = false,
    val concluida: Boolean = false
) {
    /** 0 = cima, 1 = baixo, 2 = mastigar, 3 = língua */
    val etapa: Int
        get() = when {
            tempoRestante > 90 -> 0
            tempoRestante > 60 -> 1
            tempoRestante > 30 -> 2
            else -> 3
        }

    val progresso: Float
        get() = 1f - tempoRestante / DURACAO_SEGUNDOS.toFloat()

    companion object {
        const val DURACAO_SEGUNDOS = 120
    }
}

class EscovacaoViewModel(
    private val repositorio: EscovacaoRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(EscovacaoUiState())
    val uiState: StateFlow<EscovacaoUiState> = _uiState.asStateFlow()

    private var cronometro: Job? = null

    init {
        iniciarCronometro()
    }

    fun alternarPausa() {
        if (_uiState.value.concluida) return
        if (_uiState.value.pausado) {
            _uiState.update { it.copy(pausado = false) }
            iniciarCronometro()
        } else {
            cronometro?.cancel()
            _uiState.update { it.copy(pausado = true) }
        }
    }

    private fun iniciarCronometro() {
        cronometro?.cancel()
        cronometro = viewModelScope.launch {
            while (_uiState.value.tempoRestante > 0) {
                delay(1_000)
                _uiState.update { it.copy(tempoRestante = it.tempoRestante - 1) }
            }
            repositorio.registrarEscovacao()
            _uiState.update { it.copy(concluida = true) }
        }
    }
}
