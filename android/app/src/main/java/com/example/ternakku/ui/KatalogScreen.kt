package com.example.ternakku.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.ternakku.modeldata.DataHewan
import com.example.ternakku.viewmodel.StatusBaca

@Composable
fun KatalogScreen(
    status: StatusBaca<List<DataHewan>>,
    username: String,
    muat: () -> Unit,
    tambah: () -> Unit,
    detail: (Int) -> Unit,
    keluar: () -> Unit,
) {
    var kueri by rememberSaveable { mutableStateOf("") }
    val isi = status.data
    val hasil = isi.orEmpty().filter {
        it.nama.contains(kueri.trim(), ignoreCase = true) ||
            it.jenis.contains(kueri.trim(), ignoreCase = true)
    }

    BingkaiTernak("Katalog ternak", keluar = keluar) { insets ->
        Box(Modifier.fillMaxSize().padding(insets), contentAlignment = Alignment.TopCenter) {
            LazyColumn(
                Modifier.widthIn(max = 660.dp).fillMaxWidth().padding(horizontal = 20.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                item {
                    Text("Halo, $username", Modifier.padding(top = 14.dp))
                }
                item {
                    Button(onClick = tambah) { Text("Tambah hewan") }
                }
                item {
                    OutlinedTextField(
                        value = kueri,
                        onValueChange = { kueri = it },
                        modifier = Modifier.fillMaxWidth(),
                        label = { Text("Cari nama atau jenis hewan") },
                        singleLine = true,
                    )
                }
                status.pesan?.let { pesan -> item { PesanGagal(pesan, muat) } }
                if (status.memuat) item { StatusMemuat() }
                if (!status.memuat && status.pesan == null && hasil.isEmpty()) {
                    item { Text(if (isi.isNullOrEmpty()) "Belum ada data hewan." else "Hewan tidak ditemukan.") }
                }
                items(hasil, key = { it.id }) { hewan ->
                    Card(onClick = { detail(hewan.id) }, modifier = Modifier.fillMaxWidth()) {
                        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text(hewan.nama, style = MaterialTheme.typography.titleLarge)
                            Text(hewan.jenis, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                Text(formatHarga(hewan.harga), style = MaterialTheme.typography.titleMedium)
                                Text(formatStatus(hewan.status))
                            }
                        }
                    }
                }
            }
        }
    }
}
