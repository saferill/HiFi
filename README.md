<p align="center">
  <img src="assets/banner.png" alt="HiFi" width="100%"/>
</p>

<p align="center">
  <img src="assets/logo.png" alt="HiFi Logo" width="80"/>
</p>

<h1 align="center">HiFi</h1>

<p align="center">
  Open-source, ad-free music streaming client and player built with Compose Multiplatform.
</p>

<p align="center">
  <a href="https://f-droid.org/packages/com.hifi.music/"><img src="https://img.shields.io/f-droid/v/com.hifi.music?label=F-Droid&style=flat-square&color=1976D2" alt="F-Droid"/></a>
  <a href="https://github.com/saferill/HiFi/releases/latest"><img src="https://img.shields.io/github/v/release/saferill/HiFi?label=Release&style=flat-square&color=00D1FF" alt="Latest Release"/></a>
  <a href="https://saferill.github.io/HiFi-web/"><img src="https://img.shields.io/badge/Website-HiFi%20Web-0D9488?style=flat-square" alt="Official Website"/></a>
  <a href="LICENSE"><img src="https://img.shields.io/badge/License-GPL--3.0-blue.svg?style=flat-square" alt="License"/></a>
  <a href="https://kotlinlang.org"><img src="https://img.shields.io/badge/Kotlin-2.4-7F52FF.svg?style=flat-square&logo=kotlin&logoColor=white" alt="Kotlin"/></a>
  <a href="https://www.jetbrains.com/lp/compose-multiplatform/"><img src="https://img.shields.io/badge/Compose-Multiplatform-4285F4.svg?style=flat-square" alt="Compose Multiplatform"/></a>
  <a href="https://syafril.pages.dev"><img src="https://img.shields.io/badge/Developer-Syafril-black?style=flat-square" alt="Developer"/></a>
</p>

---

HiFi is a lightweight music player and streaming client for Android and Windows. It connects directly to public music streaming sources to provide an ad-free listening experience with synchronized lyrics, offline audio caching, and a 10-band equalizer.

## Downloads

