package com.example.dentiaventura.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [EscovacaoEntity::class, QuizResultadoEntity::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun escovacaoDao(): EscovacaoDao
    abstract fun quizDao(): QuizDao
}
