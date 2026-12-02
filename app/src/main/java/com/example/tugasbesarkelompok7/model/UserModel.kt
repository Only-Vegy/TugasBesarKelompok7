package com.example.tugasbesarkelompok7.model

data class UserModel(
    val id: String? = "",
    val username: String? = "",
    val nama: String? = "",
    val role: String? = "user"
)

data class UserResponse(
    val success: Boolean,
    val message: String,
    val data: List<UserModel>? = null
)