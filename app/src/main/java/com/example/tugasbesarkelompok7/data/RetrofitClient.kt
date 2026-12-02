package com.example.tugasbesarkelompok7.data

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {
    // 10.0.2.2 adalah IP untuk emulator
    // untuk konek kabel hp IPnya
    // ipconfig di cmd adalah IPv4 wifi komputer
    // dengan syarat sama sama dalam 1 wifi untuk android
    private const val BASE_URL = "http://192.168.0.101/TugasBesarKUA/"

    val instance: ApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiService::class.java)
    }
}