package com.example.chatapp.data.datasource.remote

import com.example.chatapp.domain.model.Sala

interface SalaRemoteDataSource {
    suspend fun obtenerSalas(): List<Sala>
}
