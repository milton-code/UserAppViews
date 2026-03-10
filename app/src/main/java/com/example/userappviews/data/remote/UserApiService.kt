package com.example.userappviews.data.remote

import retrofit2.http.GET
import retrofit2.http.Query

interface UserApiService {
    @GET("?") // Solo deja el endpoint base o la ruta sin los parámetros dinámicos
    suspend fun getRandomUsers(
        @Query("page") page: Int,
        @Query("results") results: Int = 10, // Puedes incluir los fijos aquí
        @Query("seed") seed: String = "abc"
    ): UserResponseDto
}