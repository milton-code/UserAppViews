package com.example.userappviews.ui.homeScreen

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.userappviews.data.model.User
import com.example.userappviews.data.repository.UserRepository
import kotlinx.coroutines.launch

class HomeScreenViewModel(private val userRepository: UserRepository) : ViewModel() {

    // 1. El MutableLiveData es privado (solo el ViewModel escribe aquí)
    private val _users = MutableLiveData<List<User>>()

    // 2. El LiveData público (el Fragment solo lee de aquí)
    val users: LiveData<List<User>> get() = _users

    // 3. Un estado para manejar el progreso (opcional pero recomendado)
    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> get() = _isLoading

    fun fetchUsers() {
        _isLoading.value = true // Empezamos a cargar

        // 4. Lanzamos la corrutina en el contexto del ViewModel
        viewModelScope.launch {
            try {
                // Llamamos al repositorio para obtener los datos
                val userList = userRepository.getRandomUsers(10)
                _users.postValue(userList)
            } catch (e: Exception) {
                // Aquí manejarías el error (puedes crear otro LiveData para errores)
                Log.e("HomeScreenViewModel", "Error al cargar usuarios", e)
            } finally {
                _isLoading.postValue(false) // Terminamos de cargar
            }
        }
    }
}