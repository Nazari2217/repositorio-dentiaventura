package com.example.dentiaventura.ui.home

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.dentiaventura.domain.CalculadoraMedalhas
import com.example.dentiaventura.ui.components.BotaoGrande
import com.example.dentiaventura.ui.navigation.Rota

@Composable
fun HomeScreen(
    viewModel: HomeViewModel,
    onEscovar: () -> Unit,
    onAbrir: (Rota) -> Unit
) {
    val estado by viewModel.uiState.collectAsStateWithLifecycle()

    Column(
        Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(Modifier.height(16.dp))
        Text(
            "🦷 DentiAventura",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )
        Text("Sua aventura começa com um sorriso!", fontSize = 17.sp, textAlign = TextAlign.Center)
        Spacer(Modifier.height(20.dp))
        Text(estado.perfil.avatar, fontSize = 70.sp)
        Text("Olá, ${estado.perfil.nome}!", fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Text(
            "Hoje: ${estado.escovacoesHoje} de ${CalculadoraMedalhas.ESCOVACOES_POR_DIA} escovações",
            fontSize = 16.sp
        )
        Spacer(Modifier.height(20.dp))

        BotaoGrande("🪥 Escovar os dentes", onEscovar)
        BotaoGrande("📅 Minha rotina", { onAbrir(Rota.Rotina) })
        BotaoGrande("🏅 Minhas medalhas", { onAbrir(Rota.Medalhas) })
        BotaoGrande("❓ Quiz educativo", { onAbrir(Rota.Quiz) })
    }
}
