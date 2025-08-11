package com.mehmetfatihkose.localdatabaseroom2.data.remote

import com.mehmetfatihkose.localdatabaseroom2.data.remote.dto.UserDto
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path

interface ApiService {
    
    @GET("users")
    suspend fun getUsers(): Response<List<UserDto>>
    
    @GET("users/{id}")
    suspend fun getUserById(@Path("id") id: Int): Response<UserDto>
}