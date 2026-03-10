package com.example.userappviews.data.mappper

import com.example.userappviews.data.model.User
import com.example.userappviews.data.remote.UserDto

fun UserDto.toDomain(): User {
    return User(
        name = "${this.name.title} ${this.name.first} ${this.name.last}",
        email = this.email,
        phone = this.phone
    )
}

fun List<UserDto>.toDomain(): List<User> {
    return this.map { it.toDomain() }
}