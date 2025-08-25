package com.example.parciali.data.remote

import com.example.parciali.data.model.User
import retrofit2.http.GET


interface ApiService {
    @GET("users")
    suspend fun getUsers(): List<User>
}