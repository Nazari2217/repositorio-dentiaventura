package com.example.dentiaventura.ui.medalhas

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.dentiaventura.data.repository.EscovacaoRepository
import com.example.dentiaventura.domain.Medalha
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

data class MedalhasUiState(val medalhas: List<Medalha> = emptyList())

class MedalhasViewModel(repositorio: EscovacaoRepository) : ViewModel() {
    val uiState: StateFlow<MedalhasUiState> = repositorio.medalhas
        .map { MedalhasUiState(it) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), MedalhasUiState())
}
