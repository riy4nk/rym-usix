# rym-usix

**rym-usix (rymusix)** adalah proyek aplikasi pemutar musik Android yang dikembangkan dari basis source open-source Blazify. Branch `rymusix-v3` menjadi branch utama untuk modifikasi identitas dan pengembangan aplikasi rym-usix.

## Identitas proyek

| Identitas asal | Identitas rym-usix |
| --- | --- |
| Blazify | rymusix |
| Blaze | rym-usix |
| Rajendra7169 / Rajendra Pandey | riy4nk / Riyank Azis |
| `com.blazify.music` | `app.riynk.rymusix` |

Penerapan perubahan identitas pada source dilakukan di branch `rymusix-v3`. Penggantian package ID juga perlu diselaraskan dengan konfigurasi Gradle, namespace, manifest, serta konfigurasi build dan distribusi aplikasi.

## Branch dan alur kerja

| Branch | Fungsi |
| --- | --- |
| `main` | Dokumentasi proyek dan workflow impor |
| `rymusix-v3` | Source Blazify hasil impor dan target modifikasi menjadi rymusix |

Alur pengembangan:

1. Source diambil dari arsip ZIP upstream: [Blazify main.zip](https://github.com/rajendra7169/blazify/archive/refs/heads/main.zip).
2. GitHub Actions mengunduh dan mengekstrak arsip tersebut.
3. Source disinkronkan ke branch `rymusix-v3`.
4. Identitas Blazify/Blaze diganti menjadi rymusix/rym-usix sesuai tabel identitas.
5. Package ID `com.blazify.music` diarahkan menjadi `app.riynk.rymusix`.
6. Build, pengujian, dan penyesuaian fitur dilakukan pada branch `rymusix-v3`.
7. Perubahan yang sudah ditinjau dapat diajukan ke `main` melalui Pull Request.

## Menjalankan impor source

Workflow: [Import Blazify ZIP to rymusix branch](https://github.com/riy4nk/rym-usix/actions/workflows/import-blazify.yml).

- **Source ZIP:** `https://github.com/rajendra7169/blazify/archive/refs/heads/main.zip`
- **Target branch:** `rymusix-v3`

Workflow impor menyinkronkan source upstream ke branch target. Jalankan ulang workflow impor sebelum modifikasi lokal dianggap final, karena sinkronisasi dapat mengganti file pada branch target sesuai isi ZIP upstream.

## Website dan deep link

Website proyek diarahkan ke GitHub Pages pada repository ini:

- **URL:** https://riy4nk.github.io/rym-usix/
- **Sumber website:** folder `docs/` pada branch `rymusix-v3`
- **Deployment:** workflow [Deploy rymusix website](.github/workflows/deploy-pages.yml)
- **Deep link:** host `riy4nk.github.io` dengan path `/rym-usix/...`

Workflow deployment menyalin folder `docs/` dari branch source dan menerbitkannya melalui GitHub Pages. Aktifkan **Settings → Pages → Build and deployment → Source: GitHub Actions** pada repository sebelum deployment pertama. Workflow sudah disiapkan; eksekusi pertama terhenti karena Pages belum diaktifkan.

## Identitas commit workflow

Workflow mengatur identitas Git sebagai:

- **Nama:** `riy4nk`
- **Email:** `aryaagusti30@gmail.com`

Email harus diverifikasi pada akun GitHub agar commit dapat dikaitkan dengan profil. Pengaturan ini menetapkan metadata author dan committer, bukan tanda tangan kriptografis commit.

## Status modifikasi

- [x] Source Blazify diimpor ke `rymusix-v3`.
- [x] README source upstream tersedia pada branch hasil impor.
- [x] Rebranding nama aplikasi menjadi rymusix/rym-usix.
- [x] Migrasi package ID dan namespace ke `app.riynk.rymusix` pada source dan konfigurasi utama.
- [ ] Verifikasi build dan instalasi APK (belum lulus; dependency Hilt upstream gagal di-resolve pada runner).
- [ ] Tinjau hasil akhir dan integrasikan source yang siap ke `main`.

Status daftar ini adalah catatan alur kerja; item modifikasi hanya ditandai selesai setelah perubahan source dan hasil build diverifikasi.

## Sumber dan lisensi

Source dasar berasal dari [repository Blazify](https://github.com/rajendra7169/blazify) dan menggunakan lisensi **GNU General Public License v3.0 (GPL-3.0)**. Identitas rymusix merupakan identitas proyek turunan ini. Pemberitahuan hak cipta, atribusi kontributor upstream, file `LICENSE`, dan `NOTICE` tetap dipertahankan sesuai ketentuan lisensi.

- [Repository source upstream](https://github.com/rajendra7169/blazify)
- [GNU GPL v3.0](https://www.gnu.org/licenses/gpl-3.0.html)
