## HiFi v2.4.1

Rilis pemeliharaan untuk kesesuaian reproducible build F-Droid dan perapian terjemahan.

### Perubahan
- **Reproducible Build Tanpa NDK:** Menambahkan `jniLibs.keepDebugSymbols += "**/*.so"` (`doNotStrip`) di `androidApp/build.gradle.kts` agar build Android tidak lagi bergantung pada NDK untuk cocok dengan F-Droid.
- **Pembersihan Tautan Terjemahan:** Mengganti sisa referensi `HiFi.org` di seluruh file bahasa dengan `https://saferill.github.io/HiFi-web/`.
