package com.mehmetfatihkose.localdatabaseroom2.data.remote.dto

import com.mehmetfatihkose.localdatabaseroom2.data.local.UserEntity

data class UserDto(
    val id: Int,
    val name: String,
    val email: String,
    val age: Int
)

fun UserDto.toEntity(): UserEntity {
    return UserEntity(
        id = id,
        name = name,
        email = email,
        age = age
    )
}