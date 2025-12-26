package com.example.todocollaborativeapp.api

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {
    // URL de base de l'API - À modifier selon votre serveur
    private const val BASE_URL = "http://10.0.2.2:3000/api/" // Pour l'émulateur Android
    
    private val retrofit: Retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    val apiService: ApiService = retrofit.create(ApiService::class.java)
}

