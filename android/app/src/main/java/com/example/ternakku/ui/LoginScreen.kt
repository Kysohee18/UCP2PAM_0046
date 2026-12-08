package com.example.ternakku.ui

import android.util.Patterns
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import com.example.ternakku.viewmodel.StatusLogin

@Composable
fun LoginScreen(
    status: StatusLogin,
    masuk: (String, String) -> Unit,
    daftar: (String, String, String) -> Unit,
    bersihkanPesan: () -> Unit,
) {
    var halamanDaftar by rememberSaveable { mutableStateOf(false) }
    var username by rememberSaveable { mutableStateOf("") }
    var email by rememberSaveable { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var konfirmasi by remember { mutableStateOf("") }
    var passwordTerlihat by remember { mutableStateOf(false) }
    var konfirmasiTerlihat by remember { mutableStateOf(false) }
    var validasi by remember { mutableStateOf(false) }

    val usernameValid = username.trim().length >= 3 && username.trim().none { it.isWhitespace() }
    val emailValid = Patterns.EMAIL_ADDRESS.matcher(email.trim()).matches()
    val passwordValid = password.length >= 8
    val konfirmasiValid = konfirmasi == password && konfirmasi.isNotEmpty()

    fun pilihHalaman(daftarDipilih: Boolean) {
        if (status.memuat || halamanDaftar == daftarDipilih) return
        halamanDaftar = daftarDipilih
        validasi = false
        password = ""
        konfirmasi = ""
        passwordTerlihat = false
        konfirmasiTerlihat = false
        bersihkanPesan()
    }

    val submit = {
        if (!status.memuat) {
            validasi = true
            if (halamanDaftar) {
                if (usernameValid && emailValid && passwordValid && konfirmasiValid) {
                    daftar(username.trim(), email.trim(), password)
                }
            } else if (emailValid && password.isNotEmpty()) {
                masuk(email.trim(), password)
            }
        }
    }

    LaunchedEffect(status.pesanSukses) {
        if (status.pesanSukses != null) {
            halamanDaftar = false
            status.emailTerdaftar?.let { email = it }
            password = ""
            konfirmasi = ""
            passwordTerlihat = false
            konfirmasiTerlihat = false
            validasi = false
        }
    }

    BingkaiTernak("TernakKU") { padding ->
        KolomTernak(padding) {
            Text(if (halamanDaftar) "Buat akun" else "Selamat datang", style = MaterialTheme.typography.headlineMedium)
            Text(if (halamanDaftar) "Daftar untuk mulai mengelola katalog ternak." else "Masuk untuk mengelola katalog ternak.")

            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                if (!halamanDaftar) {
                    Button(onClick = { pilihHalaman(false) }, enabled = !status.memuat, modifier = Modifier.weight(1f).semantics { role = Role.RadioButton; selected = true }, shape = RoundedCornerShape(50)) { Text("Masuk") }
                } else {
                    OutlinedButton(onClick = { pilihHalaman(false) }, enabled = !status.memuat, modifier = Modifier.weight(1f).semantics { role = Role.RadioButton; selected = false }, shape = RoundedCornerShape(50)) { Text("Masuk") }
                }
                if (halamanDaftar) {
                    Button(onClick = { pilihHalaman(true) }, enabled = !status.memuat, modifier = Modifier.weight(1f).semantics { role = Role.RadioButton; selected = true }, shape = RoundedCornerShape(50)) { Text("Daftar") }
                } else {
                    OutlinedButton(onClick = { pilihHalaman(true) }, enabled = !status.memuat, modifier = Modifier.weight(1f).semantics { role = Role.RadioButton; selected = false }, shape = RoundedCornerShape(50)) { Text("Daftar") }
                }
            }

            if (halamanDaftar) {
                OutlinedTextField(
                    value = username,
                    onValueChange = { username = it },
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text("Username") },
                    supportingText = { Text(if (validasi && !usernameValid) "Minimal 3 karakter tanpa spasi." else "Minimal 3 karakter, tanpa spasi") },
                    isError = validasi && !usernameValid,
                    singleLine = true,
                    enabled = !status.memuat,
                    keyboardOptions = KeyboardOptions(capitalization = KeyboardCapitalization.None, imeAction = ImeAction.Next),
                )
            }
            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Email") },
                isError = validasi && !emailValid,
                supportingText = { if (validasi && !emailValid) Text("Masukkan email yang valid.") },
                singleLine = true,
                enabled = !status.memuat,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email, imeAction = ImeAction.Next),
            )
            KolomKataSandi(
                value = password,
                onValueChange = { password = it },
                label = "Kata sandi",
                terlihat = passwordTerlihat,
                ubahTerlihat = { passwordTerlihat = !passwordTerlihat },
                enabled = !status.memuat,
                isError = validasi && if (halamanDaftar) !passwordValid else password.isEmpty(),
                bantuan = if (validasi && halamanDaftar && !passwordValid) "Minimal 8 karakter." else if (validasi && !halamanDaftar && password.isEmpty()) "Masukkan kata sandi." else if (halamanDaftar) "Minimal 8 karakter" else null,
                imeAction = if (halamanDaftar) ImeAction.Next else ImeAction.Done,
                onDone = submit,
            )
            if (halamanDaftar) {
                KolomKataSandi(
                    value = konfirmasi,
                    onValueChange = { konfirmasi = it },
                    label = "Konfirmasi kata sandi",
                    terlihat = konfirmasiTerlihat,
                    ubahTerlihat = { konfirmasiTerlihat = !konfirmasiTerlihat },
                    enabled = !status.memuat,
                    isError = validasi && !konfirmasiValid,
                    bantuan = if (validasi && !konfirmasiValid) "Konfirmasi harus sama dengan kata sandi." else null,
                    imeAction = ImeAction.Done,
                    onDone = submit,
                )
            }
            status.pesan?.let { PesanGagal(it) }
            status.pesanSukses?.let { Text(it, color = MaterialTheme.colorScheme.primary) }
            Button(
                onClick = submit,
                enabled = !status.memuat,
                modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp),
                shape = RoundedCornerShape(50),
            ) {
                Row(horizontalArrangement = Arrangement.Center, verticalAlignment = Alignment.CenterVertically) {
                    if (status.memuat) {
                        CircularProgressIndicator(modifier = Modifier.size(18.dp), strokeWidth = 2.dp)
                        Text(if (halamanDaftar) "Mendaftarkan akun…" else "Memeriksa akun…", Modifier.padding(start = 10.dp))
                    } else {
                        Text(if (halamanDaftar) "Daftar" else "Masuk")
                    }
                }
            }
            if (halamanDaftar) {
                TextButton(onClick = { pilihHalaman(false) }, enabled = !status.memuat, modifier = Modifier.align(Alignment.CenterHorizontally)) {
                    Text("Sudah punya akun? Masuk")
                }
            }
        }
    }
}

