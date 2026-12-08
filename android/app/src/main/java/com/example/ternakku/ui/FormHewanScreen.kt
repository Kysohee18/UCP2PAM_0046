package com.example.ternakku.ui

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuAnchorType
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SelectableDates
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.ternakku.modeldata.DataHewan
import com.example.ternakku.modeldata.FormHewan
import com.example.ternakku.viewmodel.StatusBaca
import com.example.ternakku.viewmodel.StatusPerubahan
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneOffset
import java.time.format.DateTimeFormatter
import java.time.format.DateTimeParseException

private const val JENIS_LAINNYA = "Lainnya"
private val pilihanJenisHewan = listOf(
    "Sapi", "Kambing", "Domba", "Kerbau", "Ayam", "Bebek", "Kuda", "Babi",
    "Kelinci", "Burung puyuh", "Angsa",
)
private val formatTanggalForm = DateTimeFormatter.ofPattern("dd/MM/uuuu")

@Composable
fun FormHewanScreen(
    id: Int? = null,
    detail: StatusBaca<DataHewan> = StatusBaca(),
    perubahan: StatusPerubahan,
    muatUlang: () -> Unit = {},
    simpan: (FormHewan) -> Unit,
    kembali: () -> Unit,
) {
    BackHandler(enabled = perubahan.sibuk) {}
    BingkaiTernak(
        judul = if (id == null) "Tambah hewan" else "Ubah hewan",
        kembali = kembali.takeUnless { perubahan.sibuk },
    ) { padding ->
        KolomTernak(padding) {
            val awal = detail.data?.takeIf { it.id == id }
            if (id == null || awal != null) {
                IsianHewan(awal, perubahan, simpan)
            } else {
                detail.pesan?.let { PesanGagal(it, muatUlang) } ?: StatusMemuat()
            }
        }
    }
}

