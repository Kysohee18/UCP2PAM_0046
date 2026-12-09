# DokumentasiPrompting_0046

**Mata kuliah:** PAM
**Kelas:** D
**NIM:** 0046
**Mulai pencatatan:** 8 Desember 2026
**Zona waktu:** WIB (Asia/Jakarta)
**Status:** Final untuk lampiran PAM

Dokumen ini merangkum prompt pengguna dan bantuan AI selama pembacaan ketentuan serta setup awal proyek TernakKU. Catatan dikumpulkan dalam Markdown terlebih dahulu, kemudian difinalisasi sebagai lampiran untuk pengumpulan melalui MyKlass. Waktu setiap prompt dicantumkan dalam WIB jika tersedia; waktu yang tidak tercatat tidak diperkirakan.

## Pedoman setup prompt awal

Prompt setup menggunakan konteks proyek, tujuan, batasan, dan bentuk hasil yang dibutuhkan. Persona AI dijaga umum sebagai asisten pengembangan; tidak ditambahkan jabatan, tingkat senioritas, atau pengalaman khusus yang tidak diperlukan. Panduan pengembangan universal dan ketentuan PAM menjadi acuan kerja.

## Catatan prompt

### 1. Membaca panduan pengembangan umum

**Waktu (WIB):** 8 Desember 2026, 08.50 WIB

**Prompt pengguna**

> oke sekarang baca ini

**Tujuan**

Memahami panduan pengembangan umum yang diberikan untuk menjadi konteks awal pengerjaan.

**Ringkasan bantuan AI**

Panduan awal merangkum alur kerja pengembangan teknologi secara umum. Dokumen sumber menyebut tanggung jawab Lead, Builder, dan QA; log ini merangkum prinsip kerjanya tanpa menyalin uraian persona yang panjang:

- Pahami brief, aturan repository, struktur proyek, dan perubahan yang sudah ada sebelum mulai.
- Rencanakan sesuai kebutuhan dan batasan proyek; pilih solusi sederhana yang cukup dan jaga ruang lingkup.
- Jalankan alur memahami kebutuhan, memeriksa sistem, merencanakan, mengimplementasikan, memverifikasi, lalu mendokumentasikan dan menyerahkan hasil.
- Gunakan bukti untuk keputusan dan laporan, jaga keamanan serta privasi, dan jangan mengklaim pemeriksaan yang belum dilakukan.
- Laporkan hasil, perubahan, pemeriksaan, keterbatasan, dan risiko yang masih ada.

### 2. Membaca ketentuan UCP 2 PAM

**Waktu (WIB):** 8 Desember 2026, 08.51 WIB

**Prompt pengguna**

> oke baca ini sekarang berikan listnya kepada saya saya tunggu

**Tujuan**

Mengidentifikasi fitur aplikasi, teknologi, struktur repository, ketentuan commit, tenggat, dan pengumpulan dari PDF UCP 2 PAM.

**Ringkasan bantuan AI**

AI merangkum aplikasi Kotlin yang terhubung ke REST API Node.js/Express dan MySQL, autentikasi JWT, dua tabel utama pengguna dan katalog, pemisahan branch Android/backend, batas minimum commit, serta kewajiban melampirkan prompt AI dalam dokumen Word melalui MyKlass.

### 3. Menentukan struktur pengerjaan dari contoh perkuliahan

**Waktu (WIB):** 8 Desember 2026, 11.46 WIB

**Prompt pengguna**

> oke sekarang berikan rincian untuk tahapan yang akan kerjakan? jelaskan kepada saya dan contoh untuk penugasan struktur penugasan terdapat di D:\KULIAH\semester-5\pam\mydatasiswa. itu adalah struktur yang diajarkan apakah ada mengerti? coba berikan pertanyaan jika belum jelas

**Tujuan**

Memetakan struktur aplikasi berdasarkan contoh proyek yang diajarkan pada perkuliahan.

**Ringkasan bantuan AI**

AI mengusulkan pemisahan lapisan model data, API service, repository, ViewModel, UI, navigasi, dan backend agar sejalan dengan pola contoh perkuliahan.

### 4. Menetapkan kepatuhan dan batas minimum commit

