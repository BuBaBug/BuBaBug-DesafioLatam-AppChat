package com.example.chatapp.data.repository

import com.example.chatapp.data.datasource.remote.SalaRemoteDataSource
import com.example.chatapp.domain.model.Sala
import com.example.chatapp.domain.repository.SalaRepository
import javax.inject.Inject

class SalaRepositoryImpl @Inject constructor(
    private val remote: SalaRemoteDataSource
) : SalaRepository {
    override suspend fun obtenerSalas(): List<Sala> {
        return remote.obtenerSalas()
    }
}