Official builds are available on **[F-Droid](https://f-droid.org/packages/com.hifi.music/)** (reproducible build), **[Obtainium](https://apps.obtainium.imranr.dev/redirect?r=obtainium://add/https://github.com/saferill/HiFi)**, and GitHub [Releases](https://github.com/saferill/HiFi/releases/latest).

<p>
  <a href="https://f-droid.org/packages/com.hifi.music/">
    <img src="https://fdroid.gitlab.io/artwork/badge/get-it-on.png" alt="Get it on F-Droid" height="72"/>
  </a>
  <a href="https://apps.obtainium.imranr.dev/redirect?r=obtainium://add/https://github.com/saferill/HiFi">
    <img src="https://raw.githubusercontent.com/ImranR98/Obtainium/main/assets/graphics/badge_obtainium.png" alt="Get it on Obtainium" height="72"/>
  </a>
  <a href="https://github.com/saferill/HiFi/releases/latest">
    <img src="https://raw.githubusercontent.com/Kunzisoft/Github-badge/main/get-it-on-github.png" alt="Get it on GitHub" height="72"/>
  </a>
</p>

| OS | Package | Arch | Details |
| :--- | :--- | :--- | :--- |
| **Android (F-Droid)** | [`com.hifi.music`](https://f-droid.org/packages/com.hifi.music/) | Universal | Verified reproducible build on the official F-Droid catalog |
| **Android (FOSS)** | [`HiFi-foss-androidApp-universal-release.apk`](https://github.com/saferill/HiFi/releases/latest/download/HiFi-foss-androidApp-universal-release.apk) | Universal | Compatible with all Android devices (ARM64, ARMv7, x86_64) |
| **Windows (Installer)** | [`HiFi-2.4.1-Windows-x64-Setup.exe`](https://github.com/saferill/HiFi/releases/latest/download/HiFi-2.4.1-Windows-x64-Setup.exe) | x64 | Windows installer — includes Start Menu & Desktop shortcut options |

## Screenshots

<p align="center">
  <img src="assets/screenshots/1.png" alt="HiFi Screen 1" width="24%"/>
  <img src="assets/screenshots/2.png" alt="HiFi Screen 2" width="24%"/>
  <img src="assets/screenshots/3.png" alt="HiFi Screen 3" width="24%"/>
  <img src="assets/screenshots/4.png" alt="HiFi Screen 4" width="24%"/>
</p>

<p align="center">
  <img src="assets/screenshots/5.png" alt="HiFi Screen 5" width="24%"/>
  <img src="assets/screenshots/6.png" alt="HiFi Screen 6" width="24%"/>
  <img src="assets/screenshots/7.png" alt="HiFi Screen 7" width="24%"/>
</p>

## Overview of Features

### Core Audio & Streaming
- Ad-free playback backed by YouTube Music data endpoints.
- Persistent background playback service with Android media notifications.
- Local audio caching for offline playback.
- Hardware-accelerated audio pipeline via Google AndroidX Media3 (Android) and libmpv (Desktop).
- 10-band equalizer with bass boost and custom presets.
- Spotify Canvas video background integration.

### Lyrics & Metadata
- Real-time synchronized lyrics from LRCLIB, Spotify, and YouTube transcripts.
- Multi-language lyrics translation.
- SponsorBlock integration to automatically skip non-music segments.
- Return YouTube Dislike integration.

### Library & Integration
- Top Charts, Moods, Genres, and Podcast directories.
- Custom local playlists and YouTube Music account synchronization.
- Android Auto support with voice search and queue controls.
- Configurable sleep timer.

### Privacy
- No third-party telemetry, trackers, or advertising SDKs.
- Direct network requests between client and streaming servers.

## Tech Stack

- **Language**: Kotlin 2.4
- **UI**: Compose Multiplatform (Jetpack Compose / Material 3 Expressive)
- **Audio Engine**: AndroidX Media3 (Android) / libmpv (Desktop)
- **Persistence**: AndroidX Room (bundled SQLite) + DataStore
- **Networking**: Ktor Client, OkHttp
- **DI**: Koin
- **Packaging**: AGP (Android) / Inno Setup & WiX (Windows)

## Project Structure

```text
HiFi/
├── androidApp/       # Android application module & platform services (Media3)
├── desktopApp/       # Windows desktop application module & entry point
├── composeApp/       # Shared Compose Multiplatform UI, screens & ViewModels
├── core/
│   ├── data/         # Repository implementations, caching & network clients
│   ├── domain/       # Business logic, use cases & domain models
│   ├── database/     # AndroidX Room SQLite database & DAOs
│   └── service/      # Audio playback engines & streaming scrapers
└── scripts/          # Packaging & build scripts (Inno Setup)
```

## Building

### Prerequisites
- JDK 21+
- Android SDK (API 36)
- Inno Setup 6 (Windows packaging)

### Build APK
```bash
./gradlew :androidApp:assembleRelease
```
Output: `androidApp/build/outputs/apk/release/`

### Build Windows Portable (FOSS)
```bash
# Generate portable application directory
./gradlew :desktopApp:createDistributable -PisFullBuild=false --no-configuration-cache
```
Output: `desktopApp/build/compose/binaries/main/app/HiFi/`

## FAQ & Troubleshooting

<details>
<summary><b>Windows: "Windows protected your PC" during installation</b></summary>

Because HiFi is an independent open-source application and does not use an expensive commercial code-signing certificate, Windows SmartScreen may show a warning. Click **"More info"** and then select **"Run anyway"** to proceed with the installation.
</details>

<details>
<summary><b>Managing storage & cache size</b></summary>

HiFi caches streamed audio for responsive offline playback. You can customize the maximum cache limit or clear cached data at any time via **Settings > Storage & Cache**.
</details>

<details>
<summary><b>Updating HiFi</b></summary>

HiFi delivers updates directly via GitHub Releases. Navigate to **Settings > Check for update** to check and download new releases.
</details>

## Maintainer

**Syafril** — [syafril.pages.dev](https://syafril.pages.dev)  
Repository: [github.com/saferill/HiFi](https://github.com/saferill/HiFi)

## Support

If you find HiFi useful and want to support ongoing development (keeping it free, ad-free, and open-source):

<p>
  <a href="https://sociabuzz.com/saferill/tribe"><img src="https://img.shields.io/badge/Support%20on-SociaBuzz%20(Global%20%26%20ID)-76B900?style=for-the-badge" alt="Support on SociaBuzz"/></a>
  <a href="https://saweria.co/saferill"><img src="https://img.shields.io/badge/Support%20on-Saweria%20(Indonesia%20%2F%20QRIS)-F59E0B?style=for-the-badge" alt="Support on Saweria"/></a>
</p>

## Acknowledgements

HiFi is an open-source project based on and forked from [SimpMusic](https://github.com/maxrave-dev/SimpMusic) by [maxrave-dev](https://github.com/maxrave-dev), licensed under the GNU General Public License v3.0.

Special thanks to:
- [maxrave-dev](https://github.com/maxrave-dev) and all SimpMusic contributors for the foundational architecture and player features.
- The [Metrolist](https://github.com/MetrolistGroup) team for the Listen Together protocol and public relay service.
- The open-source libraries that make this project possible (viewable in-app via **Settings > Third-party libraries**).

## License

This project is licensed under the [GNU General Public License v3.0](LICENSE).
