package com.example.dentiaventura.ui.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.dentiaventura.ui.AppViewModelFactory
import com.example.dentiaventura.ui.escovacao.EscovacaoScreen
import com.example.dentiaventura.ui.escovacao.EscovacaoViewModel
import com.example.dentiaventura.ui.home.HomeScreen
import com.example.dentiaventura.ui.home.HomeViewModel
import com.example.dentiaventura.ui.medalhas.MedalhasScreen
import com.example.dentiaventura.ui.medalhas.MedalhasViewModel
import com.example.dentiaventura.ui.perfil.PerfilScreen
import com.example.dentiaventura.ui.perfil.PerfilViewModel
import com.example.dentiaventura.ui.quiz.QuizScreen
import com.example.dentiaventura.ui.quiz.QuizViewModel
import com.example.dentiaventura.ui.rotina.RotinaScreen
import com.example.dentiaventura.ui.rotina.RotinaViewModel

@Composable
fun DentiAventuraApp(factory: AppViewModelFactory) {
    val navController = rememberNavController()
    val entradaAtual by navController.currentBackStackEntryAsState()
    val destino = entradaAtual?.destination
    val mostrarBarra = Rota.abas.any { aba -> destino?.hierarchy?.any { it.route == aba.rota } == true }

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        bottomBar = {
            if (mostrarBarra) {
                NavigationBar {
                    Rota.abas.forEach { aba ->
                        NavigationBarItem(
                            selected = destino?.hierarchy?.any { it.route == aba.rota } == true,
                            onClick = { navController.irParaAba(aba) },
                            icon = { aba.icone?.let { Icon(it, contentDescription = aba.rotulo) } },
                            label = { Text(aba.rotulo) }
                        )
                    }
                }
            }
        }
    ) { padding ->
        NavHost(
            navController = navController,
            startDestination = Rota.Inicio.rota,
            modifier = Modifier.padding(padding)
        ) {
            composable(Rota.Inicio.rota) {
                HomeScreen(
                    viewModel = viewModel<HomeViewModel>(factory = factory),
                    onEscovar = { navController.navigate(Rota.Escovacao.rota) },
                    onAbrir = { navController.irParaAba(it) }
                )
            }
            composable(Rota.Escovacao.rota) {
                EscovacaoScreen(
                    viewModel = viewModel<EscovacaoViewModel>(factory = factory),
                    onSair = { navController.popBackStack() }
                )
            }
            composable(Rota.Rotina.rota) {
                RotinaScreen(viewModel<RotinaViewModel>(factory = factory))
            }
            composable(Rota.Medalhas.rota) {
                MedalhasScreen(viewModel<MedalhasViewModel>(factory = factory))
            }
            composable(Rota.Quiz.rota) {
                QuizScreen(
                    viewModel = viewModel<QuizViewModel>(factory = factory),
                    onSair = { navController.irParaAba(Rota.Inicio) }
                )
            }
            composable(Rota.Perfil.rota) {
                PerfilScreen(viewModel<PerfilViewModel>(factory = factory))
            }
        }
    }
}

private fun NavHostController.irParaAba(aba: Rota) {
    navigate(aba.rota) {
        popUpTo(graph.findStartDestination().id) { saveState = true }
        launchSingleTop = true
        restoreState = true
    }
}
