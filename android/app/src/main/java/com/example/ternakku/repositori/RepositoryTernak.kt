package com.example.ternakku.repositori

import android.util.Log
import com.example.ternakku.BuildConfig
import com.example.ternakku.apiservice.ServiceApiTernak
import com.example.ternakku.modeldata.DataHewan
import com.example.ternakku.modeldata.FormHewan
import com.example.ternakku.modeldata.LoginRequest
import com.example.ternakku.modeldata.PesanResponse
import com.example.ternakku.modeldata.RegisterRequest
import com.example.ternakku.modeldata.Sesi
import java.io.IOException
import kotlinx.serialization.SerializationException
import kotlinx.serialization.json.Json
import retrofit2.HttpException

interface RepositoryTernak {
    suspend fun login(email: String, password: String): Sesi
    suspend fun register(username: String, email: String, password: String): String
    suspend fun daftar(token: String): List<DataHewan>
    suspend fun detail(token: String, id: Int): DataHewan
    suspend fun tambah(token: String, form: FormHewan): DataHewan
    suspend fun ubah(token: String, id: Int, form: FormHewan): DataHewan
    suspend fun hapus(token: String, id: Int)
}

class SesiBerakhir : Exception()
class KesalahanApi(message: String) : Exception(message)

class JaringanRepositoryTernak(
    private val api: ServiceApiTernak,
    private val json: Json,
) : RepositoryTernak {
    override suspend fun login(email: String, password: String) = jalankan {
        api.login(LoginRequest(email, password))
    }

    override suspend fun register(username: String, email: String, password: String) = jalankan {
        api.register(RegisterRequest(username, email, password)).data.email
    }

    override suspend fun daftar(token: String) = jalankan(terlindungi = true) {
        api.daftar("Bearer $token").data
    }

    override suspend fun detail(token: String, id: Int) = jalankan(terlindungi = true) {
        api.detail("Bearer $token", id).data
    }

    override suspend fun tambah(token: String, form: FormHewan) = jalankan(terlindungi = true) {
        api.tambah("Bearer $token", form).data
    }

    override suspend fun ubah(token: String, id: Int, form: FormHewan) =
        jalankan(terlindungi = true) { api.ubah("Bearer $token", id, form).data }

    override suspend fun hapus(token: String, id: Int) {
        jalankan(terlindungi = true) { api.hapus("Bearer $token", id) }
    }

    private inline fun <T> jalankan(terlindungi: Boolean = false, tindakan: () -> T): T {
        try {
            return tindakan()
        } catch (error: HttpException) {
            if (terlindungi && error.code() in listOf(401, 403)) throw SesiBerakhir()
            if (!terlindungi && error.code() == 401) {
                throw KesalahanApi("Email atau kata sandi salah.")
            }
            val pesan = if (error.code() in 400..499) {
                runCatching {
                    error.response()?.errorBody()?.use { body ->
                        json.decodeFromString<PesanResponse>(body.string()).message
                    }
                }.getOrNull()
            } else null
            throw KesalahanApi(pesan ?: "Server gagal memproses permintaan. Coba lagi.")
        } catch (error: IOException) {
            if (BuildConfig.DEBUG) Log.e("TernakKU", "Network request failed", error)
            throw KesalahanApi("Koneksi ke server gagal. Periksa jaringan dan coba lagi.")
        } catch (_: SerializationException) {
            throw KesalahanApi("Respons server tidak dapat dibaca.")
        }
    }
}
