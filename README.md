# rym-usix

**rym-usix (rymusix)** adalah fork Android music player berbasis source open-source Blazify.

- Nama aplikasi: **rymusix**
- Identitas proyek: **rym-usix**
- Package / namespace: `app.riynk.rymusix`
- Pemelihara fork: **riy4nk (Riyank Azis)**

## Source dan atribusi

Source dasar berasal dari [Blazify](https://github.com/rajendra7169/blazify), karya Rajendra Pandey dan para kontributor upstream. Fork ini mempertahankan `LICENSE`, `NOTICE`, atribusi, serta pemberitahuan hak cipta upstream. Perubahan identitas fork tidak mengklaim kepemilikan atas karya asli.

## Build

Proyek menggunakan Gradle Wrapper. Periksa task dan flavor yang tersedia dengan `./gradlew tasks`. Package ID baru harus digunakan konsisten untuk build, provider authority, deep link, dan distribusi.

## Status

Rebranding otomatis menerapkan nama proyek, nama aplikasi, package path, namespace, application ID, serta identifier tekstual yang dapat dimigrasikan secara aman. Integrasi eksternal, signing, layanan updater, domain, dan distribusi masih harus diverifikasi sebelum rilis.

## Lisensi

GNU GPL-3.0. Lihat [LICENSE](LICENSE) dan [NOTICE](NOTICE). Atribusi upstream wajib tetap disertakan.

## Website rym-usix

Website proyek: https://riy4nk.github.io/rym-usix/

Folder `docs/` pada branch ini menjadi sumber website GitHub Pages. Deep link aplikasi menggunakan host `riy4nk.github.io` dan path proyek `/rym-usix/...`. Deployment otomatis disiapkan melalui workflow pada branch `main`; aktifkan GitHub Pages dengan source **GitHub Actions** pada Settings → Pages.
