package com.example.tugasbesarkelompok7.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.tugasbesarkelompok7.data.RetrofitClient
import com.example.tugasbesarkelompok7.model.PenghuluModel
import kotlinx.coroutines.launch

class ViewModelPenghulu : ViewModel() {
    var listPenghulu by mutableStateOf<List<PenghuluModel>>(emptyList())
    var isLoading by mutableStateOf(false)
        private set
    var errorMessage by mutableStateOf<String?>(null)
        private set

    var idPenghulu by mutableStateOf("")
    var nipPenghulu by mutableStateOf("")
    var namaPenghulu by mutableStateOf("")
    var jabatanPenghulu by mutableStateOf("")
    var noHpPenghulu by mutableStateOf("")
    var alamatPenghulu by mutableStateOf("")

    fun ambilPenghulu() {
        viewModelScope.launch {
            isLoading = true
            try {
                val response = RetrofitClient.instance.tampilPenghulu()
                if (response.success) {
                    listPenghulu = response.data ?: emptyList()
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
        if (nipPenghulu.isBlank() || namaPenghulu.isBlank() || jabatanPenghulu.isBlank()) {
            errorMessage = "NIP, Nama, dan Jabatan Wajib Diisi"
        } else {
            errorMessage = null
            onSuccess()
        }
    }

    fun simpanPenghulu(onSuccess: () -> Unit) {
        cekValidasiForm {
            viewModelScope.launch {
                isLoading = true
                errorMessage = null
                try {
                    val response = if (idPenghulu.isEmpty()) {
                        RetrofitClient.instance.tambahPenghulu(nipPenghulu, namaPenghulu, jabatanPenghulu, noHpPenghulu, alamatPenghulu)
                    } else {
                        RetrofitClient.instance.ubahPenghulu(idPenghulu, nipPenghulu, namaPenghulu, jabatanPenghulu, noHpPenghulu, alamatPenghulu)
                    }
                    if (response.success) {
                        clearForm()
                        ambilPenghulu()
                        onSuccess()
                    } else {
                        errorMessage = response.message ?: "Gagal Menyimpan Data Penghulu"
                    }
                } catch (e: Exception) {
                    errorMessage = "Gagal menyimpan ${e.localizedMessage}"
                } finally {
                    isLoading = false
                }
            }
        }
    }

    fun editPenghulu(pm: PenghuluModel) {
        idPenghulu = pm.id ?: ""
        nipPenghulu = pm.nip ?: ""
        namaPenghulu = pm.nama ?: ""
        jabatanPenghulu = pm.jabatan ?: ""
        noHpPenghulu = pm.no_hp ?: ""
        alamatPenghulu = pm.alamat ?: ""
    }

    fun bersihkanPenghulu(id: String) {
        viewModelScope.launch {
            isLoading = true
            try {
                val response = RetrofitClient.instance.hapusPenghulu(id)
                if (response.success) {
                    ambilPenghulu()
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
        idPenghulu = ""
        nipPenghulu = ""
        namaPenghulu = ""
        jabatanPenghulu = ""
        noHpPenghulu = ""
        alamatPenghulu = ""
        errorMessage = null
    }
}