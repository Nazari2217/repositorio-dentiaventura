package com.example.dentiaventura

import android.app.Application
import android.content.Context
import androidx.room.Room
import com.example.dentiaventura.data.local.AppDatabase
import com.example.dentiaventura.data.local.PerfilDataStore
import com.example.dentiaventura.data.remote.QuizApi
import com.example.dentiaventura.data.repository.EscovacaoRepository
import com.example.dentiaventura.data.repository.PerfilRepository
import com.example.dentiaventura.data.repository.QuizRepository
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class DentiAventuraApplication : Application() {
    val container: AppContainer by lazy { AppContainer(this) }
}

/** Injeção de dependência manual: cria banco, DataStore, API e repositórios uma única vez. */
class AppContainer(context: Context) {

    private val database = Room.databaseBuilder(
        context.applicationContext,
        AppDatabase::class.java,
        "dentiaventura.db"
    ).build()

    private val quizApi: QuizApi = Retrofit.Builder()
        .baseUrl(BuildConfig.API_BASE_URL)
        .addConverterFactory(GsonConverterFactory.create())
        .build()
        .create(QuizApi::class.java)

    val perfilRepository = PerfilRepository(PerfilDataStore(context.applicationContext))
    val escovacaoRepository = EscovacaoRepository(database.escovacaoDao(), database.quizDao())
    val quizRepository = QuizRepository(quizApi, database.quizDao())
}
