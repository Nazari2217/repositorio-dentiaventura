package com.example.dentiaventura.ui.rotina

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.dentiaventura.data.repository.EscovacaoRepository
import com.example.dentiaventura.domain.Periodo
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

data class RotinaUiState(val concluidos: Set<Periodo> = emptySet())

class RotinaViewModel(repositorio: EscovacaoRepository) : ViewModel() {
    val uiState: StateFlow<RotinaUiState> = repositorio.periodosDeHoje()
        .map { RotinaUiState(it) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), RotinaUiState())
}
