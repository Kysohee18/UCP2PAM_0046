package com.example.ternakku.modeldata

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class DataHewan(
    val id: Int,
    val nama: String,
    val jenis: String,
    @SerialName("tanggal_lahir") val tanggalLahir: String? = null,
    val harga: Int,
    val status: String? = null,
)

@Serializable
data class FormHewan(
    val nama: String,
    val jenis: String,
    // A null date clears the existing value on update.
    @SerialName("tanggal_lahir") val tanggalLahir: String?,
    val harga: Int,
    val status: String,
)

@Serializable
data class LoginRequest(val email: String, val password: String)

@Serializable
data class RegisterRequest(val username: String, val email: String, val password: String)

@Serializable
data class AkunTerdaftar(val email: String)

@Serializable
data class Akun(val id: String, val username: String)

@Serializable
data class Sesi(val token: String, val user: Akun)

@Serializable
data class DataResponse<T>(val data: T)

@Serializable
data class PesanResponse(val message: String)
