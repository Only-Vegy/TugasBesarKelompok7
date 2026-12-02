package com.example.tugasbesarkelompok7.model

data class LoginModel(
    val success: Boolean,
    val message: String,
    val nama_lengkap: String? = null,
    val role: String? = "user"
)

data class RegisterModel(
    val success: Boolean,
    val message: String
)