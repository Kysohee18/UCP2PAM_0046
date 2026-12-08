package com.example.ternakku.apiservice

import com.example.ternakku.modeldata.AkunTerdaftar
import com.example.ternakku.modeldata.DataHewan
import com.example.ternakku.modeldata.DataResponse
import com.example.ternakku.modeldata.FormHewan
import com.example.ternakku.modeldata.LoginRequest
import com.example.ternakku.modeldata.PesanResponse
import com.example.ternakku.modeldata.RegisterRequest
import com.example.ternakku.modeldata.Sesi
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface ServiceApiTernak {
    @POST("auth/login")
    suspend fun login(@Body login: LoginRequest): Sesi

    @POST("auth/register")
    suspend fun register(@Body akun: RegisterRequest): DataResponse<AkunTerdaftar>

    @GET("hewan")
    suspend fun daftar(@Header("Authorization") authorization: String): DataResponse<List<DataHewan>>

    @GET("hewan/{id}")
    suspend fun detail(
        @Header("Authorization") authorization: String,
        @Path("id") id: Int,
    ): DataResponse<DataHewan>

    @POST("hewan")
    suspend fun tambah(
        @Header("Authorization") authorization: String,
        @Body form: FormHewan,
    ): DataResponse<DataHewan>

    @PUT("hewan/{id}")
    suspend fun ubah(
        @Header("Authorization") authorization: String,
        @Path("id") id: Int,
        @Body form: FormHewan,
    ): DataResponse<DataHewan>

    @DELETE("hewan/{id}")
    suspend fun hapus(
        @Header("Authorization") authorization: String,
        @Path("id") id: Int,
    ): PesanResponse
}
