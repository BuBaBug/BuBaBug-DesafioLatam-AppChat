package com.example.chatapp.domain.repository

import com.example.chatapp.domain.model.Mensaje
import kotlinx.coroutines.flow.Flow

interface ChatRepository {
    fun conectar(salaId: String, onMensaje: (Mensaje) -> Unit)
    fun recibirMensajes(): Flow<Mensaje>
    fun enviarMensaje(mensaje: Mensaje)
    fun cerrarConexion()
}

