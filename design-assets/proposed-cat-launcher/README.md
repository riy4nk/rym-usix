# RYMUSIX — Perbandingan Gambar Lama dan Pengganti

Gambar sumber dan gambar pengganti ditampilkan langsung berdampingan di halaman ini. **Kiri = gambar lama dari aplikasi. Kanan = gambar pengganti.**

## 1. Launcher icon

| SUMBER — gambar lama | PENGGANTI — gambar baru |
|---|---|
| <img src="https://raw.githubusercontent.com/riy4nk/rym-usix/main/app/src/main/res/mipmap-xxxhdpi/ic_launcher.webp" width="240" alt="Launcher icon lama RYMUSIX"> | <img src="./preview/ic_launcher.webp" width="240" alt="Launcher icon pengganti sketsa kucing"> |

**Nama resource saat diterapkan:** `ic_launcher.webp`  
**Lokasi resource:** `app/src/main/res/mipmap-xxxhdpi/` (dan folder density launcher lainnya).  
**Catatan:** file preview kanan adalah gambar pengganti yang sama-sama dapat dilihat langsung di README. Saat integrasi, nama file dan lokasi resource akan mengikuti nama lama agar referensi aplikasi tetap cocok.

## 2. Aset lain

Pasangan gambar untuk logo utama, logo headphone, logo putih, small icon, dan home artwork akan ditambahkan di bawah dengan pola yang sama setelah gambar pengganti khusus untuk masing-masing aset tersedia. Tidak ada gambar launcher yang diduplikasi untuk menyamar sebagai pengganti aset lain.

## Status

- [x] Gambar lama launcher ditampilkan langsung dari branch `main`.
- [x] Gambar pengganti launcher disimpan di repository dan ditampilkan langsung di README.
- [ ] Siapkan pasangan pengganti untuk aset visual berikutnya.
- [ ] Setelah disetujui, salin pengganti ke path resource asli dengan nama file yang sama.

**Belum ada perubahan pada resource runtime aplikasi.**
