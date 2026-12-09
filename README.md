# TernakKU

UCP 2 PAM · kelas D · NIM 0046. Aplikasi katalog ternak menggunakan Kotlin, Jetpack Compose, MVVM, dan Navigation Compose.

## Menjalankan Android

1. Buka folder `android/` di Android Studio dan sinkronkan Gradle.
2. Jalankan konfigurasi `app` pada Android Emulator. Build debug menggunakan `http://10.0.2.2:3000/api/v1/` untuk mengakses backend yang berjalan di komputer.
3. Di Windows, buka terminal di `android/` lalu jalankan `./gradlew.bat :app:assembleDebug`. APK debug akan berada di `android/app/build/outputs/apk/debug/`.

Untuk menjalankan API, checkout branch `backend` dan ikuti README di branch tersebut. Untuk perangkat fisik dengan USB debugging aktif, jalankan `adb -s SERIAL_PERANGKAT reverse tcp:3000 tcp:3000`, lalu build dengan `-PternakApiUrl=http://127.0.0.1:3000/api/v1/`. Alamat default `10.0.2.2` hanya berlaku pada emulator Android.

Sesi disimpan di memori selama proses aplikasi aktif. Pengguna masuk kembali setelah aplikasi ditutup paksa atau token kedaluwarsa.

## Skenario demo

1. Login dengan akun uji dan buka katalog.
2. Tambahkan hewan, cari berdasarkan nama atau jenis, lalu buka detailnya.
3. Ubah harga atau status hewan, lalu kembali ke daftar dan cek hasilnya.
4. Hapus hewan melalui dialog konfirmasi, lalu logout.

## Pengumpulan

Repositori publik `UCP2PAM_0046` memiliki branch `main` untuk aplikasi Kotlin dan branch `backend` untuk REST API. Sesuai Ketentuan UCP 2 PAM 2026, lampirkan prompt AI dalam dokumen Word dan kumpulkan melalui MyKlass. File Markdown merupakan catatan kerja untuk menyiapkan lampiran Word. Tenggat kelas D adalah 10 Desember 2026 pukul 21.00 WIB.

