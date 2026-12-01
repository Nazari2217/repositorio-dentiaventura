package com.example.dentiaventura

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import java.util.*

data class Perfil(
    val nome: String,
    val avatar: String,
    val escovacoes: MutableMap<String, Boolean> = mutableMapOf()
)

data class Pergunta(
    val pergunta: String,
    val alternativas: List<String>,
    val respostaCorreta: Int,
    val explicacao: String
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { DentiAventuraApp() }
    }
}

@Composable
fun DentiAventuraApp() {
    var tela by remember { mutableStateOf("inicio") }
    var perfilAtual by remember { mutableStateOf(Perfil("Aventureiro", "🦷")) }

    MaterialTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = Color(0xFFEAF9FF)
        ) {
            when (tela) {
                "inicio" -> TelaInicial(
                    perfilAtual,
                    { tela = "escovacao" },
                    { tela = "rotina" },
                    { tela = "medalhas" },
                    { tela = "quiz" },
                    { tela = "perfil" }
                )
                "escovacao" -> TelaEscovacao(
                    { tela = "inicio" },
                    {
                        registrarEscovacao(perfilAtual)
                        tela = "inicio"
                    }
                )
                "rotina" -> TelaRotina(perfilAtual) { tela = "inicio" }
                "medalhas" -> TelaMedalhas(perfilAtual) { tela = "inicio" }
                "quiz" -> TelaQuiz { tela = "inicio" }
                "perfil" -> TelaPerfil(
                    perfilAtual,
                    {
                        perfilAtual = it
                        tela = "inicio"
                    },
                    { tela = "inicio" }
                )
            }
        }
    }
}

@Composable
fun TelaInicial(
    perfil: Perfil,
    onEscovar: () -> Unit,
    onRotina: () -> Unit,
    onMedalhas: () -> Unit,
    onQuiz: () -> Unit,
    onPerfil: () -> Unit
) {
    Column(
        Modifier.fillMaxSize().padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(Modifier.height(25.dp))
        Text("🦷 DentiAventura", 32.sp, FontWeight.Bold, Color(0xFF087EA4))
        Text("Sua aventura começa com um sorriso!", fontSize = 17.sp, textAlign = TextAlign.Center)
        Spacer(Modifier.height(20.dp))
        Text(perfil.avatar, fontSize = 70.sp)
        Text("Olá, ${perfil.nome}!", fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(20.dp))

        BotaoGrande("🪥 Escovar os dentes", onEscovar)
        BotaoGrande("📅 Minha rotina", onRotina)
        BotaoGrande("🏅 Minhas medalhas", onMedalhas)
        BotaoGrande("❓ Quiz educativo", onQuiz)

        OutlinedButton(onClick = onPerfil, Modifier.fillMaxWidth()) {
            Text("👤 Meu perfil")
        }
    }
}

@Composable
fun BotaoGrande(texto: String, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp).height(60.dp),
        shape = RoundedCornerShape(18.dp)
    ) {
        Text(texto, fontSize = 18.sp, fontWeight = FontWeight.Bold)
    }
}

