package com.example.dentiaventura.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface EscovacaoDao {
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun inserir(escovacao: EscovacaoEntity)

    @Query("SELECT periodo FROM escovacoes WHERE dia = :dia")
    fun observarPeriodosDoDia(dia: Long): Flow<List<String>>

    @Query("SELECT COUNT(*) FROM escovacoes")
    fun observarTotal(): Flow<Int>

    @Query("SELECT DISTINCT dia FROM escovacoes ORDER BY dia DESC")
    fun observarDias(): Flow<List<Long>>

    @Query("SELECT COUNT(*) FROM (SELECT dia FROM escovacoes GROUP BY dia HAVING COUNT(*) >= 3)")
    fun observarDiasCompletos(): Flow<Int>

    @Query("DELETE FROM escovacoes")
    suspend fun limpar()
}

@Dao
interface QuizDao {
    @Insert
    suspend fun inserir(resultado: QuizResultadoEntity)

    @Query("SELECT COUNT(*) FROM quiz_resultados WHERE total > 0 AND acertos = total")
    fun observarPerfeitos(): Flow<Int>

    @Query("DELETE FROM quiz_resultados")
    suspend fun limpar()
}
