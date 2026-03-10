package com.example.userappviews.data.repository

import com.example.userappviews.data.mappper.toDomain
import com.example.userappviews.data.model.User
import com.example.userappviews.data.remote.UserApiService

class UserRepository(private val userApiService: UserApiService) {
    suspend fun getRandomUsers(page: Int): List<User> {
        val response = userApiService.getRandomUsers(page)
        return response.results.toDomain()
    }
}