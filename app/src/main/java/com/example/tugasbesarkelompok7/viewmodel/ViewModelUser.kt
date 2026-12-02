package com.example.tugasbesarkelompok7.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.tugasbesarkelompok7.data.RetrofitClient
import com.example.tugasbesarkelompok7.model.UserModel
import kotlinx.coroutines.launch

class ViewModelUser : ViewModel() {
    var listUser by mutableStateOf<List<UserModel>>(emptyList())
    var isLoading by mutableStateOf(false)
        private set
    var errorMessage by mutableStateOf<String?>(null)
        private set

    var idUser by mutableStateOf("")
    var unameUser by mutableStateOf("")
    var passUser by mutableStateOf("")
    var namaUser by mutableStateOf("")
    var roleUser by mutableStateOf("user")

    fun ambilUser() {
        viewModelScope.launch {
            isLoading = true
            try {
                val response = RetrofitClient.instance.tampilUser()
                if (response.success) {
                    listUser = response.data ?: emptyList()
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
        if (unameUser.isBlank() || namaUser.isBlank()) {
            errorMessage = "Username dan Nama Wajib Diisi"
        } else {
            errorMessage = null
            onSuccess()
        }
    }

    fun simpanUser(onSuccess: () -> Unit) {
        cekValidasiForm {
            viewModelScope.launch {
                isLoading = true
                errorMessage = null
                try {
                    val response = if (idUser.isEmpty()) {
                        RetrofitClient.instance.tambahUser(unameUser, passUser, namaUser, roleUser)
                    } else {
                        RetrofitClient.instance.ubahUser(idUser, unameUser, namaUser, roleUser, passUser)
                    }
                    if (response.success) {
                        clearForm()
                        ambilUser()
                        onSuccess()
                    } else {
                        errorMessage = response.message ?: "Gagal Menyimpan Data User"
                    }
                } catch (e: Exception) {
                    errorMessage = "Gagal menyimpan ${e.localizedMessage}"
                } finally {
                    isLoading = false
                }
            }
        }
    }

    fun editUser(um: UserModel) {
        idUser = um.id ?: ""
        unameUser = um.username ?: ""
        passUser = ""
        namaUser = um.nama ?: ""
        roleUser = um.role ?: "user"
    }

    fun bersihkanUser(id: String) {
        viewModelScope.launch {
            isLoading = true
            try {
                val response = RetrofitClient.instance.hapusUser(id)
                if (response.success) {
                    ambilUser()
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
        idUser = ""
        unameUser = ""
        passUser = ""
        namaUser = ""
        roleUser = "user"
        errorMessage = null
    }
}