@Composable
private fun IsianHewan(
    awal: DataHewan?,
    perubahan: StatusPerubahan,
    simpan: (FormHewan) -> Unit,
) {
    var nama by rememberSaveable { mutableStateOf(awal?.nama.orEmpty()) }
    val jenisAwal = awal?.jenis.orEmpty()
    var pilihanJenis by rememberSaveable {
        mutableStateOf(
            when {
                jenisAwal.isBlank() -> ""
                jenisAwal in pilihanJenisHewan -> jenisAwal
                else -> JENIS_LAINNYA
            },
        )
    }
    var jenisLainnya by rememberSaveable {
        mutableStateOf(jenisAwal.takeUnless { it in pilihanJenisHewan }.orEmpty())
    }
    var tanggal by rememberSaveable { mutableStateOf(awal?.tanggalLahir.orEmpty()) }
    var harga by rememberSaveable { mutableStateOf(awal?.harga?.toString().orEmpty()) }
    var status by rememberSaveable { mutableStateOf(awal?.status ?: "tersedia") }
    var validasi by rememberSaveable { mutableStateOf(false) }
    val jenis = if (pilihanJenis == JENIS_LAINNYA) jenisLainnya.trim() else pilihanJenis
    val nilaiHarga = harga.trim().toIntOrNull()?.takeIf { it > 0 }
    val namaValid = nama.trim().length in 1..255
    val jenisValid = jenis.length in 1..255
    val tanggalDipilih = tanggalSah(tanggal)
    val tanggalValid = tanggal.isBlank() || tanggalDipilih != null

    OutlinedTextField(nama, { nama = it }, Modifier.fillMaxWidth(), enabled = !perubahan.sibuk,
        label = { Text("Nama hewan") }, singleLine = true, isError = validasi && !namaValid,
        supportingText = { if (validasi && !namaValid) Text("Isi nama hewan, maksimal 255 karakter.") })
    PilihJenisHewan(pilihanJenis, { pilihanJenis = it }, !perubahan.sibuk, validasi && pilihanJenis.isEmpty())
    if (pilihanJenis == JENIS_LAINNYA) {
        OutlinedTextField(
            value = jenisLainnya,
            onValueChange = { jenisLainnya = it },
            modifier = Modifier.fillMaxWidth(),
            enabled = !perubahan.sibuk,
            label = { Text("Jenis hewan lainnya") },
            singleLine = true,
            isError = validasi && !jenisValid,
            supportingText = {
                if (validasi && !jenisValid) Text("Isi jenis hewan, maksimal 255 karakter.")
            },
        )
    }
    OutlinedTextField(harga, { harga = it }, Modifier.fillMaxWidth(), enabled = !perubahan.sibuk,
        label = { Text("Harga dalam rupiah") }, singleLine = true,
        isError = validasi && nilaiHarga == null,
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        supportingText = { if (validasi && nilaiHarga == null) Text("Masukkan harga berupa bilangan bulat positif.") })
    PilihTanggalLahir(
        tanggal = tanggalDipilih,
        nilaiAwal = tanggal,
        ubahTanggal = { tanggal = it?.toString().orEmpty() },
        aktif = !perubahan.sibuk,
        tampilkanError = validasi && !tanggalValid,
    )

    Text("Status", style = MaterialTheme.typography.titleSmall)
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        listOf("tersedia", "terjual").forEach { pilihan ->
            FilterChip(
                selected = status == pilihan,
                onClick = { status = pilihan },
                label = { Text(formatStatus(pilihan)) },
                enabled = !perubahan.sibuk,
            )
        }
    }
    perubahan.pesan?.let { PesanGagal(it) }
    Button(
        enabled = !perubahan.sibuk,
        modifier = Modifier.fillMaxWidth(),
        onClick = {
            validasi = true
            if (namaValid && jenisValid && tanggalValid && nilaiHarga != null) {
                simpan(FormHewan(nama.trim(), jenis, tanggalDipilih?.toString(), nilaiHarga, status))
            }
        },
    ) { Text(if (perubahan.sibuk) "Menyimpan…" else "Simpan") }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun PilihJenisHewan(
    jenis: String,
    ubahJenis: (String) -> Unit,
    aktif: Boolean,
    tampilkanError: Boolean,
) {
    var terbuka by rememberSaveable { mutableStateOf(false) }
    ExposedDropdownMenuBox(expanded = terbuka && aktif, onExpandedChange = { terbuka = it }) {
        OutlinedTextField(
            value = jenis,
            onValueChange = {},
            modifier = Modifier.fillMaxWidth().menuAnchor(ExposedDropdownMenuAnchorType.PrimaryNotEditable, aktif),
            label = { Text("Jenis hewan") },
            readOnly = true,
            singleLine = true,
            enabled = aktif,
            isError = tampilkanError,
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = terbuka && aktif) },
            supportingText = { if (tampilkanError) Text("Pilih jenis hewan.") },
        )
        ExposedDropdownMenu(expanded = terbuka && aktif, onDismissRequest = { terbuka = false }) {
            (pilihanJenisHewan + JENIS_LAINNYA).forEach { pilihan ->
                DropdownMenuItem(
                    text = { Text(pilihan) },
                    onClick = {
                        ubahJenis(pilihan)
                        terbuka = false
                    },
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun PilihTanggalLahir(
    tanggal: LocalDate?,
    nilaiAwal: String,
    ubahTanggal: (LocalDate?) -> Unit,
    aktif: Boolean,
    tampilkanError: Boolean,
) {
    var terbuka by rememberSaveable { mutableStateOf(false) }
    Text("Tanggal lahir (opsional)", style = MaterialTheme.typography.titleSmall)
    OutlinedButton(onClick = { terbuka = true }, modifier = Modifier.fillMaxWidth(), enabled = aktif) {
        Text(tanggal?.format(formatTanggalForm) ?: nilaiAwal.ifBlank { "Pilih tanggal lahir" })
    }
    if (nilaiAwal.isNotBlank()) {
        TextButton(onClick = { ubahTanggal(null) }, enabled = aktif) { Text("Kosongkan tanggal lahir") }
    }
    if (tampilkanError) {
        Text("Pilih tanggal yang valid atau kosongkan tanggal lahir.", color = MaterialTheme.colorScheme.error)
    }
    if (terbuka && aktif) {
        val hariIni = LocalDate.now()
        val hariIniUtc = hariIni.atStartOfDay(ZoneOffset.UTC).toInstant().toEpochMilli()
        val state = rememberDatePickerState(
            initialSelectedDateMillis = tanggal?.takeUnless { it.isAfter(hariIni) }
                ?.atStartOfDay(ZoneOffset.UTC)?.toInstant()?.toEpochMilli(),
            yearRange = 1000..hariIni.year,
            selectableDates = object : SelectableDates {
                override fun isSelectableDate(utcTimeMillis: Long) = utcTimeMillis <= hariIniUtc
            },
        )
        DatePickerDialog(
            onDismissRequest = { terbuka = false },
            confirmButton = {
                TextButton(
                    enabled = state.selectedDateMillis != null,
                    onClick = {
                        state.selectedDateMillis?.let { millis ->
                            ubahTanggal(Instant.ofEpochMilli(millis).atOffset(ZoneOffset.UTC).toLocalDate())
                        }
                        terbuka = false
                    },
                ) { Text("Pilih") }
            },
            dismissButton = { TextButton(onClick = { terbuka = false }) { Text("Batal") } },
        ) {
            DatePicker(state = state, showModeToggle = false)
        }
    }
}

private fun tanggalSah(tanggal: String): LocalDate? {
    if (tanggal.length != 10) return null
    return try {
        LocalDate.parse(tanggal).takeIf { it.year >= 1000 }
    } catch (_: DateTimeParseException) {
        null
    }
}
