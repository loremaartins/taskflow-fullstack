package com.loreemartins.taskflow.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.loreemartins.taskflow.network.*
import kotlinx.coroutines.launch

class TaskViewModel : ViewModel() {
    var token by mutableStateOf<String?>(null)
    var tasks by mutableStateOf<List<Task>>(emptyList())
    var errorMessage by mutableStateOf<String?>(null)

    fun login(email: String, pass: String) {
        viewModelScope.launch {
            try {
                val response = RetrofitClient.api.login(LoginRequest(email, pass))
                token = "Bearer ${response.token}"
                errorMessage = null
                loadTasks()
            } catch (e: Exception) {
                errorMessage = "Falha no login: ${e.message}"
            }
        }
    }

    fun loadTasks() {
        val auth = token ?: return
        viewModelScope.launch {
            try {
                tasks = RetrofitClient.api.getTasks(auth)
            } catch (e: Exception) {
                errorMessage = "Erro ao carregar tarefas"
            }
        }
    }

    fun addTask(title: String) {
        val auth = token ?: return
        if (title.isBlank()) return
        viewModelScope.launch {
            try {
                RetrofitClient.api.createTask(auth, NewTaskRequest(title))
                loadTasks()
            } catch (e: Exception) {
                errorMessage = "Erro ao criar tarefa"
            }
        }
    }
}
