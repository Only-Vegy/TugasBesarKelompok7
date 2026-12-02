package com.example.tugasbesarkelompok7.model

data class PenghuluModel(
    val id: String? = "",
    val nip: String? = "",
    val nama: String? = "",
    val jabatan: String? = "",
    val no_hp: String? = "",
    val alamat: String? = ""
)

data class PenghuluResponse(
    val success: Boolean,
    val message: String,
    val data: List<PenghuluModel>? = null
)