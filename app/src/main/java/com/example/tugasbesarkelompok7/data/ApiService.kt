package com.example.tugasbesarkelompok7.data

import com.example.tugasbesarkelompok7.model.BimbinganResponse
import com.example.tugasbesarkelompok7.model.LoginModel
import com.example.tugasbesarkelompok7.model.PenghuluResponse
import com.example.tugasbesarkelompok7.model.PernikahanResponse
import com.example.tugasbesarkelompok7.model.RegisterModel
import com.example.tugasbesarkelompok7.model.UserResponse
import retrofit2.http.Field
import retrofit2.http.FormUrlEncoded
import retrofit2.http.POST

interface ApiService {

    // --- LOGIN & REGISTER ---
    @FormUrlEncoded
    @POST("auth/login.php")
    suspend fun loginUser(
        @Field("username") username: String,
        @Field("password") pass: String
    ): LoginModel

    @FormUrlEncoded
    @POST("auth/register.php")
    suspend fun registerUser(
        @Field("username") username: String,
        @Field("password") pass: String,
        @Field("nama") nama: String
    ): RegisterModel

    // --- CRUD PENGHULU ---
    @POST("penghulu/tampil_penghulu.php")
    suspend fun tampilPenghulu(): PenghuluResponse

    @FormUrlEncoded
    @POST("penghulu/tambah_penghulu.php")
    suspend fun tambahPenghulu(
        @Field("nip") nip: String,
        @Field("nama") nama: String,
        @Field("jabatan") jabatan: String,
        @Field("no_hp") noHp: String,
        @Field("alamat") alamat: String
    ): PenghuluResponse

    @FormUrlEncoded
    @POST("penghulu/ubah_penghulu.php")
    suspend fun ubahPenghulu(
        @Field("id") id: String,
        @Field("nip") nip: String,
        @Field("nama") nama: String,
        @Field("jabatan") jabatan: String,
        @Field("no_hp") noHp: String,
        @Field("alamat") alamat: String
    ): PenghuluResponse

    @FormUrlEncoded
    @POST("penghulu/hapus_penghulu.php")
    suspend fun hapusPenghulu(
        @Field("id") id: String
    ): PenghuluResponse

    // --- CRUD PERNIKAHAN ---
    @POST("pernikahan/tampil_pernikahan.php")
    suspend fun tampilPernikahan(): PernikahanResponse

    @FormUrlEncoded
    @POST("pernikahan/tambah_pernikahan.php")
    suspend fun tambahPernikahan(
        @Field("nama_suami") namaSuami: String,
        @Field("nik_suami") nikSuami: String,
        @Field("nama_istri") namaIstri: String,
        @Field("nik_istri") nikIstri: String,
        @Field("tanggal_nikah") tanggalNikah: String,
        @Field("lokasi") lokasi: String,
        @Field("penghulu") penghulu: String,
        @Field("status") status: String
    ): PernikahanResponse

    @FormUrlEncoded
    @POST("pernikahan/ubah_pernikahan.php")
    suspend fun ubahPernikahan(
        @Field("id") id: String,
        @Field("nama_suami") namaSuami: String,
        @Field("nik_suami") nikSuami: String,
        @Field("nama_istri") namaIstri: String,
        @Field("nik_istri") nikIstri: String,
        @Field("tanggal_nikah") tanggalNikah: String,
        @Field("lokasi") lokasi: String,
        @Field("penghulu") penghulu: String,
        @Field("status") status: String
    ): PernikahanResponse

    @FormUrlEncoded
    @POST("pernikahan/hapus_pernikahan.php")
    suspend fun hapusPernikahan(
        @Field("id") id: String
    ): PernikahanResponse

    // --- CRUD BIMBINGAN PRANIKAH ---
    @POST("bimbingan/tampil_bimbingan.php")
    suspend fun tampilBimbingan(): BimbinganResponse

    @FormUrlEncoded
    @POST("bimbingan/tambah_bimbingan.php")
    suspend fun tambahBimbingan(
        @Field("nama_pasangan") namaPasangan: String,
        @Field("tanggal_bimbingan") tanggalBimbingan: String,
        @Field("jam_bimbingan") jamBimbingan: String,
        @Field("materi") materi: String,
        @Field("status") status: String
    ): BimbinganResponse

    @FormUrlEncoded
    @POST("bimbingan/ubah_bimbingan.php")
    suspend fun ubahBimbingan(
        @Field("id") id: String,
        @Field("nama_pasangan") namaPasangan: String,
        @Field("tanggal_bimbingan") tanggalBimbingan: String,
        @Field("jam_bimbingan") jamBimbingan: String,
        @Field("materi") materi: String,
        @Field("status") status: String
    ): BimbinganResponse

    @FormUrlEncoded
    @POST("bimbingan/hapus_bimbingan.php")
    suspend fun hapusBimbingan(
        @Field("id") id: String
    ): BimbinganResponse

    // --- CRUD USER ---
    @POST("user/tampil_user.php")
    suspend fun tampilUser(): UserResponse

    @FormUrlEncoded
    @POST("user/tambah_user.php")
    suspend fun tambahUser(
        @Field("username") username: String,
        @Field("password") pass: String,
        @Field("nama") nama: String,
        @Field("role") role: String
    ): UserResponse

    @FormUrlEncoded
    @POST("user/ubah_user.php")
    suspend fun ubahUser(
        @Field("id") id: String,
        @Field("username") username: String,
        @Field("nama") nama: String,
        @Field("role") role: String,
        @Field("password") pass: String
    ): UserResponse

    @FormUrlEncoded
    @POST("user/hapus_user.php")
    suspend fun hapusUser(
        @Field("id") id: String
    ): UserResponse
}