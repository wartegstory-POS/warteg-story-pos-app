# Warteg Story POS — APK + Update OTA lewat GitHub

## Isi kit
- `www/index.html`  → aplikasi POS (file inilah yang kamu edit untuk update)
- `.github/workflows/release.yml` → robot GitHub yang membangun APK + patch otomatis
- `android-res/` → icon Warteg Story (sudah semua ukuran, adaptif + bulat)
- `ci/debug.keystore` → tanda tangan APK tetap (JANGAN dihapus, supaya APK baru bisa menimpa APK lama)
- `package.json`, `capacitor.config.json` → konfigurasi (updater mode manual / autoUpdate=false)

## Langkah sekali saja
1. Buat repository GitHub **public** (mis. `warteg-story-pos`).
2. Upload SEMUA isi folder kit ini ke repo (termasuk folder `.github`, yang tersembunyi di sebagian file manager).
   Cara gampang: install GitHub Desktop, atau `git init && git add . && git commit -m "awal" && git push`.
3. Buat rilis pertama: GitHub → *Releases* → *Draft a new release* → Tag `v1.0.1` → *Publish*.
   (atau `git tag v1.0.1 && git push origin v1.0.1`)
4. Buka tab **Actions**, tunggu ±5–10 menit sampai hijau. Di halaman Release akan muncul 2 file:
   - `warteg-story-pos.apk`  → install di HP/tablet kasir (sekali saja)
   - `warteg-story-pos-patch.zip` → dipakai tombol Update di launcher
5. Alamat repo terisi otomatis di launcher (tidak perlu diketik).

## Setiap ada update (otomatis, tanpa install ulang)
1. Edit `www/index.html` di GitHub (ikon pensil) atau push dari komputer ke branch `main`, lalu **Commit**.
2. Robot `Patch OTA otomatis` (tab Actions, ±1 menit) membuat versi baru sendiri (v1.0.2, v1.0.3, dst) dan menerbitkan Release berisi `warteg-story-pos-patch.zip`. Kamu tidak perlu membuat tag.
3. HP/tablet kasir: buka aplikasi. Di layar awal (launcher) aplikasi memeriksa GitHub, lalu **memasang update otomatis** dan memuat ulang. Kalau pilihan "Pasang update otomatis" dimatikan, muncul tombol **PASANG UPDATE vX**.

Penting: jangan ganti tulisan `__WS_VER__` dan `__WS_REPO__` di `www/index.html`. Itu diisi otomatis oleh robot.

## Kapan perlu APK baru?
Hanya kalau mengubah hal native: icon, izin, plugin, atau `capacitor.config.json`. Caranya: Releases > Draft a new release > tag dengan nomor BERIKUTNYA yang lebih besar dari versi terakhir (mis. terakhir v1.0.7, pakai v1.0.8 atau v1.1.0) > Publish. Robot `Build APK + Patch OTA` membuat APK baru di Release itu.

## Catatan penting
- Update lewat tombol hanya mengubah isi web (HTML/JS/CSS). Perubahan icon, izin, atau plugin native butuh APK baru dari Release.
- APK lama dari sumber lain tandatangannya berbeda: harus di-uninstall dulu sebelum memasang APK ini, dan data lokal ikut hilang. Backup/sambungkan Cloud dulu.
- Setelah itu, APK dari rilis berikutnya bisa langsung menimpa tanpa uninstall (tanda tangan sama), data aman.
- Nomor versi harus naik terus, karena launcher membandingkan versi Release terbaru dengan versi terpasang. Robot patch menghitungnya otomatis; untuk tag APK manual pakai nomor yang lebih besar dari semua tag sebelumnya.
- Pastikan HP kasir punya internet saat membuka aplikasi. Tanpa internet, aplikasi tetap jalan dengan versi terakhir yang terpasang.
- Kalau update terlihat gagal, cek tab Actions di GitHub (harus hijau) dan pastikan di Release ada file `warteg-story-pos-patch.zip`.
