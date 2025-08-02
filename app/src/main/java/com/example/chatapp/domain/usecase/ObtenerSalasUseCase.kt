package com.example.chatapp.domain.usecase

import com.example.chatapp.domain.model.Sala
import com.example.chatapp.domain.repository.SalaRepository
import javax.inject.Inject

class ObtenerSalasUseCase @Inject constructor(
    private val repository: SalaRepository
) {
    suspend operator fun invoke(): List<Sala> = repository.obtenerSalas()
}
