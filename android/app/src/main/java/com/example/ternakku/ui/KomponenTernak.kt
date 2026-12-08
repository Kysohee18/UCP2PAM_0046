package com.example.ternakku.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import java.text.NumberFormat
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BingkaiTernak(
    judul: String,
    kembali: (() -> Unit)? = null,
    keluar: (() -> Unit)? = null,
    content: @Composable (PaddingValues) -> Unit,
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(judul) },
                navigationIcon = {
                    if (kembali != null) TextButton(onClick = kembali) { Text("Kembali") }
                },
                actions = {
                    if (keluar != null) TextButton(onClick = keluar) { Text("Keluar") }
                },
            )
        },
        content = content,
    )
}

@Composable
fun KolomTernak(
    insets: PaddingValues,
    content: @Composable ColumnScope.() -> Unit,
) {
    Box(Modifier.fillMaxSize().padding(insets).imePadding(), contentAlignment = Alignment.TopCenter) {
        Column(
            Modifier.widthIn(max = 580.dp).fillMaxWidth()
                .verticalScroll(rememberScrollState()).padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
            content = content,
        )
    }
}

@Composable
fun PesanGagal(pesan: String, ulangi: (() -> Unit)? = null) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(pesan, color = MaterialTheme.colorScheme.error)
        if (ulangi != null) TextButton(onClick = ulangi) { Text("Coba lagi") }
    }
}

@Composable
fun StatusMemuat() {
    CircularProgressIndicator()
}

fun formatHarga(harga: Int): String = NumberFormat.getCurrencyInstance(Locale.forLanguageTag("id-ID"))
    .apply { maximumFractionDigits = 0 }
    .format(harga)

fun formatStatus(status: String?) = when (status) {
    "tersedia" -> "Tersedia"
    "terjual" -> "Terjual"
    null -> "Belum diisi"
    else -> status
}
