# NavaRang (نوارنگ) 🌈🔔

A kid-friendly, color-coded **2-Octave Glockenspiel (Bellz)** learning app for Android built with **Kotlin + Jetpack Compose**, tailored for the **Raha 2-Octave Bellz** color scheme (and customizable for international Boomwhacker colors).

## Features
- **Color-First Learning:** Kids follow bright color pills instead of sheet music notation.
- **Exact Raha 2-Octave Layout:** 15 graduated bars (C5–C7) with Blue=C, Purple=D, Red=E, Orange=F, Yellow=G, Light Green=A, Dark Green=B.
- **JSON-Driven Song Library:** Add new songs by dropping a JSON file into `app/src/main/assets/songs/` and registering it in `index.json`.
- **Interactive Practice & Demo Modes:** Listen with glowing bars, practice step-by-step with instant feedback, adjust speed (Slow / Normal / Fast), and earn stars.
- **Zero-Latency Offline Audio:** 15 synthesized glockenspiel WAV samples played via `SoundPool`.
- **Automated GitHub Actions CI:** Every push runs JSON validation tests and builds a downloadable `NavaRang-debug.apk`.

## Adding a New Song
1. Create `app/src/main/assets/songs/my_song.json` following the schema of `jingle_bells.json`.
2. Add `"my_song"` to `app/src/main/assets/songs/index.json`.
3. Push to GitHub — `SongJsonValidationTest` verifies your song automatically and builds a fresh APK.

## Building with GitHub Actions
Push to `main` and download **NavaRang-debug-apk** from the **Actions** tab, or push a version tag (`v1.0.0`) to publish a GitHub Release automatically.
