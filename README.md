# RYM Usix (rymusix)

**RYM Usix** adalah fork Android open-source untuk pemutar musik rymusix, dengan identitas proyek, pemeliharaan, dan catatan rilis tersendiri.

- **Nama aplikasi:** rymusix
- **Repository:** `riy4nk/rym-usix`
- **Package / namespace:** `app.riynk.rymusix`
- **Pemelihara:** [riy4nk](https://github.com/riy4nk)
- **Website:** [riy4nk.github.io/rym-usix](https://riy4nk.github.io/rym-usix/)
- **Versi source saat ini:** `1.1.0`

## Unduhan

Unduh APK stable terbaru dari halaman [GitHub Releases](https://github.com/riy4nk/rym-usix/releases/latest).

Build FOSS adalah pilihan standar untuk instalasi langsung. Build GMS disediakan untuk fitur yang membutuhkan Google Cast. Saat memperbarui aplikasi yang sudah terpasang, gunakan APK dengan varian yang sesuai dan tanda tangan rilis yang sama.

## Fitur utama

- Pemutaran musik dan pengelolaan koleksi.
- Lirik dan tampilan lirik yang tersinkronisasi.
- Kustomisasi tema, tampilan pemutar, dan equalizer.
- Listen Together untuk mendengarkan dan menyinkronkan pemutaran bersama.
- Integrasi Last.fm dan Discord.
- Pemeriksaan pembaruan dari halaman GitHub Releases pada build yang mendukung updater.
- Catatan perubahan versi yang disertakan di dalam aplikasi.

## Listen Together

RYM Usix menyediakan **The Meowery** sebagai server default dan **Blazify** sebagai server opsional yang dapat dipilih:

| Server | Alamat WebSocket | Status |
| --- | --- | --- |
| The Meowery | `wss://metroserverx.meowery.eu/ws` | Default |
| Blazify | `wss://blazify-together.onrender.com/ws` | Opsional |

Ketersediaan fitur, latensi, dan sinkronisasi bergantung pada kondisi serta kebijakan server pihak ketiga. Source backend RYM Usix tersedia di [riy4nk/metroserver](https://github.com/riy4nk/metroserver); keberadaan source atau image container tidak berarti server publik selalu aktif.

## Build dari source

Persyaratan dasar:

- Android 8.0 (API 26) atau lebih baru untuk menjalankan aplikasi.
- JDK 21 untuk membangun dari source.
- Android SDK yang dapat menyediakan platform compile SDK 37.
- Git dan koneksi internet untuk mengambil dependensi Gradle.

Clone repository, lalu jalankan dari direktori project:

```bash
git clone https://github.com/riy4nk/rym-usix.git
cd rym-usix
./gradlew assembleFossDebug
```

APK debug FOSS dihasilkan di:

```
app/build/outputs/apk/foss/debug/app-foss-debug.apk
```

Build release memerlukan konfigurasi signing yang konsisten. Jangan mengganti keystore release ketika menerbitkan pembaruan untuk pengguna yang sudah memasang APK release sebelumnya.

## Versi dan rilis

Versi aplikasi ditentukan di `app/build.gradle.kts`:

- `versionName` adalah versi yang ditampilkan kepada pengguna.
- `versionCode` adalah angka internal Android dan harus selalu dinaikkan.

Updater membaca tag GitHub Release, misalnya `v1.1.0`. Tag rilis harus lebih tinggi daripada versi yang sedang terpasang agar aplikasi menawarkan pembaruan.

## Source dan atribusi

RYM Usix merupakan fork dari proyek open-source upstream. Pemberitahuan hak cipta, atribusi kontributor, dan ketentuan lisensi sumber asli tetap dipertahankan sesuai GPL-3.0. Perubahan identitas fork tidak mengklaim kepemilikan atas karya upstream.

Repository pendukung:

- [rym-usixExtractor](https://github.com/riy4nk/rym-usixExtractor) — library extractor yang digunakan aplikasi.
- [metroserver](https://github.com/riy4nk/metroserver) — source backend Rust untuk Listen Together.

## Lisensi

Source aplikasi menggunakan **GNU GPL-3.0**. Lihat [LICENSE](LICENSE) dan [NOTICE](NOTICE) untuk ketentuan serta atribusi upstream.

Font **Plus Jakarta Sans** digunakan di antarmuka aplikasi dan didistribusikan di bawah SIL Open Font License 1.1. Salinan lisensinya tersedia di [PLUS_JAKARTA_SANS_OFL.txt](PLUS_JAKARTA_SANS_OFL.txt).
