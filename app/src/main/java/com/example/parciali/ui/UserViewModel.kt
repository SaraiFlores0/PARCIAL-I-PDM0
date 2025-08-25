package com.example.parciali.ui

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.parciali.data.model.User
import com.example.parciali.domain.UserRepository
import kotlinx.coroutines.launch


sealed class UserUiState {
    object Loading : UserUiState()
    data class Success(val users: List<User>) : UserUiState()
    data class Error(val message: String) : UserUiState()
}


class UserViewModel(
    private val repository: UserRepository = UserRepository()
) : ViewModel() {


    var uiState: UserUiState by mutableStateOf(UserUiState.Loading)
        private set


    private var allUsers: List<User> = emptyList()


    var filters: UserFilters by mutableStateOf(UserFilters())
        private set


    val filteredUsers: List<User>
        get() = applyFilters()


    init { loadUsers() }


    fun loadUsers() {
        uiState = UserUiState.Loading
        viewModelScope.launch {
            try {
                allUsers = repository.fetchUsers()
                uiState = UserUiState.Success(allUsers)
            } catch (e: Exception) {
                uiState = UserUiState.Error(e.localizedMessage ?: "Error desconocido")
            }
        }
    }


    fun updateQuery(q: String) { filters = filters.copy(query = q) }
    fun updateField(f: FilterField) { filters = filters.copy(field = f) }


    private fun applyFilters(): List<User> {
        val q = filters.query.trim()
        if (q.isEmpty()) return allUsers
        return allUsers.filter { user ->
            when (filters.field) {
                FilterField.ALL -> user.name.contains(q, true) || user.address.city.contains(q, true)
                FilterField.NAME -> user.name.contains(q, true)
                FilterField.CITY -> user.address.city.contains(q, true)
            }
        }
    }


    fun findById(id: Int): User? = allUsers.find { it.id == id }
}