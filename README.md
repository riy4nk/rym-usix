# rym-usix

**rym-usix (rymusix)** adalah proyek aplikasi pemutar musik Android. Pengembangan versi baru dilakukan pada branch terpisah dengan menggunakan source project open-source [Blazify](https://github.com/rajendra7169/blazify) sebagai basis.

## Alur kerja pengembangan

1. Source Blazify diambil dari arsip ZIP resmi repository upstream.
2. GitHub Actions mengunduh dan mengekstrak ZIP.
3. Source diimpor ke branch `rymusix-v2`, bukan ke `main`.
4. Source akan dimodifikasi menjadi rymusix: identitas aplikasi, package ID, tampilan, fitur, konfigurasi build, dan versi.
5. Build dan pengujian dilakukan pada branch pengembangan.
6. Perubahan yang sudah ditinjau diajukan melalui Pull Request.

## Menjalankan impor source

Buka [workflow Import Blazify ZIP to rymusix branch](https://github.com/riy4nk/rym-usix/actions/workflows/import-blazify.yml), pilih **Run workflow**, lalu gunakan:

- **Blazify ZIP URL:** `https://github.com/rajendra7169/blazify/archive/refs/heads/main.zip`
- **Target branch:** `rymusix-v2`

Workflow mempertahankan folder `.github` milik repository ini dan README pengelola, sementara source, konfigurasi build, serta file lisensi upstream disalin ke branch target.

## Identitas commit workflow

Workflow mengatur identitas Git sebagai:
- **Nama:** `riy4nk`
- **Email:** `aryaagusti30@gmail.com`

Email perlu diverifikasi pada akun GitHub agar commit dapat dikaitkan dengan profil. Ini mengatur metadata author/committer, bukan tanda tangan kriptografis commit.

## Struktur branch

| Branch | Fungsi |
| --- | --- |
| `main` | Dokumentasi proyek dan workflow impor |
| `rymusix-v2` | Source hasil impor dan pengembangan versi baru |

## Sumber, atribusi, dan lisensi

Blazify dibuat oleh Rajendra Pandey dan didistribusikan di bawah **GNU General Public License v3.0 (GPL-3.0)**. Proyek ini merupakan pengembangan turunan yang menggunakan Blazify sebagai basis, bukan proyek yang mengklaim sebagai karya asli tanpa atribusi.

File `LICENSE`, `NOTICE`, serta pemberitahuan hak cipta upstream harus dipertahankan. Perubahan dan distribusi rymusix wajib mengikuti ketentuan GPL-3.0, termasuk penyediaan source code yang sesuai.

- [Repository upstream Blazify](https://github.com/rajendra7169/blazify)
- [Lisensi GPL-3.0](https://www.gnu.org/licenses/gpl-3.0.html)

## Status

Source belum diimpor ke branch `rymusix-v2`. Jalankan workflow di atas untuk memulai proses impor. Build, fitur, dan versi rymusix akan didokumentasikan setelah source berhasil diimpor dan diverifikasi.
