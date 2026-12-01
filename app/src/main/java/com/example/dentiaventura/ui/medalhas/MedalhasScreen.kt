package com.example.dentiaventura.ui.medalhas

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.dentiaventura.domain.Medalha
import com.example.dentiaventura.ui.components.Titulo

@Composable
fun MedalhasScreen(viewModel: MedalhasViewModel) {
    val estado by viewModel.uiState.collectAsStateWithLifecycle()

    LazyColumn(Modifier.fillMaxSize().padding(horizontal = 20.dp)) {
        item {
            Spacer(Modifier.height(20.dp))
            Titulo("🏅 Minhas medalhas")
            Spacer(Modifier.height(20.dp))
        }
        items(estado.medalhas) { CartaoMedalha(it) }
    }
}

@Composable
private fun CartaoMedalha(medalha: Medalha) {
    Card(Modifier.fillMaxWidth().padding(vertical = 7.dp), shape = RoundedCornerShape(16.dp)) {
        Row(Modifier.padding(20.dp), verticalAlignment = Alignment.CenterVertically) {
            Text(if (medalha.desbloqueada) medalha.emoji else "🔒", fontSize = 45.sp)
            Spacer(Modifier.width(20.dp))
            Column {
                Text(medalha.titulo, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                Text(medalha.descricao, fontSize = 14.sp)
            }
        }
    }
}
