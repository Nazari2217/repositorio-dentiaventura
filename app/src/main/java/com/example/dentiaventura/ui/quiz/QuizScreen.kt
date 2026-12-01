package com.example.dentiaventura.ui.quiz

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.dentiaventura.ui.components.DialogoConfirmacao
import com.example.dentiaventura.ui.components.TelaCarregando
import com.example.dentiaventura.ui.components.Titulo
import com.example.dentiaventura.ui.theme.VerdeAcerto
import com.example.dentiaventura.ui.theme.VermelhoErro

@Composable
fun QuizScreen(viewModel: QuizViewModel, onSair: () -> Unit) {
    val estado by viewModel.uiState.collectAsStateWithLifecycle()

    when (val e = estado) {
        QuizUiState.Carregando -> TelaCarregando("Buscando perguntas…")
        is QuizUiState.Erro -> ErroQuiz(e.mensagem, viewModel::carregar, viewModel::jogarOffline)
        is QuizUiState.Perguntando -> TelaPergunta(
            estado = e,
            onResponder = viewModel::responder,
            onProxima = viewModel::proxima,
            onSair = {
                viewModel.reiniciar()
                onSair()
            }
        )
        is QuizUiState.Finalizado -> ResultadoQuiz(e, viewModel::carregar)
    }
}

@Composable
private fun ErroQuiz(mensagem: String, onTentarDeNovo: () -> Unit, onOffline: () -> Unit) {
    Column(
        Modifier.fillMaxSize().padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("😕", fontSize = 60.sp)
        Text(mensagem, fontSize = 18.sp, textAlign = TextAlign.Center, modifier = Modifier.padding(vertical = 16.dp))
        Button(onClick = onTentarDeNovo, modifier = Modifier.fillMaxWidth()) { Text("Tentar de novo") }
        OutlinedButton(onClick = onOffline, modifier = Modifier.fillMaxWidth()) { Text("Jogar offline") }
    }
}

@Composable
private fun TelaPergunta(
    estado: QuizUiState.Perguntando,
    onResponder: (Int) -> Unit,
    onProxima: () -> Unit,
    onSair: () -> Unit
) {
    var confirmarSaida by rememberSaveable { mutableStateOf(false) }
    val pergunta = estado.pergunta

    BackHandler { confirmarSaida = true }

    if (confirmarSaida) {
        DialogoConfirmacao(
            titulo = "Sair do quiz?",
            mensagem = "Seu progresso nesta rodada será perdido.",
            textoConfirmar = "Sair",
            textoCancelar = "Continuar",
            onConfirmar = {
                confirmarSaida = false
                onSair()
            },
            onCancelar = { confirmarSaida = false }
        )
    }

    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(20.dp)) {
        TextButton(onClick = { confirmarSaida = true }) { Text("← Sair do quiz") }
        Titulo("❓ Quiz educativo")
        Text(
            "Pergunta ${estado.indice + 1} de ${estado.perguntas.size}" +
                if (estado.offline) " (offline)" else "",
            fontSize = 18.sp
        )
        Spacer(Modifier.height(20.dp))
        Text(pergunta.pergunta, fontSize = 23.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(20.dp))

        pergunta.alternativas.forEachIndexed { indice, alternativa ->
            // Depois de responder: a certa fica verde e a escolhida errada fica vermelha.
            val cor = when {
                !estado.respondida -> null
                indice == pergunta.respostaCorreta -> VerdeAcerto
                indice == estado.selecionada -> VermelhoErro
                else -> null
            }
            Button(
                onClick = { onResponder(indice) },
                modifier = Modifier.fillMaxWidth().padding(vertical = 5.dp),
                colors = if (cor != null) {
                    ButtonDefaults.buttonColors(containerColor = cor, contentColor = Color.White)
                } else {
                    ButtonDefaults.buttonColors()
                }
            ) {
                Text(alternativa, fontSize = 18.sp)
            }
        }

        if (estado.respondida) {
            Spacer(Modifier.height(15.dp))
            Text(
                if (estado.acertou) "🎉 Muito bem!" else "💡 Vamos aprender juntos!",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
            Text(pergunta.explicacao)
            Spacer(Modifier.height(15.dp))
            Button(onClick = onProxima, modifier = Modifier.fillMaxWidth()) {
                Text(if (estado.ultima) "Ver resultado" else "Próxima")
            }
        }
    }
}

@Composable
private fun ResultadoQuiz(estado: QuizUiState.Finalizado, onJogarDeNovo: () -> Unit) {
    Column(
        Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(25.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Titulo("🎉 Quiz terminado!")
        Spacer(Modifier.height(20.dp))
        Text("${estado.acertos} / ${estado.total}", fontSize = 60.sp, fontWeight = FontWeight.Bold)
        if (estado.acertos == estado.total) {
            Text("🏅 Você ganhou uma medalha!", fontSize = 20.sp, fontWeight = FontWeight.Bold)
        }
        Spacer(Modifier.height(30.dp))
        Button(onClick = onJogarDeNovo, modifier = Modifier.fillMaxWidth()) { Text("Jogar de novo") }
    }
}
