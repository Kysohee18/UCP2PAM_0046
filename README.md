# TernakKU

UCP 2 PAM · kelas D · NIM 0046. Aplikasi katalog ternak menggunakan Kotlin, Jetpack Compose, MVVM, Navigation Compose, serta REST API Express dan MySQL.

## Menjalankan backend

1. Jalankan MySQL dan buat database `ternakku`. Gunakan akun MySQL lokal dengan izin `CREATE`, `SELECT`, `INSERT`, `UPDATE`, dan `DELETE` pada database tersebut. Sequelize akan membuat tabel `accounts` dan `hewans` saat backend terhubung.
2. Dari folder `backend`, salin `.env.example` menjadi `.env`. Isi `DB_USER`, `DB_PASSWORD` dan `JWT_SECRET` untuk lingkungan lokal. Contoh perintah untuk membuat JWT secret dari Node.js ialah `node -p "require('node:crypto').randomBytes(32).toString('hex')"`.
3. Jalankan `npm ci`, kemudian `npm start`. Buka `http://127.0.0.1:3000/health` dan pastikan status HTTP 200 serta `database` bernilai `Connected`.
4. Untuk database baru, daftarkan satu akun uji dari PowerShell dengan password uji yang kamu buat sendiri.

   ```powershell
   $account = @{
       username = 'demo0046'
       email = 'demo@example.test'
       password = Read-Host 'Password demo baru (minimal 8 karakter)' -MaskInput
   } | ConvertTo-Json
   Invoke-RestMethod -Method Post -Uri 'http://127.0.0.1:3000/api/v1/auth/register' `
       -ContentType 'application/json' -Body $account
   ```

### Troubleshooting server lokal

- Jalankan `npm start` atau `npm run serve` dari folder `backend`. Cek `http://127.0.0.1:3000/health`. HTTP 200 dengan `Connected` berarti API dan MySQL bisa menerima koneksi. Buka `http://127.0.0.1:3000/` untuk melihat alamat endpoint.
- Jika muncul `EADDRINUSE`, periksa proses yang memakai port 3000 dengan `Get-NetTCPConnection -LocalPort 3000 -State Listen`. Jika `/health` sehat, gunakan server yang sudah berjalan.
- Jika `/health` mengembalikan HTTP 503, cek apakah MySQL berjalan pada `DB_PORT` yang tertulis di `backend/.env`. Pada komputer yang menyiapkan akun demo lokal, data MySQL ada di `backend/.local-mysql/data` dan portnya `33469`. Jika MySQL uji sudah berhenti, buka PowerShell dari folder `backend` lalu jalankan perintah berikut di terminal terpisah.

  ```powershell
  $data = Join-Path (Get-Location).Path '.local-mysql\data'
  & 'C:\laragon\bin\mysql\mysql-8.0.30-winx64\bin\mysqld.exe' --no-defaults "--datadir=$data" --bind-address=127.0.0.1 --mysqlx=0 --port=33469
  ```

## Menjalankan Android

1. Buka folder `android/` di Android Studio dan sinkronkan Gradle.
2. Jalankan konfigurasi `app` pada Android Emulator. Build debug menggunakan `http://10.0.2.2:3000/api/v1/` untuk mengakses backend yang berjalan di komputer.
3. Di Windows, buka terminal di `android/` lalu jalankan `./gradlew.bat :app:assembleDebug`. APK debug akan berada di `android/app/build/outputs/apk/debug/`.

Untuk mengganti alamat API, tambahkan `-PternakApiUrl=https://alamat-api.example/api/v1/` pada perintah Gradle dari folder `android/`. Gunakan alamat HTTPS yang disediakan untuk build release.

Untuk perangkat fisik dengan USB debugging aktif, gunakan `adb devices` untuk menemukan serial, lalu `adb -s SERIAL_PERANGKAT reverse tcp:3000 tcp:3000`. Dari folder `android/`, buat APK debug dengan `./gradlew.bat :app:assembleDebug -PternakApiUrl=http://127.0.0.1:3000/api/v1/` dan pasang APK hasil build itu pada perangkat. Alamat default `10.0.2.2` hanya berlaku pada emulator Android.

Sesi disimpan di memori selama proses aplikasi aktif. Pengguna masuk kembali setelah aplikasi ditutup paksa atau token kedaluwarsa.

## Skenario demo

1. Login dengan akun uji dan buka katalog.
2. Tambahkan hewan, cari berdasarkan nama atau jenis, lalu buka detailnya.
3. Ubah harga atau status hewan, lalu kembali ke daftar dan cek hasilnya.
4. Hapus hewan melalui dialog konfirmasi, lalu logout.

## Pengumpulan

Repositori publik `UCP2PAM_0046` harus memiliki branch `main` untuk aplikasi Kotlin dengan minimal 15 commit dan branch `backend` untuk API dengan minimal 1 commit. Gunakan kode dari folder `backend` dan file `.env.example` saat menyiapkan branch API. Folder `.backend-upstream` adalah clone sumber untuk referensi lokal.

Catatan penggunaan AI dikumpulkan di `docs/dokumentasi-prompt.md` sebelum dipindahkan ke Word untuk MyKlass. Tenggat kelas D adalah 10 Desember 2026 pukul 21.00 WIB.

Backend berasal dari [repositori acuan UCP 2](https://github.com/PascalPPshaa/ternak-be) pada commit `bd82ae7`.
