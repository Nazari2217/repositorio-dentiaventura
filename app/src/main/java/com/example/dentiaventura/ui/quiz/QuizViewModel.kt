package com.example.dentiaventura.ui.quiz

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.dentiaventura.data.repository.QuizRepository
import com.example.dentiaventura.domain.Pergunta
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed interface QuizUiState {
    data object Carregando : QuizUiState

    data class Erro(val mensagem: String) : QuizUiState

    data class Perguntando(
        val perguntas: List<Pergunta>,
        val indice: Int = 0,
        /** Alternativa escolhida na pergunta atual (null = ainda não respondeu). */
        val selecionada: Int? = null,
        val acertos: Int = 0,
        val offline: Boolean = false
    ) : QuizUiState {
        val pergunta: Pergunta get() = perguntas[indice]
        val respondida: Boolean get() = selecionada != null
        val acertou: Boolean get() = selecionada == pergunta.respostaCorreta
        val ultima: Boolean get() = indice == perguntas.lastIndex
    }

    data class Finalizado(val acertos: Int, val total: Int) : QuizUiState
}

class QuizViewModel(private val repositorio: QuizRepository) : ViewModel() {

    private val _uiState = MutableStateFlow<QuizUiState>(QuizUiState.Carregando)
    val uiState: StateFlow<QuizUiState> = _uiState.asStateFlow()

    init {
        carregar()
    }

    fun carregar() {
        _uiState.value = QuizUiState.Carregando
        viewModelScope.launch {
            _uiState.value = try {
                QuizUiState.Perguntando(repositorio.buscarPerguntas())
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                QuizUiState.Erro("Não consegui buscar as perguntas. Verifique sua internet e tente de novo.")
            }
        }
    }

    fun jogarOffline() {
        _uiState.value = QuizUiState.Perguntando(repositorio.perguntasOffline(), offline = true)
    }

    fun responder(indice: Int) {
        val atual = _uiState.value as? QuizUiState.Perguntando ?: return
        if (atual.respondida) return
        val acertou = indice == atual.pergunta.respostaCorreta
        _uiState.value = atual.copy(
            selecionada = indice,
            acertos = atual.acertos + if (acertou) 1 else 0
        )
    }

    fun proxima() {
        val atual = _uiState.value as? QuizUiState.Perguntando ?: return
        if (!atual.respondida) return
        if (!atual.ultima) {
            _uiState.value = atual.copy(indice = atual.indice + 1, selecionada = null)
        } else {
            val total = atual.perguntas.size
            _uiState.value = QuizUiState.Finalizado(atual.acertos, total)
            viewModelScope.launch { repositorio.salvarResultado(atual.acertos, total) }
        }
    }

    /** Volta para a primeira pergunta, reaproveitando as perguntas já carregadas. */
    fun reiniciar() {
        val atual = _uiState.value as? QuizUiState.Perguntando ?: return
        _uiState.value = QuizUiState.Perguntando(atual.perguntas, offline = atual.offline)
    }
}
