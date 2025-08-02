package com.example.chatapp.domain.repository

import com.example.chatapp.domain.model.Sala

interface SalaRepository {
    suspend fun obtenerSalas(): List<Sala>
}
