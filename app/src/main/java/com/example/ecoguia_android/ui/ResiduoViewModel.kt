package com.example.ecoguia_android.ui

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ecoguia_android.data.Residuo
import com.example.ecoguia_android.data.RetrofitClient
import kotlinx.coroutines.launch

class ResiduoViewModel : ViewModel() {
    private val api = RetrofitClient.apiService

    private val _listaResiduos = MutableLiveData<List<Residuo>>()
    val listaResiduos: LiveData<List<Residuo>> = _listaResiduos

    private val _error = MutableLiveData<String>()
    val error: LiveData<String> = _error

    fun cargarResiduos() {
        viewModelScope.launch {
            try {
                Log.d("EcoGuiaDebug", "Iniciando petición a la API...")
                val lista = api.getResiduos()
                Log.d("EcoGuiaDebug", "Respuesta de la API: ${lista.size} elementos")
                _listaResiduos.postValue(lista)
            } catch (e: Exception) {
                Log.e("EcoGuiaError", "Error al cargar: ${e.message}", e)
                _error.postValue("Error: ${e.message}")
            }
        }
    }
}