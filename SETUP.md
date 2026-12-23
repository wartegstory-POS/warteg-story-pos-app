# Warteg Story POS — Mode Web GitHub Pages (update otomatis tanpa unduh patch)

Aplikasi di tablet = APK yang memuat web dari link GitHub Pages:
https://<username>.github.io/<nama-repo>/

## Sekali saja
1. Repo harus **Public**.
2. Settings > Pages > Build and deployment > Source: **GitHub Actions**.
3. Pastikan ada 2 robot di `.github/workflows/`: `pages.yml` (menerbitkan web) dan `release.yml` (membuat APK). Hapus `auto-patch.yml` jika masih ada.
4. Upload isi folder `www/` (index.html, sw.js, offline.html). Robot **Web Aplikasi (GitHub Pages)** jalan otomatis, tunggu hijau.
5. Buka link Pages di browser HP untuk memastikan aplikasi tampil.
6. Actions > **Build APK** > Run workflow > isi tag baru (contoh v1.0.5) > install APK dari Releases.

## Setiap ada update
Ubah `www/index.html` > Commit. Robot Pages menerbitkan ulang (±1 menit). Buka aplikasi: launcher mendeteksi versi baru dan memperbarui sendiri, lalu memuat ulang. Tidak perlu APK baru.

## Kapan perlu APK baru
Hanya jika mengubah icon, izin, atau capacitor.config.json.

## Catatan
- Jangan ubah tulisan `__WS_VER__` dan `__WS_REPO__` di index.html.
- Pembukaan pertama butuh internet. Setelahnya aplikasi tetap jalan offline dari cache.
- Data lokal terikat ke alamat aplikasi. Saat pindah dari mode lama, data lokal tidak ikut; sambungkan Cloud (Firebase) untuk mengembalikannya.
