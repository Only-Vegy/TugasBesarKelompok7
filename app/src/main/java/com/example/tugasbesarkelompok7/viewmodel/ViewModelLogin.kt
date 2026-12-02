package com.example.tugasbesarkelompok7.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.tugasbesarkelompok7.data.RetrofitClient
import kotlinx.coroutines.launch

class ViewModelLogin : ViewModel() {
    var uname by mutableStateOf("")
    var pword by mutableStateOf("")
    var namaLengkap by mutableStateOf("")
    var role by mutableStateOf("user")

    var errorMessage by mutableStateOf<String?>(null)
        private set

    var isLoading by mutableStateOf(false)
        private set

    fun loginAps(onSuccess: (nama: String, userRole: String) -> Unit) {
        if (uname.isBlank() || pword.isBlank()) {
            errorMessage = "Username dan Password Tidak Boleh Kosong"
            return
        }

        viewModelScope.launch {
            isLoading = true
            errorMessage = null
            try {
                val response = RetrofitClient.instance.loginUser(uname, pword)
                if (response.success) {
                    namaLengkap = response.nama_lengkap ?: uname
                    role = response.role ?: "user"
                    onSuccess(namaLengkap, role)
                } else {
                    errorMessage = response.message
                }
            } catch (e: Exception) {
                errorMessage = "Gagal Terhubung Ke Server: ${e.localizedMessage}"
            } finally {
                isLoading = false
            }
        }
    }

    fun registerAps(nama: String, onSuccess: (msg: String) -> Unit) {
        if (uname.isBlank() || pword.isBlank() || nama.isBlank()) {
            errorMessage = "Semua field harus diisi"
            return
        }

        viewModelScope.launch {
            isLoading = true
            errorMessage = null
            try {
                val response = RetrofitClient.instance.registerUser(uname, pword, nama)
                if (response.success) {
                    val msg = response.message ?: "Registrasi Berhasil!"
                    clearForm()
                    onSuccess(msg)
                } else {
                    errorMessage = response.message
                }
            } catch (e: Exception) {
                errorMessage = "Gagal Mendaftar: ${e.localizedMessage}"
            } finally {
                isLoading = false
            }
        }
    }

    fun clearForm() {
        uname = ""
        pword = ""
        namaLengkap = ""
        errorMessage = null
    }
}