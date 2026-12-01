package com.example.dentiaventura.data.repository

import com.example.dentiaventura.data.local.PerfilDataStore
import com.example.dentiaventura.domain.Perfil
import kotlinx.coroutines.flow.Flow

class PerfilRepository(private val dataStore: PerfilDataStore) {
    val perfil: Flow<Perfil> = dataStore.perfil

    suspend fun salvar(perfil: Perfil) = dataStore.salvar(perfil)
}
