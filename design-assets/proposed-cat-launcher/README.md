# RYMUSIX — Review Aset Launcher Kucing

Dokumen ini hanya menampilkan perbandingan yang valid. Satu desain pengganti tidak boleh dipakai berulang untuk logo, ikon, ilustrasi, dan animasi yang memiliki fungsi berbeda.

## Launcher icon

| SEBELUM — launcher RYMUSIX | SESUDAH — sketsa kucing, master resolusi tinggi |
|---|---|
| <img src="https://raw.githubusercontent.com/riy4nk/rym-usix/main/app/src/main/res/mipmap-xxxhdpi/ic_launcher.webp" width="220" alt="Launcher lama"> | **Paket master baru sedang disiapkan untuk ditinjau.** Preview thumbnail lama dicabut karena hasil crop dan ketajamannya tidak memenuhi standar. |

## Hasil pemeriksaan sumber dan koreksi

- File sketsa sumber: 1619 × 971 px, RGBA.
- Area objek yang terlihat (alpha > 20) dipotong dari koordinat sumber agar ruang transparan kosong di kiri tidak mengecilkan karakter.
- Master launcher baru: PNG transparan 1024 × 1024 px.
- Adaptive foreground: PNG transparan 432 × 432 px, dengan margin aman.
- Density PNG dan WebP dibuat pada ukuran Android mdpi 48 px, hdpi 72 px, xhdpi 96 px, xxhdpi 144 px, dan xxxhdpi 192 px.
- PNG master dipertahankan sebagai sumber utama; file density adalah turunan ekspor, bukan master untuk diedit ulang.

## Status aset lainnya

| Aset | Status |
|---|---|
| Logo utama | Belum didesain ulang sebagai lockup/logo tersendiri |
| Logo headphone | Belum didesain ulang |
| Logo putih | Belum didesain ulang |
| Small icon | Belum didesain ulang untuk keterbacaan ukuran kecil |
| Home artwork dark/light | Perlu komposisi terpisah; jangan memakai ikon launcher yang diperbesar |
| Provider logos dan QR | Pertahankan identitas/fungsi aslinya |
| Monochrome icon | Mask alpha tersedia sebagai bahan awal; perlu pemeriksaan Android launcher |
| Splash animation | Belum dibuat; perlu animasi khusus |

## Aturan sebelum integrasi

1. Review master 1024 px terlebih dahulu.
2. Setujui crop, margin, dan komposisi.
3. Setelah disetujui, gunakan master itu untuk semua ekspor density; jangan edit tiap ukuran secara terpisah.
4. Jangan ganti runtime resources atau merge PR sebelum semua pasangan before/after disetujui.

**Status:** paket launcher hasil koreksi dibuat secara lokal, tetapi belum diterapkan ke resource runtime. Aset non-launcher belum dinyatakan selesai.
