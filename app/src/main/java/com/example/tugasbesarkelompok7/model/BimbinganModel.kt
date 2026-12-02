package com.example.tugasbesarkelompok7.model

data class BimbinganModel(
    val id: String? = "",
    val nama_pasangan: String? = "",
    val tanggal_bimbingan: String? = "",
    val jam_bimbingan: String? = "09:00 WIB",
    val materi: String? = "",
    val status: String? = "Dijadwalkan"
)

data class BimbinganResponse(
    val success: Boolean,
    val message: String,
    val data: List<BimbinganModel>? = null
)