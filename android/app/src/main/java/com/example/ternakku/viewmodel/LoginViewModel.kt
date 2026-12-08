package com.example.ternakku.viewmodel

import android.util.Patterns
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ternakku.modeldata.Sesi
import com.example.ternakku.repositori.KesalahanApi
import com.example.ternakku.repositori.RepositoryTernak
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class StatusLogin(
    val sesi: Sesi? = null,
    val memuat: Boolean = false,
    val pesan: String? = null,
    val pesanSukses: String? = null,
    val emailTerdaftar: String? = null,
)

class LoginViewModel(private val repo: RepositoryTernak) : ViewModel() {
    private val _status = MutableStateFlow(StatusLogin())
    val status = _status.asStateFlow()

    fun login(email: String, password: String) {
        if (_status.value.memuat) return
        val emailLogin = email.trim()
        if (!Patterns.EMAIL_ADDRESS.matcher(emailLogin).matches() || password.isEmpty()) {
            _status.value = StatusLogin(pesan = "Masukkan email yang valid dan kata sandi.")
            return
        }
        _status.value = StatusLogin(memuat = true)
        viewModelScope.launch {
            _status.value = try {
                StatusLogin(sesi = repo.login(emailLogin, password))
            } catch (error: KesalahanApi) {
                StatusLogin(pesan = error.message)
            }
        }
    }

    fun register(username: String, email: String, password: String) {
        if (_status.value.memuat) return
        val namaAkun = username.trim()
        val emailDaftar = email.trim().lowercase()
        val pesanValidasi = when {
            namaAkun.length < 3 || namaAkun.any(Char::isWhitespace) ->
                "Nama pengguna minimal 3 karakter dan tanpa spasi."
            !Patterns.EMAIL_ADDRESS.matcher(emailDaftar).matches() -> "Masukkan email yang valid."
            password.codePointCount(0, password.length) < 8 -> "Kata sandi minimal 8 karakter."
            else -> null
        }
        if (pesanValidasi != null) {
            _status.value = StatusLogin(pesan = pesanValidasi)
            return
        }

        _status.value = StatusLogin(memuat = true)
        viewModelScope.launch {
            _status.value = try {
                val emailAkun = repo.register(namaAkun, emailDaftar, password)
                StatusLogin(pesanSukses = "Pendaftaran berhasil. Silakan masuk.", emailTerdaftar = emailAkun)
            } catch (error: KesalahanApi) {
                StatusLogin(pesan = error.message)
            }
        }
    }

    fun bersihkanPesan() {
        _status.update { it.copy(pesan = null, pesanSukses = null, emailTerdaftar = null) }
    }

    fun keluar(kedaluwarsa: Boolean = false) {
        _status.value = StatusLogin(
            pesan = if (kedaluwarsa) "Sesi telah berakhir. Silakan masuk kembali." else null,
        )
    }
}