**Waktu (WIB):** 8 Desember 2026, 11.55 WIB

**Prompt pengguna**

> oke patuhi ketentuan ucp 2 pam. ingat say tidak ada toleransi jika ada kesalahan
> oke untuk jumlah commit itu hanya minimal jika lebih boleh saja

**Tujuan**

Menjadikan PDF PAM sebagai acuan dan memastikan jumlah commit tidak kurang dari batas minimum.

**Ringkasan bantuan AI**

AI mencatat bahwa ketentuan PAM harus diikuti, sementara jumlah commit boleh melebihi minimum yang ditentukan.

### 5. Menyepakati identitas proyek dan dokumentasi prompt

**Waktu (WIB):** 8 Desember 2026, 11.56-12.00 WIB

**Prompt pengguna**

> saya kelas D dan nim saya 0046 , repository belum ada, dan untuk dokumentasi prompt bagaimana?

**Tujuan**

Memberikan konteks kelas dan identitas tugas, serta menentukan cara mencatat penggunaan AI sebelum repository disiapkan.

**Ringkasan bantuan AI**

AI mencatat kelas D dan NIM 0046, menjelaskan bahwa repository belum tersedia, dan menyarankan dokumentasi prompt dicatat selama pengerjaan.

### 6. Memilih Markdown sebelum Word

**Waktu (WIB):** 8 Desember 2026, 12.02 WIB

**Prompt pengguna**

> oke sepertinya ke md dulu kita kumpulkan lalu pindah ke word setelah finalisasi

**Tujuan**

Mengumpulkan catatan prompt dalam Markdown terlebih dahulu, lalu menyiapkan dokumen Word setelah isi ditinjau.

**Ringkasan bantuan AI**

AI menyiapkan Markdown sebagai draf kerja yang dapat diperbarui dan difinalisasi sebelum konversi ke Word.

### 7. Menetapkan urutan kerja sebelum implementasi

**Waktu (WIB):** 8 Desember 2026, 12.04 WIB

**Prompt pengguna**

> oke sekarang berikan list pengerjaan anda sebelum anda melempar ke builder

**Tujuan**

Meminta rencana pengerjaan dan urutan persiapan sebelum implementasi.

**Ringkasan bantuan AI**

AI menyusun urutan persiapan repository, backend, struktur aplikasi Android, dan langkah pemeriksaan sesuai ketentuan tugas.

### 8. Mengambil dan menyiapkan backend sumber

**Waktu (WIB):** 8 Desember 2026, 12.11 WIB

**Prompt pengguna**

> lakukan pengambilan backend dan clone siapkan terlebih dahulu baru kita akan fokus ke tugas utamanya

**Tujuan**

Menyiapkan backend acuan terlebih dahulu sebelum berfokus pada implementasi aplikasi.

**Ringkasan bantuan AI**

AI meng-clone backend acuan, menyiapkan dependency, lalu memeriksa koneksi database lokal melalui endpoint kesehatan.

### 9. Menyiapkan repository untuk proyek

**Waktu (WIB):** 8 Desember 2026, 12.16 WIB

**Prompt pengguna**

> oke sekarang apakah sudah menghapus hubungan repo sebelunya, setelah itu kita akan lanjut setup awal seperti rencana awal kita

**Tujuan**

Memastikan clone sumber tidak lagi terhubung sebagai remote proyek, lalu melanjutkan setup repository baru.

**Ringkasan bantuan AI**

AI memisahkan repository kerja dari remote sumber dan menyiapkan struktur proyek agar pengerjaan berikutnya menggunakan repository tugas.

### 10. Menjalankan setup sesuai rencana

**Waktu (WIB):** 8 Desember 2026; jam tidak tersedia pada riwayat percakapan yang terbaca

**Prompt pengguna**

> `oke sekarang eksekusi gunakan sesuai plan kita. [$kaye-mode](C:\Users\LOQ\\.agents\skills\kaye-mode\SKILL.md)`

**Tujuan**

Memulai setup awal berdasarkan rencana kerja dan menggunakan alur kerja yang diminta.

**Ringkasan bantuan AI**

AI mengikuti alur setup proyek, mempertahankan struktur yang diajarkan, dan menyiapkan pemisahan implementasi Android serta backend.

