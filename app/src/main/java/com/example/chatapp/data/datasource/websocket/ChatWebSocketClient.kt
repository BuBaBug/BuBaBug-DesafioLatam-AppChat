package com.example.chatapp.data.datasource.websocket

import com.google.gson.Gson
import com.example.chatapp.domain.model.Mensaje
import okhttp3.*
import okio.ByteString

class ChatWebSocketClient {

    private var webSocket: WebSocket? = null
    private val client = OkHttpClient()
    private val gson = Gson()

    fun conectar(salaId: String, onMensaje: (Mensaje) -> Unit) {
        val request = Request.Builder()
            .url("ws://10.0.2.2:3000/ws/$salaId") // Asegúrate de que el endpoint esté bien
            .build()

        webSocket = client.newWebSocket(request, object : WebSocketListener() {

            override fun onMessage(webSocket: WebSocket, text: String) {
                try {
                    val mensaje = gson.fromJson(text, Mensaje::class.java)
                    onMensaje(mensaje)
                } catch (e: Exception) {
                    e.printStackTrace()
                }
            }

            override fun onMessage(webSocket: WebSocket, bytes: ByteString) {
                onMessage(webSocket, bytes.utf8())
            }
        })
    }

    fun enviarMensaje(mensaje: Mensaje) {
        val mensajeJson = gson.toJson(mensaje)
        webSocket?.send(mensajeJson)
    }

    fun cerrar() {
        webSocket?.close(1000, null)
    }
}
