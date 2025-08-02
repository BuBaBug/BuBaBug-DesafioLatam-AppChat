package com.example.chatapp.domain.usecase

import com.example.chatapp.domain.model.Mensaje
import com.example.chatapp.domain.repository.ChatRepository
import javax.inject.Inject

class ConectarChatUseCase @Inject constructor(
    private val repo: ChatRepository
) {
    fun conectar(salaId: String, onMensaje: (Mensaje) -> Unit) {
        repo.conectar(salaId, onMensaje)
    }

}
