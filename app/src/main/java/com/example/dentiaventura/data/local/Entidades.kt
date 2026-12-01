package com.example.dentiaventura.data.local

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

/** Uma escovação concluída. Só existe uma por período em cada dia. */
@Entity(
    tableName = "escovacoes",
    indices = [Index(value = ["dia", "periodo"], unique = true)]
)
data class EscovacaoEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val dia: Long,
    val periodo: String,
    val timestamp: Long
)

@Entity(tableName = "quiz_resultados")
data class QuizResultadoEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val acertos: Int,
    val total: Int,
    val timestamp: Long
)
