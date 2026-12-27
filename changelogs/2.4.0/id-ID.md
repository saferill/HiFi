## HiFi v2.4.0

Pembaruan fitur dan perbaikan untuk Android dan Windows (build FOSS), termasuk seluruh perbaikan dari tinjauan jaringan F-Droid.

### Fitur Baru
- **Sumber Lirik Tambahan (`lrc.red` & NetEase):** Menambahkan `lrc.red` (TTML sinkron per kata/baris) dan NetEase (LRC) sebagai cadangan otomatis setelah `HiFi-lyrics` dan LRCLIB dengan pencocokan judul, artis, dan durasi.
- **Sleep Timer per Jumlah Lagu:** Menambahkan preset 3, 5, dan 10 lagu di menu Sleep Timer (Android & Windows) dengan fade-out halus di akhir lagu terakhir.
- **Notifikasi Sesi YouTube Berakhir:** Menampilkan dialog untuk masuk ulang jika cookie akun YouTube sudah kedaluwarsa, tidak lagi gagal diam-diam.

### Perbaikan Bug & Kebersihan F-Droid
- **Hapus Domain Mati `HiFi.org` & Worker RSS:** Menghapus `RssFeedNotifyWork` (`www.HiFi.org/rss.xml`) dan mengganti seluruh sisa tautan `HiFi.org` ke `https://saferill.github.io/HiFi-web/`.
- **Cek Update GitHub Default Mati:** Mematikan pengecekan update otomatis GitHub secara default agar ramah F-Droid (tetap dapat diaktifkan di Pengaturan atau dicek manual kapan saja).
- **Perhitungan Analytics Akurat:** Analytics kini hanya menghitung lagu yang benar-benar diputar (`HeardTrack`), tidak lagi menghitung lagu yang sekadar dilewati atau dipulihkan saat startup.
- **Perbaikan Antrean, Lirik & Desktop:** Membatalkan job antrean lama saat antrean baru dimulai, memperbaiki tampilan lirik aksara Hindi/Indic, serta memperbaiki backdrop Desktop pada jendela sempit.
