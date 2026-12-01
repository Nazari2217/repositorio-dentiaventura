package com.example.dentiaventura.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.dentiaventura.AppContainer
import com.example.dentiaventura.ui.escovacao.EscovacaoViewModel
import com.example.dentiaventura.ui.home.HomeViewModel
import com.example.dentiaventura.ui.medalhas.MedalhasViewModel
import com.example.dentiaventura.ui.perfil.PerfilViewModel
import com.example.dentiaventura.ui.quiz.QuizViewModel
import com.example.dentiaventura.ui.rotina.RotinaViewModel

class AppViewModelFactory(private val container: AppContainer) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T = when {
        modelClass.isAssignableFrom(HomeViewModel::class.java) ->
            HomeViewModel(container.perfilRepository, container.escovacaoRepository)
        modelClass.isAssignableFrom(EscovacaoViewModel::class.java) ->
            EscovacaoViewModel(container.escovacaoRepository)
        modelClass.isAssignableFrom(RotinaViewModel::class.java) ->
            RotinaViewModel(container.escovacaoRepository)
        modelClass.isAssignableFrom(MedalhasViewModel::class.java) ->
            MedalhasViewModel(container.escovacaoRepository)
        modelClass.isAssignableFrom(QuizViewModel::class.java) ->
            QuizViewModel(container.quizRepository)
        modelClass.isAssignableFrom(PerfilViewModel::class.java) ->
            PerfilViewModel(container.perfilRepository, container.escovacaoRepository)
        else -> throw IllegalArgumentException("ViewModel desconhecido: ${modelClass.name}")
    } as T
}
