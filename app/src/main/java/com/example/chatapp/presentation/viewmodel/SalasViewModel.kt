package com.example.chatapp.presentation.viewmodel

import androidx.lifecycle.*
import com.example.chatapp.domain.model.Sala
import com.example.chatapp.domain.usecase.ObtenerSalasUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SalasViewModel @Inject constructor(
    private val obtenerSalasUseCase: ObtenerSalasUseCase
) : ViewModel() {

    private val _salas = MutableLiveData<List<Sala>>()
    val salas: LiveData<List<Sala>> = _salas

    init {
        cargarSalas()
    }

    private fun cargarSalas() {
        viewModelScope.launch {
            _salas.value = obtenerSalasUseCase()
        }
    }
}
