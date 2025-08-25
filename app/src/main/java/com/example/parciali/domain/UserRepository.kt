package com.example.parciali.domain

import com.example.parciali.data.model.User
import com.example.parciali.data.remote.RetrofitClient



class UserRepository {
    suspend fun fetchUsers(): List<User> = RetrofitClient.api.getUsers()
}