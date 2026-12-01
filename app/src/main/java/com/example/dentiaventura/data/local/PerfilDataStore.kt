package com.example.dentiaventura.data.local

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.dentiaventura.domain.Perfil
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.perfilDataStore by preferencesDataStore(name = "perfil")

/** Guarda apelido e avatar no DataStore (Preferences). */
class PerfilDataStore(private val context: Context) {

    val perfil: Flow<Perfil> = context.perfilDataStore.data.map { prefs ->
        Perfil(
            nome = prefs[NOME] ?: Perfil.NOME_PADRAO,
            avatar = prefs[AVATAR] ?: Perfil.AVATAR_PADRAO
        )
    }

    suspend fun salvar(perfil: Perfil) {
        context.perfilDataStore.edit {
            it[NOME] = perfil.nome
            it[AVATAR] = perfil.avatar
        }
    }

    private companion object {
        val NOME = stringPreferencesKey("nome")
        val AVATAR = stringPreferencesKey("avatar")
    }
}
