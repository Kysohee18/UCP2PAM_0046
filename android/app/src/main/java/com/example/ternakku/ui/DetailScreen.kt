package com.example.ternakku.ui

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.unit.dp
import com.example.ternakku.modeldata.DataHewan
import com.example.ternakku.viewmodel.StatusBaca
import com.example.ternakku.viewmodel.StatusPerubahan

@Composable
fun DetailScreen(
    status: StatusBaca<DataHewan>,
    perubahan: StatusPerubahan,
    muat: () -> Unit,
    edit: () -> Unit,
    hapus: () -> Unit,
    kembali: () -> Unit,
) {
    var konfirmasi by rememberSaveable { mutableStateOf(false) }
    BackHandler(enabled = perubahan.sibuk) {}
    BingkaiTernak("Detail hewan", kembali = kembali.takeUnless { perubahan.sibuk }) { padding ->
        KolomTernak(padding) {
            if (status.memuat) StatusMemuat()
            status.pesan?.let { PesanGagal(it, muat) }
            status.data?.let { hewan ->
                Text(hewan.nama, style = MaterialTheme.typography.headlineMedium)
                Text("Jenis • ${hewan.jenis}")
                Text("Tanggal lahir • ${hewan.tanggalLahir ?: "Belum diisi"}")
                Text("Harga • ${formatHarga(hewan.harga)}")
                Text("Status • ${formatStatus(hewan.status)}")
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    Button(enabled = !perubahan.sibuk && !status.memuat && status.pesan == null, onClick = edit) {
                        Text("Ubah")
                    }
                    OutlinedButton(
                        enabled = !perubahan.sibuk && !status.memuat && status.pesan == null,
                        onClick = { konfirmasi = true },
                    ) { Text(if (perubahan.sibuk) "Menghapus…" else "Hapus") }
                }
                perubahan.pesan?.let { PesanGagal(it) }
                if (konfirmasi) {
                    AlertDialog(
                        onDismissRequest = { konfirmasi = false },
                        title = { Text("Hapus hewan?") },
                        text = { Text("Data ${hewan.nama} akan dihapus dari katalog.") },
                        confirmButton = {
                            TextButton(onClick = {
                                konfirmasi = false
                                hapus()
                            }) { Text("Hapus") }
                        },
                        dismissButton = {
                            TextButton(onClick = { konfirmasi = false }) { Text("Batal") }
                        },
                    )
                }
            }
        }
    }
}
