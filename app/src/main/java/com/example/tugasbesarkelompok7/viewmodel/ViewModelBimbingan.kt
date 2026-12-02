package com.example.tugasbesarkelompok7.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.tugasbesarkelompok7.data.RetrofitClient
import com.example.tugasbesarkelompok7.model.BimbinganModel
import kotlinx.coroutines.launch

class ViewModelBimbingan : ViewModel() {
    var listBimbingan by mutableStateOf<List<BimbinganModel>>(emptyList())
    var isLoading by mutableStateOf(false)
        private set
    var errorMessage by mutableStateOf<String?>(null)
        private set

    var idBimbingan by mutableStateOf("")
    var namaPasangan by mutableStateOf("")
    var tanggalBimbingan by mutableStateOf("")
    var jamBimbingan by mutableStateOf("09:00 WIB")
    var materiBimbingan by mutableStateOf("")
    var statusBimbingan by mutableStateOf("Dijadwalkan")

    fun ambilBimbingan() {
        viewModelScope.launch {
            isLoading = true
            try {
                val response = RetrofitClient.instance.tampilBimbingan()
                if (response.success) {
                    listBimbingan = response.data ?: emptyList()
                } else {
                    errorMessage = response.message
                }
            } catch (e: Exception) {
                errorMessage = "Error : ${e.localizedMessage}"
            } finally {
                isLoading = false
            }
        }
    }

    fun cekValidasiForm(onSuccess: () -> Unit) {
        if (namaPasangan.isBlank() || materiBimbingan.isBlank()) {
            errorMessage = "Nama Pasangan dan Materi Wajib Diisi"
        } else {
            errorMessage = null
            onSuccess()
        }
    }

    fun simpanBimbingan(onSuccess: () -> Unit) {
        cekValidasiForm {
            viewModelScope.launch {
                isLoading = true
                errorMessage = null
                try {
                    val response = if (idBimbingan.isEmpty()) {
                        RetrofitClient.instance.tambahBimbingan(
                            namaPasangan, tanggalBimbingan, jamBimbingan, materiBimbingan, statusBimbingan
                        )
                    } else {
                        RetrofitClient.instance.ubahBimbingan(
                            idBimbingan, namaPasangan, tanggalBimbingan, jamBimbingan, materiBimbingan, statusBimbingan
                        )
                    }
                    if (response.success) {
                        clearForm()
                        ambilBimbingan()
                        onSuccess()
                    } else {
                        errorMessage = response.message ?: "Gagal Menyimpan Bimbingan"
                    }
                } catch (e: Exception) {
                    errorMessage = "Gagal menyimpan ${e.localizedMessage}"
                } finally {
                    isLoading = false
                }
            }
        }
    }

    fun editBimbingan(bm: BimbinganModel) {
        idBimbingan = bm.id ?: ""
        namaPasangan = bm.nama_pasangan ?: ""
        tanggalBimbingan = bm.tanggal_bimbingan ?: ""
        jamBimbingan = if (bm.jam_bimbingan.isNullOrBlank()) "09:00 WIB" else bm.jam_bimbingan
        materiBimbingan = bm.materi ?: ""
        statusBimbingan = if (bm.status.isNullOrBlank()) "Dijadwalkan" else bm.status
    }

    fun bersihkanBimbingan(id: String) {
        viewModelScope.launch {
            isLoading = true
            try {
                val response = RetrofitClient.instance.hapusBimbingan(id)
                if (response.success) {
                    ambilBimbingan()
                } else {
                    errorMessage = response.message
                }
            } catch (e: Exception) {
                errorMessage = "Gagal menghapus: ${e.localizedMessage}"
            } finally {
                isLoading = false
            }
        }
    }

    fun clearForm() {
        idBimbingan = ""
        namaPasangan = ""
        tanggalBimbingan = ""
        jamBimbingan = "09:00 WIB"
        materiBimbingan = ""
        statusBimbingan = "Dijadwalkan"
        errorMessage = null
    }
}