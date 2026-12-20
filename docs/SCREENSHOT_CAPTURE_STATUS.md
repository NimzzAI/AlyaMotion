# Status Capture Screenshot & Aset Gambar AlyaMotion

Dokumen ini mencatat status aktual aset gambar pada folder `phoneScreenshots`, `site/assets/img`, dan `shared/assets/help/assets/img` sesuai prinsip integritas aset: **desain preview/mockup dipisahkan dengan tegas dari capture aplikasi berjalan**.

## 1. Status `fastlane/metadata/android/en-US/images/phoneScreenshots/`

Keempat file berikut telah diperbarui dari UI lama **AbsentMotion** (tema gelap/oranye) menjadi **desain preview/mockup AlyaMotion** (tema terang Light Cyan & Pure White terinspirasi Alya Mikhailovna Kujou, resolusi 1080×2400 PNG). Karena lingkungan ini tidak memiliki Android SDK/emulator untuk menjalankan APK, keempatnya **bukan hasil capture live APK** dan tetap ditandai **`MOCKUP_PREVIEW — PENDING_ACTUAL_CAPTURE`** hingga diganti dengan capture aktual dari perangkat/emulator:

| File | Status | Resolusi | Catatan |
|---|---|---|---|
| `fastlane/metadata/android/en-US/images/phoneScreenshots/1.png` | `MOCKUP_PREVIEW` | 1080×2400 PNG | Mockup editor AlyaMotion dengan preview karakter Alya, timeline cyan, keyframe diamond, FAB `+` |
| `fastlane/metadata/android/en-US/images/phoneScreenshots/2.png` | `MOCKUP_PREVIEW` | 1080×2400 PNG | Mockup panel efek **Light Glow** dengan slider cyan |
| `fastlane/metadata/android/en-US/images/phoneScreenshots/3.png` | `MOCKUP_PREVIEW` | 1080×2400 PNG | Mockup editor bentuk geometris **Shapes Showcase** bernuansa cyan/putih |
| `fastlane/metadata/android/en-US/images/phoneScreenshots/4.png` | `MOCKUP_PREVIEW` | 1080×2400 PNG | Mockup editor tipografi **Text Typography** menampilkan **AlyaMotion** |

## 2. Status `site/assets/img/` & `shared/assets/help/assets/img/` (76 Aset Panduan)

Kedua direktori ini disinkronkan identik (4 file PNG baru + 72 file WebP lama):

### A. Sudah Diperbarui ke Desain Preview AlyaMotion (`.png`, 720×1600)

Empat halaman panduan utama yang paling terlihat telah diganti dengan **desain preview/mockup AlyaMotion** (Light Cyan & Pure White, badge nomor bernuansa Sky Blue `#0284C7`, menampilkan **AlyaMotion**, **Theme: AlyaMotion**, dan **Language: Bahasa Indonesia**), dan seluruh referensi di `site/pages/`, `site/data/help-translations/`, dan `shared/assets/help/` telah dialihkan dari `.webp` ke `.png`. File `.webp` lamanya telah dihapus:

- `home-screen.png` (callout 1–7, cocok dengan `site/pages/home.md`)
- `settings-drawer.png` (callout 1–3, cocok dengan `site/pages/settings.md`)
- `settings-editor.png` (callout 1–5, cocok dengan `site/pages/settings.md`)
- `editor.png` (callout 1–4, cocok dengan `site/pages/editor.md`)

Status keempatnya: **`MOCKUP_PREVIEW — PENDING_ACTUAL_CAPTURE`**.

### B. Masih Menunggu Capture Aktual (`.webp`, 72 File)

- `export-screen.webp` (generasi mockup otomatis tertahan oleh batas kuota HTTP 429 pada `image-generator`, sehingga file lama dipertahankan utuh agar tidak ada missing asset atau gambar kosong)
- 71 gambar panduan sub-panel lainnya di `site/assets/img/` dan `shared/assets/help/assets/img/`

Status: **`PENDING_ACTUAL_CAPTURE`**. Skrip `tools/help_shots.py` sudah diperbarui agar menggunakan aksen Light Cyan AlyaMotion (`#38BDF8`) dan mengenali tautan `.png` maupun `.webp`.

## 3. Aset Visual Non-Capture yang Sudah Diperbarui ke Identitas AlyaMotion

Seluruh aset branding, ikon, banner, ilustrasi welcome/empty-state, dan gambar tutorial berikut sudah diperbarui ke tema **Alya Mikhailovna Kujou (Light Cyan & White)**:

- `docs/logo.png` (512×512)
- `fastlane/metadata/android/en-US/images/icon.png` (512×512)
- `fastlane/metadata/android/en-US/images/featureGraphic.png` (1024×500)
- `.github/social-preview.png` (1280×640)
- `site/assets/logo.png` (192×192), `icon-192.png` (192×192), `apple-touch-icon.png` (180×180), `favicon.ico` (16/32/48), `og.png` (1200×630), `alya-hero.png` (1200×675)
- `shared/assets/branding/alya_logo.png` (256×256), `alya_welcome.png` (512×512), `alya_banner.png` (960×540)
- `shared/assets/tutorial/picture.jpg` (1024×1024), `picture2.jpg` (1024×1024)
- `linux/AlyaMotion.png` (512×512), `windows/AlyaMotion.ico` (multi-size 16–256)

> Catatan: `macos/AlyaMotion.icns` belum di-rebuild karena format `.icns` memerlukan `iconutil` di macOS. `shared/assets/presets/placeholders/*.webp` masih menunggu konversi WebP (`cwebp`) di lingkungan desktop/CI.

## 4. Cara Mengambil Capture Aktual

Setelah membangun dan memasang APK AlyaMotion (`app.alyamotion`) pada perangkat Android atau emulator (resolusi 1080×2400):

```sh
AM_PACKAGE=app.alyamotion python3 tools/help_shots.py
```

Untuk mengambil 4 screenshot toko aktual (`phoneScreenshots/1.png`–`4.png`), buka proyek contoh AlyaMotion dengan tema default Light Cyan & White lalu gunakan `tools/shot.sh` atau `adb exec-out screencap -p`.
