package com.example.chatapp.presentation.viewmodel

import androidx.lifecycle.*
import com.example.chatapp.domain.usecase.ConectarChatUseCase
import com.example.chatapp.domain.usecase.EnviarMensajeUseCase
import com.example.chatapp.domain.repository.ChatLocalRepository
import com.example.chatapp.domain.model.Mensaje
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ChatViewModel @Inject constructor(
    private val conectar: ConectarChatUseCase,
    private val enviar: EnviarMensajeUseCase,
    private val chatLocal: ChatLocalRepository
) : ViewModel() {

    private val _mensajes = MutableLiveData<MutableList<String>>(mutableListOf())
    val mensajes: LiveData<MutableList<String>> = _mensajes

    fun conectarWebSocket(salaId: String) {
        viewModelScope.launch {
            cargarMensajesLocalmente(salaId)

            conectar.conectar(salaId) { nuevoMensaje: Mensaje ->
                viewModelScope.launch {
                    // Mostrar mensaje en UI
                    _mensajes.value?.add("${nuevoMensaje.remitente}: ${nuevoMensaje.contenido}")
                    _mensajes.postValue(_mensajes.value)

                    // Guardar en local
                    chatLocal.guardarMensaje(nuevoMensaje, salaId)
                }
            }

        }
    }

    fun enviarMensaje(texto: String) {
        val mensaje = Mensaje(
            contenido = texto,
            remitente = "yo",
            timestamp = System.currentTimeMillis()
        )
        enviar.enviar(mensaje)

        _mensajes.value?.add("Yo: ${mensaje.contenido}")
        _mensajes.postValue(_mensajes.value)
    }


    private suspend fun cargarMensajesLocalmente(salaId: String) {
        try {
            val mensajes = chatLocal.obtenerMensajes(salaId)
            _mensajes.postValue(mensajes.map {
                "${it.remitente}: ${it.contenido} (${it.estado.name.lowercase()})"
            }.toMutableList())
        } catch (e: Exception) {
            _mensajes.postValue(mutableListOf())
        }
    }
}