package com.example.dentiaventura.ui.escovacao

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.dentiaventura.ui.components.DialogoConfirmacao
import com.example.dentiaventura.ui.components.Titulo
import com.example.dentiaventura.util.formatarTempo

private val ETAPAS = listOf(
    "🦷 Escove os dentes de cima",
    "🦷 Escove os dentes de baixo",
    "😁 Escove onde você mastiga",
    "👅 Escove a língua com carinho"
)

@Composable
fun EscovacaoScreen(
    viewModel: EscovacaoViewModel,
    onSair: () -> Unit
) {
    val estado by viewModel.uiState.collectAsStateWithLifecycle()
    var confirmarSaida by rememberSaveable { mutableStateOf(false) }

    // Ação crítica: o botão "voltar" do sistema também pede confirmação.
    BackHandler { confirmarSaida = true }

    LaunchedEffect(estado.concluida) {
        if (estado.concluida) onSair()
    }

    if (confirmarSaida) {
        DialogoConfirmacao(
            titulo = "Encerrar escovação?",
            mensagem = "Se você sair agora, esta escovação não será registrada.",
            textoConfirmar = "Encerrar",
            textoCancelar = "Continuar escovando",
            onConfirmar = {
                confirmarSaida = false
                onSair()
            },
            onCancelar = { confirmarSaida = false }
        )
    }

    Column(
        Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(Modifier.height(15.dp))
        Titulo("Hora de escovar!")
        Text(
            formatarTempo(estado.tempoRestante),
            fontSize = 65.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )
        Text(ETAPAS[estado.etapa], fontSize = 23.sp, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)
        Spacer(Modifier.height(25.dp))

        LinearProgressIndicator(progress = { estado.progresso }, modifier = Modifier.fillMaxWidth())

        Spacer(Modifier.height(25.dp))

        Button(onClick = viewModel::alternarPausa, modifier = Modifier.fillMaxWidth()) {
            Text(if (estado.pausado) "▶ Continuar" else "⏸ Pausar")
        }
        OutlinedButton(onClick = { confirmarSaida = true }, modifier = Modifier.fillMaxWidth()) {
            Text("Encerrar")
        }
    }
}
