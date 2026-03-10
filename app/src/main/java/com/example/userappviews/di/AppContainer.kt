package com.example.userappviews.di

import android.content.Context
import com.example.userappviews.data.remote.UserApiService
import com.example.userappviews.data.repository.UserRepository
import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Retrofit

class AppContainer(context: Context){
    private val baseUrl = "https://randomuser.me/api/"
    private val json = Json {
        ignoreUnknownKeys = true // Ignora los campos que no definiste en tu DTO
        //coerceInputValues = true // Por si llegan nulls donde no esperas
    }
    private val retrofit = Retrofit.Builder()
        .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
        .baseUrl(baseUrl)
        .build()
    private val retrofitService: UserApiService by lazy {retrofit.create(UserApiService::class.java)}
    val userRepository: UserRepository by lazy {UserRepository(retrofitService)}

    //val getRandomUsersUseCase: GetRandomUsersUseCase by lazy {GetRandomUsersUseCase(userRepository)}

}