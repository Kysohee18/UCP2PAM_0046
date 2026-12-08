package com.example.ternakku.repositori

import android.app.Application
import com.example.ternakku.BuildConfig
import com.example.ternakku.apiservice.ServiceApiTernak
import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Retrofit

class AplikasiTernak : Application() {
    val container: ContainerApp by lazy { ContainerApp() }
}

class ContainerApp {
    val repository: RepositoryTernak by lazy {
        val json = Json { ignoreUnknownKeys = true }
        val api = Retrofit.Builder()
            .baseUrl(BuildConfig.API_URL)
            .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
            .build()
            .create(ServiceApiTernak::class.java)
        JaringanRepositoryTernak(api, json)
    }
}
