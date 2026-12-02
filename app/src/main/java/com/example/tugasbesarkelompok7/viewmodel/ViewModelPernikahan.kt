package com.example.tugasbesarkelompok7.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.tugasbesarkelompok7.data.RetrofitClient
import com.example.tugasbesarkelompok7.model.PernikahanModel
import kotlinx.coroutines.launch

class ViewModelPernikahan : ViewModel() {
    var listPernikahan by mutableStateOf<List<PernikahanModel>>(emptyList())
    var isLoading by mutableStateOf(false)
        private set
    var errorMessage by mutableStateOf<String?>(null)
        private set

    var idPernikahan by mutableStateOf("")
    var namaSuami by mutableStateOf("")
    var nikSuami by mutableStateOf("")
    var namaIstri by mutableStateOf("")
    var nikIstri by mutableStateOf("")
    var tanggalNikah by mutableStateOf("")
    var lokasiNikah by mutableStateOf("")
    var penghuluNikah by mutableStateOf("Belum Ditentukan")
    var statusNikah by mutableStateOf("Terdaftar")

    fun ambilPernikahan() {
        viewModelScope.launch {
            isLoading = true
            try {
                val response = RetrofitClient.instance.tampilPernikahan()
                if (response.success) {
                    listPernikahan = response.data ?: emptyList()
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
        if (namaSuami.isBlank() || namaIstri.isBlank()) {
            errorMessage = "Nama Calon Suami dan Istri Wajib Diisi"
        } else {
            errorMessage = null
            onSuccess()
        }
    }

    fun simpanPernikahan(onSuccess: () -> Unit) {
        cekValidasiForm {
            viewModelScope.launch {
                isLoading = true
                errorMessage = null
                try {
                    val response = if (idPernikahan.isEmpty()) {
                        RetrofitClient.instance.tambahPernikahan(
                            namaSuami, nikSuami, namaIstri, nikIstri, tanggalNikah, lokasiNikah, penghuluNikah, statusNikah
                        )
                    } else {
                        RetrofitClient.instance.ubahPernikahan(
                            idPernikahan, namaSuami, nikSuami, namaIstri, nikIstri, tanggalNikah, lokasiNikah, penghuluNikah, statusNikah
                        )
                    }
                    if (response.success) {
                        clearForm()
                        ambilPernikahan()
                        onSuccess()
                    } else {
                        errorMessage = response.message ?: "Gagal Menyimpan Data Pernikahan"
                    }
                } catch (e: Exception) {
                    errorMessage = "Gagal menyimpan ${e.localizedMessage}"
                } finally {
                    isLoading = false
                }
            }
        }
    }

    fun editPernikahan(pm: PernikahanModel) {
        idPernikahan = pm.id ?: ""
        namaSuami = pm.nama_suami ?: ""
        nikSuami = pm.nik_suami ?: ""
        namaIstri = pm.nama_istri ?: ""
        nikIstri = pm.nik_istri ?: ""
        tanggalNikah = pm.tanggal_nikah ?: ""
        lokasiNikah = pm.lokasi ?: ""
        penghuluNikah = if (pm.penghulu.isNullOrBlank()) "Belum Ditentukan" else pm.penghulu
        statusNikah = if (pm.status.isNullOrBlank()) "Terdaftar" else pm.status
    }

    fun bersihkanPernikahan(id: String) {
        viewModelScope.launch {
            isLoading = true
            try {
                val response = RetrofitClient.instance.hapusPernikahan(id)
                if (response.success) {
                    ambilPernikahan()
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
        idPernikahan = ""
        namaSuami = ""
        nikSuami = ""
        namaIstri = ""
        nikIstri = ""
        tanggalNikah = ""
        lokasiNikah = ""
        penghuluNikah = "Belum Ditentukan"
        statusNikah = "Terdaftar"
        errorMessage = null
    }
}