@Composable
fun TelaEscovacao(onVoltar: () -> Unit, onConcluido: () -> Unit) {
    var tempo by remember { mutableIntStateOf(120) }
    var pausado by remember { mutableStateOf(false) }
    var executando by remember { mutableStateOf(true) }

    val etapas = listOf(
        "🦷 Escove os dentes de cima",
        "🦷 Escove os dentes de baixo",
        "😁 Escove onde você mastiga",
        "👅 Escove a língua com carinho"
    )

    val etapa = when {
        tempo > 90 -> 0
        tempo > 60 -> 1
        tempo > 30 -> 2
        else -> 3
    }

    LaunchedEffect(executando, pausado) {
        if (executando && !pausado) {
            while (tempo > 0 && executando && !pausado) {
                delay(1000)
                if (tempo > 0) tempo--
            }
            if (tempo == 0) {
                executando = false
                onConcluido()
            }
        }
    }

    Column(
        Modifier.fillMaxSize().padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        TextButton(onClick = onVoltar) { Text("← Voltar") }
        Spacer(Modifier.height(15.dp))
        Text("Hora de escovar!", fontSize = 30.sp, fontWeight = FontWeight.Bold)
        Text(formatarTempo(tempo), fontSize = 65.sp, fontWeight = FontWeight.Bold, color = Color(0xFF087EA4))
        Text(etapas[etapa], fontSize = 23.sp, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)
        Spacer(Modifier.height(25.dp))

        LinearProgressIndicator(
            progress = { 1f - tempo / 120f },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(25.dp))

        Button(
            onClick = { pausado = !pausado },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(if (pausado) "▶ Continuar" else "⏸ Pausar")
        }

        OutlinedButton(
            onClick = {
                executando = false
                onVoltar()
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Encerrar")
        }
    }
}

@Composable
fun TelaRotina(perfil: Perfil, onVoltar: () -> Unit) {
    val periodos = listOf("Manhã" to "manha", "Tarde" to "tarde", "Noite" to "noite")

    Column(Modifier.fillMaxSize().padding(20.dp)) {
        TextButton(onClick = onVoltar) { Text("← Voltar") }
        Text("📅 Minha rotina", fontSize = 30.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(15.dp))

        periodos.forEach { (nome, chave) ->
            val concluido = perfil.escovacoes[chave] == true

            Card(
                Modifier.fillMaxWidth().padding(vertical = 7.dp),
                shape = RoundedCornerShape(18.dp)
            ) {
                Row(
                    Modifier.padding(20.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(if (concluido) "✅" else "⭕", fontSize = 35.sp)
                    Spacer(Modifier.width(15.dp))
                    Column {
                        Text(nome, fontSize = 22.sp, fontWeight = FontWeight.Bold)
                        Text(if (concluido) "Escovação concluída!" else "Ainda não escovado")
                    }
                }
            }
        }
    }
}

@Composable
fun TelaMedalhas(perfil: Perfil, onVoltar: () -> Unit) {
    val total = perfil.escovacoes.values.count { it }

    Column(Modifier.fillMaxSize().padding(20.dp)) {
        TextButton(onClick = onVoltar) { Text("← Voltar") }
        Text("🏅 Minhas medalhas", fontSize = 30.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(20.dp))

        Medalha("🥇", "Primeira escovação", total >= 1)
        Medalha("🌟", "Dia completo", total >= 3)
        Medalha("🔥", "Grande sequência", false)
    }
}

@Composable
fun Medalha(emoji: String, titulo: String, desbloqueada: Boolean) {
    Card(
        Modifier.fillMaxWidth().padding(vertical = 7.dp),
        shape = RoundedCornerShape(16.dp)
    ) {
        Row(Modifier.padding(20.dp), verticalAlignment = Alignment.CenterVertically) {
            Text(if (desbloqueada) emoji else "🔒", fontSize = 45.sp)
            Spacer(Modifier.width(20.dp))
            Text(titulo, fontSize = 20.sp, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
fun TelaQuiz(onVoltar: () -> Unit) {
    val perguntas = remember {
        listOf(
            Pergunta(
                "Qual destes lanches é melhor para os seus dentes?",
                listOf("🍎 Maçã", "🍬 Bala mole", "🥤 Refrigerante"),
                0,
                "Frutas são uma opção mais saudável para os dentes."
            ),
            Pergunta(
                "Quando devemos escovar os dentes?",
                listOf("Só quando doer", "Depois de comer e antes de dormir", "Uma vez por semana"),
                1,
                "Escovar todos os dias ajuda a remover restos de comida e proteger os dentes."
            ),
            Pergunta(
                "O que usamos para limpar os dentes?",
                listOf("Escova e pasta de dentes", "Apenas água", "Uma toalha"),
                0,
                "A escova e a pasta ajudam na higiene dos dentes."
            ),
            Pergunta(
                "Quanto tempo dura a escovação guiada?",
                listOf("30 segundos", "1 minuto", "2 minutos"),
                2,
                "A escovação guiada do DentiAventura dura 2 minutos."
            ),
            Pergunta(
                "Também devemos limpar a língua?",
                listOf("Sim", "Não", "Somente uma vez por mês"),
                0,
                "A língua também faz parte da higiene da boca."
            )
        )
    }

    var atual by remember { mutableIntStateOf(0) }
    var acertos by remember { mutableIntStateOf(0) }
    var respondido by remember { mutableStateOf(false) }
    var finalizado by remember { mutableStateOf(false) }

    if (finalizado) {
        ResultadoQuiz(acertos, onVoltar)
        return
    }

    val p = perguntas[atual]

    Column(Modifier.fillMaxSize().padding(20.dp)) {
        TextButton(onClick = onVoltar) { Text("← Sair do quiz") }
        Text("❓ Quiz educativo", fontSize = 30.sp, fontWeight = FontWeight.Bold)
        Text("Pergunta ${atual + 1} de 5", fontSize = 18.sp)
        Spacer(Modifier.height(20.dp))
        Text(p.pergunta, fontSize = 23.sp, fontWeight = FontWeight.Bold)

        Spacer(Modifier.height(20.dp))

        p.alternativas.forEachIndexed { index, alternativa ->
            Button(
                onClick = {
                    if (!respondido) {
                        if (index == p.respostaCorreta) acertos++
                        respondido = true
                    }
                },
                modifier = Modifier.fillMaxWidth().padding(vertical = 5.dp),
                enabled = !respondido
            ) {
                Text(alternativa, fontSize = 18.sp)
            }
        }

        if (respondido) {
            Spacer(Modifier.height(15.dp))
            Text(
                if (atual == p.respostaCorreta) "🎉 Muito bem!" else "💡 Vamos aprender juntos!",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
            Text(p.explicacao)

            Spacer(Modifier.height(15.dp))

            Button(
                onClick = {
                    if (atual < perguntas.lastIndex) {
                        atual++
                        respondido = false
                    } else {
                        finalizado = true
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(if (atual < perguntas.lastIndex) "Próxima" else "Ver resultado")
            }
        }
    }
}

@Composable
fun ResultadoQuiz(acertos: Int, onVoltar: () -> Unit) {
    Column(
        Modifier.fillMaxSize().padding(25.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("🎉 Quiz terminado!", fontSize = 32.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(20.dp))
        Text("$acertos / 5", fontSize = 60.sp, fontWeight = FontWeight.Bold)

        if (acertos == 5) {
            Text("🏅 Você ganhou uma medalha!", fontSize = 20.sp, fontWeight = FontWeight.Bold)
        }

        Spacer(Modifier.height(30.dp))
        Button(onClick = onVoltar, Modifier.fillMaxWidth()) {
            Text("Voltar para o início")
        }
    }
}

@Composable
fun TelaPerfil(
    perfil: Perfil,
    onSalvar: (Perfil) -> Unit,
    onVoltar: () -> Unit
) {
    var nome by remember { mutableStateOf(perfil.nome) }
    var avatar by remember { mutableStateOf(perfil.avatar) }

    val avatares = listOf("🦷", "🐰", "🦁", "🐼", "🐸", "🐯")

    Column(Modifier.fillMaxSize().padding(20.dp)) {
        TextButton(onClick = onVoltar) { Text("← Voltar") }
        Text("👤 Meu perfil", fontSize = 30.sp, fontWeight = FontWeight.Bold)

        Spacer(Modifier.height(20.dp))

        OutlinedTextField(
            value = nome,
            onValueChange = { if (it.length <= 20) nome = it },
            label = { Text("Apelido") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(20.dp))
        Text("Escolha seu avatar", fontSize = 20.sp, fontWeight = FontWeight.Bold)

        avatares.chunked(3).forEach { linha ->
            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                linha.forEach {
                    Text(
                        it,
                        fontSize = 45.sp,
                        modifier = Modifier.clickable { avatar = it }
                    )
                }
            }
        }

        Spacer(Modifier.height(25.dp))

        Button(
            onClick = {
                if (nome.isNotBlank()) {
                    onSalvar(perfil.copy(nome = nome, avatar = avatar))
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Salvar perfil")
        }
    }
}

fun formatarTempo(segundos: Int): String {
    val minutos = segundos / 60
    val segundosRestantes = segundos % 60
    return String.format(Locale.getDefault(), "%02d:%02d", minutos, segundosRestantes)
}

fun registrarEscovacao(perfil: Perfil) {
    val hora = Calendar.getInstance().get(Calendar.HOUR_OF_DAY)
    val periodo = when (hora) {
        in 0..11 -> "manha"
        in 12..17 -> "tarde"
        else -> "noite"
    }
    perfil.escovacoes[periodo] = true
}