### 11. Menyiapkan akun uji

**Waktu (WIB):** 8 Desember 2026, 12.34 dan 13.21 WIB

**Prompt pengguna**

> oke berikan satu akun untuk testing

> berikan akun test nya biar saya testing

**Tujuan**

Meminta akun uji untuk memeriksa alur login dan katalog.

**Ringkasan bantuan AI**

AI menyiapkan akun demo lokal dan memeriksa autentikasi serta akses katalog menggunakan sesi akun tersebut.

### 12. Memperbaiki form hewan dan meminta saran UI login

**Waktu (WIB):** 8 Desember 2026; jam tidak tersedia pada riwayat percakapan yang terbaca

**Prompt pengguna**

> ada perbaikan yang perlu kita lakukan, yaitu tolong untuk lampirkan sisi database; perbaiki database tidak ada ada batasan kan, konfigurasi database agar bisa menambahkan jenis hewan, kita akan ambil jika ada di table katalog hewan tambkan agar column ada jenis hewan dan itu terhubung di tambah hewan
> sisi ui: tolong perbaiki input untuk tanggal lahir gunakan date time picker dan untuk jenis hewan apakah bisa dibuat dropdown dan sudah ditentukan? coba berikan feedback saran nama jenis hewan yang akan disediakan apa saja?
> dan tolong berikan kepada saya untuk anda petakan saran ui untuk login agar masih menggunakn material 3

**Tujuan**

Meminta agar jenis hewan tersedia pada form, tanggal lahir memakai pemilih tanggal, serta meminta saran pilihan jenis dan rancangan login Material 3.

**Ringkasan bantuan AI**

AI memeriksa bahwa kolom `jenis` sudah tersedia sebagai teks. Form Tambah/Ubah Hewan dilengkapi dropdown jenis dan kalender Material 3. AI juga mengusulkan struktur layar login Material 3 dengan field email dan kata sandi, validasi, status proses, dan tombol Masuk.

### 13. Mencatat permintaan perbaikan form

**Waktu (WIB):** 8 Desember 2026, 14.34 WIB

**Prompt pengguna**

> oke catata kedalam dokumentasi prompt mulai perintah diatas tadi

**Tujuan**

Meminta agar prompt perbaikan form dan saran UI login dicatat pada log prompt.

**Ringkasan bantuan AI**

AI menambahkan permintaan dan ringkasan hasil ke draf Markdown untuk ditinjau sebelum Word disiapkan.

### 14. Menyesuaikan tombol login

**Waktu (WIB):** 8 Desember 2026; jam tidak tersedia pada riwayat percakapan yang terbaca

**Prompt pengguna**

> saya setuju dengan usul anda sekarang,untuk login sesuaikan dengan bentuk standar yaitu tata letak row untuk tombol masuk disesuaikan. kerjakan sekarang

**Tujuan**

Menerapkan tata letak tombol Masuk sesuai arahan dan pola UI Material 3.

**Ringkasan bantuan AI**

AI menyusun isi tombol menggunakan `Row`, dengan indikator proses saat login berlangsung dan label Masuk saat tombol siap digunakan.

### 15. Menguji perubahan login

**Waktu (WIB):** 8 Desember 2026; jam tidak tersedia pada riwayat percakapan yang terbaca

**Prompt pengguna**

> lakukan testing

**Tujuan**

Memeriksa build dan tampilan layar login pada emulator.

**Ringkasan bantuan AI**

Build debug berhasil dan layar login terbuka pada emulator. Pemeriksaan UI menemukan kolom email, kata sandi tersamarkan, dan tombol Masuk; pengujian tersebut belum mencakup autentikasi end-to-end.

### 16. Merancang dan menambahkan halaman daftar

**Waktu (WIB):** 8 Desember 2026, 15.04 WIB untuk prompt rancangan; jam follow-up tidak tersedia

**Prompt pengguna**

> oke sekarang ada tahapan yaitu pada halaman login ada dua pilihan yaitu ada login dan daftar yaitu section register coba berikan rancangan halaman register bagaimana?
> oke setuju, untuk halaman register tolong sesuaikan juga dengan standar halaman register seperti ada tutup password dan lainnya dan untuk arah design untuk tombol login dan daftar dibuat rounded sehingga menyesuaikan bentuk button yang saya mau

