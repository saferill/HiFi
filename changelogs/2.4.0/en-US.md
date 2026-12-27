## HiFi v2.4.0

Feature and cleanup release for Android and Windows (FOSS builds), including fixes requested during the F-Droid network review.

### What's New
- **More Synced Lyrics Sources (`lrc.red` & NetEase):** Added `lrc.red` (word/line-synced TTML) and NetEase (LRC) as automatic fallbacks after `HiFi-lyrics` and LRCLIB, using title/artist/duration matching so fewer songs end up without lyrics.
- **Sleep Timer by Song Count:** Added 3, 5, and 10 song presets in the Sleep Timer sheet on Android and Windows, fading out cleanly at the end of the final track.
- **YouTube Sign-In Expiry Notice:** HiFi now checks whether a saved YouTube session is still valid on launch and prompts you to sign in again if the cookie expired, instead of failing silently.

### Bug Fixes & F-Droid Review Cleanup
- **Removed Dead `HiFi.org` Domain & RSS Worker:** Deleted the leftover `RssFeedNotifyWork` background worker (`www.HiFi.org/rss.xml`) and replaced all remaining `HiFi.org` links in `YTItem.kt`, `DiscordRPC.kt`, `App.kt`, `DesktopDeepLinkHandler.kt`, `ListeningReceipt.kt`, `Cookies.jvm.kt`, and string resources with `https://saferill.github.io/HiFi-web/`.
- **Auto Update Check Off by Default:** Disabled automatic GitHub update checks by default to fit F-Droid guidelines (you can still enable it in Settings or run a manual check anytime).
- **Accurate Analytics Play Counts:** Added `HeardTrack` tracking (with unit tests) so Analytics only counts tracks that actually played, ignoring restored-at-startup or skipped items.
- **Queue Race-Condition Fix:** Cancelled in-flight queue/related fetch jobs when a new queue starts so old results do not leak into the new queue.
- **Indic Script Lyrics & Desktop Window Fixes:** Fixed broken character-by-character rendering for Devanagari and other complex Indic scripts in `LyricsView`, fixed silent empty emissions in `LyricsCanvasRepositoryImpl`, and fixed the Desktop narrow-window liquid-glass backdrop.

### Downloads
- **Android (FOSS, Universal):** `HiFi-foss-androidApp-universal-release.apk`
  Signed with the same release keystore as v2.3.2 and v2.3.3.
- **Windows (FOSS, Portable x64):** `HiFi-2.4.0-Windows-x64-Portable.zip`
  Extract and run directly, no installer required.

**Full Changelog:** https://github.com/saferill/HiFi/compare/v2.3.3...v2.4.0
