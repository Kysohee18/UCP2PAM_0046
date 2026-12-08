# TernakKU backend API

REST API Node.js/Express untuk aplikasi Android TernakKU. Branch ini memakai MySQL dan Sequelize.

## Menjalankan lokal

1. Pastikan Node.js dan MySQL tersedia, lalu buat database `ternakku`.
2. Salin `.env.example` ke `.env`, kemudian isi kredensial database dan `JWT_SECRET`. Jangan commit file `.env`.
3. Dari direktori `backend/`, jalankan `npm ci` lalu `npm start`.
4. Periksa `http://127.0.0.1:3000/health`; layanan siap jika HTTP 200 dan database berstatus `Connected`.

## Endpoint

API berada di `/api/v1`. Daftar dan login tersedia di `/api/v1/auth/register` dan `/api/v1/auth/login`. Endpoint katalog hewan membutuhkan token Bearer dan setiap pengguna hanya dapat mengakses data miliknya.
