package com.example.ternakku.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ternakku.modeldata.DataHewan
import com.example.ternakku.modeldata.FormHewan
import com.example.ternakku.repositori.KesalahanApi
import com.example.ternakku.repositori.RepositoryTernak
import com.example.ternakku.repositori.SesiBerakhir
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class StatusBaca<T>(
    val data: T? = null,
    val memuat: Boolean = true,
    val pesan: String? = null,
)

data class StatusPerubahan(val sibuk: Boolean = false, val pesan: String? = null)

class KatalogViewModel(
    private val repo: RepositoryTernak,
    private val token: String,
    private val sesiBerakhir: () -> Unit,
) : ViewModel() {
    private val _katalog = MutableStateFlow(StatusBaca<List<DataHewan>>())
    val katalog = _katalog.asStateFlow()
    private val _detail = MutableStateFlow(StatusBaca<DataHewan>())
    val detail = _detail.asStateFlow()
    private val _perubahan = MutableStateFlow(StatusPerubahan())
    val perubahan = _perubahan.asStateFlow()
    private var permintaanDaftar: Job? = null
    private var permintaanDetail: Job? = null

    fun muatKatalog() {
        permintaanDaftar?.cancel()
        _katalog.update { it.copy(memuat = true, pesan = null) }
        permintaanDaftar = baca(_katalog) { repo.daftar(token) }
    }

    fun muatDetail(id: Int) {
        permintaanDetail?.cancel()
        _detail.update { StatusBaca(data = it.data?.takeIf { data -> data.id == id }) }
        permintaanDetail = baca(_detail) { repo.detail(token, id) }
    }

    private fun <T> baca(status: MutableStateFlow<StatusBaca<T>>, tindakan: suspend () -> T) =
        viewModelScope.launch {
            try {
                status.value = StatusBaca(data = tindakan(), memuat = false)
            } catch (_: SesiBerakhir) {
                sesiBerakhir()
            } catch (error: KesalahanApi) {
                status.update { it.copy(memuat = false, pesan = error.message) }
            }
        }

    fun simpan(id: Int?, form: FormHewan, selesai: (Int) -> Unit) =
        ubah(selesai) {
            if (id == null) repo.tambah(token, form).id else repo.ubah(token, id, form).id
        }

    fun hapus(id: Int, selesai: () -> Unit) = ubah({ selesai() }) { repo.hapus(token, id) }

    fun bersihkanPesan() {
        _perubahan.update { it.copy(pesan = null) }
    }

    private fun <T> ubah(selesai: (T) -> Unit, tindakan: suspend () -> T) {
        if (_perubahan.value.sibuk) return
        _perubahan.value = StatusPerubahan(sibuk = true)
        viewModelScope.launch {
            try {
                val hasil = tindakan()
                _perubahan.value = StatusPerubahan()
                selesai(hasil)
            } catch (_: SesiBerakhir) {
                _perubahan.value = StatusPerubahan()
                sesiBerakhir()
            } catch (error: KesalahanApi) {
                _perubahan.value = StatusPerubahan(pesan = error.message)
            }
        }
    }
}
