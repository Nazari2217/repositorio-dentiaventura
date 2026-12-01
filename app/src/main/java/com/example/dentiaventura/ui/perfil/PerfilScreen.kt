package com.example.dentiaventura.ui.perfil

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.dentiaventura.domain.Perfil
import com.example.dentiaventura.ui.components.DialogoConfirmacao
import com.example.dentiaventura.ui.components.TelaCarregando
import com.example.dentiaventura.ui.components.Titulo

@Composable
fun PerfilScreen(viewModel: PerfilViewModel) {
    val perfilSalvo by viewModel.perfil.collectAsStateWithLifecycle()
    val perfil = perfilSalvo
    if (perfil == null) {
        TelaCarregando("Carregando perfil…")
        return
    }
    FormularioPerfil(perfil, viewModel::salvar, viewModel::apagarHistorico)
}

@Composable
private fun FormularioPerfil(
    perfil: Perfil,
    onSalvar: (nome: String, avatar: String) -> Unit,
    onApagarHistorico: () -> Unit
) {
    // rememberSaveable: o que o jogador digitou sobrevive a rotação de tela.
    var nome by rememberSaveable(perfil.nome) { mutableStateOf(perfil.nome) }
    var avatar by rememberSaveable(perfil.avatar) { mutableStateOf(perfil.avatar) }
    var salvo by rememberSaveable { mutableStateOf(false) }
    var confirmarApagar by rememberSaveable { mutableStateOf(false) }

    val nomeInvalido = nome.isBlank()

    if (confirmarApagar) {
        DialogoConfirmacao(
            titulo = "Apagar histórico?",
            mensagem = "Todas as escovações e resultados do quiz serão apagados e as medalhas serão bloqueadas de novo. Não dá para desfazer.",
            textoConfirmar = "Apagar",
            onConfirmar = {
                onApagarHistorico()
                confirmarApagar = false
            },
            onCancelar = { confirmarApagar = false }
        )
    }

    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(20.dp)) {
        Spacer(Modifier.height(10.dp))
        Titulo("👤 Meu perfil")
        Spacer(Modifier.height(20.dp))

        OutlinedTextField(
            value = nome,
            onValueChange = {
                if (it.length <= Perfil.TAMANHO_MAX_NOME) {
                    nome = it
                    salvo = false
                }
            },
            label = { Text("Apelido") },
            isError = nomeInvalido,
            supportingText = { if (nomeInvalido) Text("Escolha um apelido") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(20.dp))
        Text("Escolha seu avatar", fontSize = 20.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(8.dp))

        Perfil.AVATARES.chunked(3).forEach { linha ->
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                linha.forEach { emoji ->
                    val escolhido = emoji == avatar
                    Text(
                        emoji,
                        fontSize = 45.sp,
                        modifier = Modifier
                            .padding(4.dp)
                            .clip(CircleShape)
                            .background(
                                if (escolhido) MaterialTheme.colorScheme.primary.copy(alpha = 0.25f)
                                else androidx.compose.ui.graphics.Color.Transparent
                            )
                            .clickable {
                                avatar = emoji
                                salvo = false
                            }
                            .padding(8.dp)
                    )
                }
            }
        }

        Spacer(Modifier.height(25.dp))

        Button(
            onClick = {
                onSalvar(nome, avatar)
                salvo = true
            },
            enabled = !nomeInvalido,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Salvar perfil")
        }
        if (salvo) Text("✅ Perfil salvo!", modifier = Modifier.padding(top = 8.dp))

        Spacer(Modifier.height(30.dp))
        OutlinedButton(onClick = { confirmarApagar = true }, modifier = Modifier.fillMaxWidth()) {
            Text("🗑 Apagar histórico")
        }
    }
}
