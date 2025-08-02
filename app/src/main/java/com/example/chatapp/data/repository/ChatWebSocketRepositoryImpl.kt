package com.example.chatapp.data.repository

import com.example.chatapp.data.datasource.websocket.ChatWebSocketClient
import com.example.chatapp.domain.model.Mensaje
import com.example.chatapp.domain.repository.ChatRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow
import javax.inject.Inject

class ChatWebSocketRepositoryImpl @Inject constructor(
    private val client: ChatWebSocketClient
) : ChatRepository {

    private val sharedFlow = MutableSharedFlow<Mensaje>()

    override fun conectar(salaId: String, onMensaje: (Mensaje) -> Unit) {
        client.conectar(salaId) { mensaje ->
            onMensaje(mensaje)
            sharedFlow.tryEmit(mensaje)
        }
    }


    override fun recibirMensajes(): Flow<Mensaje> = sharedFlow

    override fun enviarMensaje(mensaje: Mensaje) {
        client.enviarMensaje(mensaje)
    }

    override fun cerrarConexion() {
        client.cerrar()
    }
}
