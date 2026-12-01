package com.example.dentiaventura.ui.perfil

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.dentiaventura.data.repository.EscovacaoRepository
import com.example.dentiaventura.data.repository.PerfilRepository
import com.example.dentiaventura.domain.Perfil
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class PerfilViewModel(
    private val perfilRepository: PerfilRepository,
    private val escovacaoRepository: EscovacaoRepository
) : ViewModel() {

    /** null enquanto o DataStore ainda está carregando. */
    val perfil: StateFlow<Perfil?> = perfilRepository.perfil
        .map<Perfil, Perfil?> { it }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), null)

    fun salvar(nome: String, avatar: String) {
        val nomeLimpo = nome.trim()
        if (nomeLimpo.isEmpty()) return
        viewModelScope.launch {
            perfilRepository.salvar(Perfil(nome = nomeLimpo.take(Perfil.TAMANHO_MAX_NOME), avatar = avatar))
        }
    }

    fun apagarHistorico() {
        viewModelScope.launch { escovacaoRepository.apagarHistorico() }
    }
}
