## HiFi v2.4.1

Maintenance release for F-Droid reproducible build compliance and translation cleanup.

### Changes
- **Reproducible Builds Without NDK:** Added `jniLibs.keepDebugSymbols += "**/*.so"` (`doNotStrip`) in `androidApp/build.gradle.kts` so Android release builds no longer depend on an installed NDK to match F-Droid reproducible builds.
- **Translation Link Cleanup:** Replaced remaining `HiFi.org` references across all localized string resources with `https://saferill.github.io/HiFi-web/`.

### Downloads
- **Android (FOSS, Universal):** `HiFi-foss-androidApp-universal-release.apk`
  Signed with the same release keystore as v2.4.0.
- **Windows (FOSS, Portable x64):** `HiFi-2.4.1-Windows-x64-Portable.zip`
  Extract and run directly, no installer required.

**Full Changelog:** https://github.com/saferill/HiFi/compare/v2.4.0...v2.4.1
