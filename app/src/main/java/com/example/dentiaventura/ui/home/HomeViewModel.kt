package com.example.dentiaventura.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.dentiaventura.data.repository.EscovacaoRepository
import com.example.dentiaventura.data.repository.PerfilRepository
import com.example.dentiaventura.domain.Perfil
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn

data class HomeUiState(
    val perfil: Perfil = Perfil(),
    val escovacoesHoje: Int = 0
)

class HomeViewModel(
    perfilRepository: PerfilRepository,
    escovacaoRepository: EscovacaoRepository
) : ViewModel() {

    val uiState: StateFlow<HomeUiState> = combine(
        perfilRepository.perfil,
        escovacaoRepository.periodosDeHoje()
    ) { perfil, periodos ->
        HomeUiState(perfil = perfil, escovacoesHoje = periodos.size)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), HomeUiState())
}
