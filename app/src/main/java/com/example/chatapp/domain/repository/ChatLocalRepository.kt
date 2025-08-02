package com.example.chatapp.domain.repository

import com.example.chatapp.domain.model.EstadoMensaje
import com.example.chatapp.domain.model.Mensaje

interface ChatLocalRepository {
    suspend fun obtenerMensajes(salaId: String): List<Mensaje>
    suspend fun guardarMensaje(mensaje: Mensaje, salaId: String)
    suspend fun actualizarEstado(timestamp: Long, estado: EstadoMensaje)
}