@Composable
private fun KolomKataSandi(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    terlihat: Boolean,
    ubahTerlihat: () -> Unit,
    enabled: Boolean,
    isError: Boolean,
    bantuan: String?,
    imeAction: ImeAction,
    onDone: () -> Unit,
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        modifier = Modifier.fillMaxWidth(),
        label = { Text(label) },
        singleLine = true,
        enabled = enabled,
        isError = isError,
        supportingText = { if (bantuan != null) Text(bantuan) },
        visualTransformation = if (terlihat) VisualTransformation.None else PasswordVisualTransformation(),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password, imeAction = imeAction),
        keyboardActions = KeyboardActions(onDone = { onDone() }),
        trailingIcon = {
            val deskripsi = if (terlihat) "Sembunyikan $label" else "Tampilkan $label"
            IconButton(onClick = ubahTerlihat, enabled = enabled, modifier = Modifier.semantics { contentDescription = deskripsi }) {
                IkonMata(terlihat)
            }
        },
    )
}

@Composable
private fun IkonMata(terlihat: Boolean) {
    val warna = MaterialTheme.colorScheme.onSurfaceVariant
    Canvas(Modifier.size(24.dp)) {
        val w = size.width
        val h = size.height
        val mata = Path().apply {
            moveTo(w * .08f, h * .5f)
            quadraticTo(w * .5f, h * .02f, w * .92f, h * .5f)
            quadraticTo(w * .5f, h * .98f, w * .08f, h * .5f)
            close()
        }
        drawPath(mata, warna, style = Stroke(width = 2.dp.toPx()))
        drawCircle(warna, radius = w * .13f, style = Stroke(width = 2.dp.toPx()))
        if (!terlihat) drawLine(warna, Offset(w * .18f, h * .18f), Offset(w * .82f, h * .82f), strokeWidth = 2.dp.toPx())
    }
}
