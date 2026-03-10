package com.example.userappviews.data.remote

import kotlinx.serialization.Serializable

@Serializable
data class UserResponseDto(
    val results: List<UserDto>
)

@Serializable
data class UserDto(
    val name: NameDto,
    val email: String,
    val phone: String
)
@Serializable
data class NameDto(
    val title: String,
    val first: String,
    val last: String
)
