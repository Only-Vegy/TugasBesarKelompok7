package com.example.tugasbesarkelompok7.model

data class PernikahanModel(
    val id: String? = "",
    val nama_suami: String? = "",
    val nik_suami: String? = "",
    val nama_istri: String? = "",
    val nik_istri: String? = "",
    val tanggal_nikah: String? = "",
    val lokasi: String? = "",
    val penghulu: String? = "",
    val status: String? = "Terdaftar"
)

data class PernikahanResponse(
    val success: Boolean,
    val message: String,
    val data: List<PernikahanModel>? = null
)