**Tujuan**

Menambahkan alur daftar dengan field yang diperlukan, kontrol tampil/sembunyikan kata sandi, dan tombol Masuk/Daftar rounded.

**Ringkasan bantuan AI**

AI menambahkan form username, email, kata sandi, dan konfirmasi kata sandi dengan validasi, kontrol tampil/sembunyikan sandi, serta tombol pilihan rounded. Build debug berhasil. Pemeriksaan yang dicatat mencakup kontrak API dan validasi sintetis; pendaftaran end-to-end dan aksesibilitas TalkBack belum diuji.


### 17. Menetapkan struktur folder dan lokasi Git

**Waktu (WIB):** 8 Desember 2026, 19.12 WIB

**Prompt pengguna**

> oke sekarang saya ingin menjelasakan untuk struktur folder repo yaitu akan seperti ini TUGAS -> android -> backend apakah anda mengerti?
> yes dan untuk git utama berada di tugas

**Tujuan**

Menetapkan folder Android dan backend di bawah root `TUGAS`, dengan repository Git berada di root tersebut.

**Ringkasan bantuan AI**

AI memahami struktur yang diminta dan menyiapkan repository tugas di root `TUGAS`.

### 18. Memastikan perubahan nama repository menjaga riwayat

**Waktu (WIB):** 8 Desember 2026, 19.44-19.48 WIB

**Prompt pengguna**

> oke berikan kepada saya jika rename seluruh folder repository apakah akan menghilangkan commit history?
> oke boleh tidak apa pastikan untuk tetap sesuai peraturan pam

**Tujuan**

Memahami dampak penggantian nama folder terhadap riwayat Git dan menjaga kepatuhan PAM.

**Ringkasan bantuan AI**

AI menjelaskan bahwa mengganti nama folder lokal tidak menghapus riwayat commit selama direktori `.git` tetap dipertahankan.

### 19. Menanyakan normalisasi database

**Waktu (WIB):** 9 Desember 2026, 22.59 WIB

**Prompt pengguna**

> oke sekarang untuk sekarang untuk database sudah di normalisasi dan sesuai peratruan kan?

**Tujuan**

Meminta pemeriksaan struktur database terhadap kebutuhan PAM dan prinsip normalisasi.

**Ringkasan bantuan AI**

AI membandingkan model Account dan Hewan, primary key, unique key, serta relasi foreign key dengan kebutuhan tabel pengguna dan katalog dalam PDF PAM. AI juga mencatat bahwa AccountId masih nullable pada model.

### 20. Memastikan kesiapan aplikasi dan lokasi backend lokal

**Waktu (WIB):** 9 Desember 2026, 23.18 WIB

**Prompt pengguna**

> oke untuk dokumentasi prompt ai itu sudah sesuai standarisasi untuk enterprise tidak? dan untuk aplikasi berarti sudah sesuai dengam peraturan?, dan untuk backend untuk lokal ditaruh dimana dan bagaimana cara menjalankannya

**Tujuan**

Meminta penilaian dokumen, kepatuhan aplikasi terhadap PAM, serta lokasi dan cara menjalankan backend lokal.

**Ringkasan bantuan AI**

AI membedakan format dokumentasi yang layak untuk tugas PAM dari kontrol dokumen enterprise, merangkum status branch aplikasi/backend, dan memberikan langkah menjalankan backend lokal dengan Laragon.

### 21. Menanyakan lokasi branch backend di GitHub

**Waktu (WIB):** 10 Desember 2026, 00.05 WIB

**Prompt pengguna**

> oke untu backend di push dimana ??

**Tujuan**

Memastikan branch GitHub yang menjadi lokasi backend yang telah dipush.

**Ringkasan bantuan AI**

AI menjelaskan bahwa backend berada pada branch `backend` di repository publik `UCP2PAM_0046`, di dalam folder `backend/`.




## Acuan PAM

Ketentuan UCP 2 PAM 2026, Bagian B, butir 4, meminta prompt AI dilampirkan dalam dokumen Word dan dikumpulkan melalui MyKlass.
