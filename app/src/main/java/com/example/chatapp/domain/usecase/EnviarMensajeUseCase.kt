package com.example.chatapp.domain.usecase

import com.example.chatapp.domain.model.Mensaje
import com.example.chatapp.domain.repository.ChatRepository
import javax.inject.Inject

class EnviarMensajeUseCase @Inject constructor(
    private val repo: ChatRepository
) {
    fun enviar(mensaje: Mensaje) = repo.enviarMensaje(mensaje)
}
