<p align="center">
  <img src="docs/logo.png" alt="AlyaMotion" width="144" height="144">
</p>

# AlyaMotion

<p align="center">
  <strong>Modern, light cyan &amp; white motion graphics, animation, and video editor — themed after Alya Mikhailovna Kujou, powered by Skia, C++20, and Rust.</strong>
</p>

<p align="center">
  <a href="https://github.com/NimzzAI/AlyaMotion/releases/latest"><img alt="Latest version" src="https://img.shields.io/github/v/release/NimzzAI/AlyaMotion?label=latest%20version&style=for-the-badge&color=0ea5e9"></a>
  <a href="https://github.com/NimzzAI/AlyaMotion/releases"><img alt="Downloads" src="https://img.shields.io/github/downloads/NimzzAI/AlyaMotion/total?label=downloads&style=for-the-badge&color=38bdf8"></a>
  <a href="LICENSE"><img alt="Licence: Apache-2.0" src="https://img.shields.io/badge/licence-Apache--2.0-1e3a5f?style=for-the-badge"></a>
  <a href="#requirements"><img alt="Android 8 and newer" src="https://img.shields.io/badge/Android-8%2B-0284c7?style=for-the-badge&logo=android&logoColor=white"></a>
  <a href="#rust-native-performance-core"><img alt="Rust JNI" src="https://img.shields.io/badge/Rust-JNI%20Core-0369a1?style=for-the-badge&logo=rust&logoColor=white"></a>
</p>

<p align="center">
  <a href="https://nimzzai.github.io/AlyaMotion/"><img alt="Download for your phone" src="https://img.shields.io/badge/Download-AlyaMotion-0ea5e9?style=for-the-badge"></a>
  <a href="https://nimzzai.github.io/AlyaMotion/guide.html"><img alt="Guide and docs" src="https://img.shields.io/badge/Guide-and%20docs-1e3a5f?style=for-the-badge"></a>
  <a href="https://nimzzai.github.io/AlyaMotion/effects/index.html"><img alt="All effects" src="https://img.shields.io/badge/All-effects-0284c7?style=for-the-badge"></a>
  <a href="https://github.com/NimzzAI/AlyaMotion/issues"><img alt="Report a bug" src="https://img.shields.io/badge/Issues-GitHub-1e3a5f?style=for-the-badge"></a>
  <a href="https://github.com/NimzzAI/AlyaMotion/releases"><img alt="All versions" src="https://img.shields.io/badge/All-versions-38bdf8?style=for-the-badge"></a>
</p>

<p align="center">
  <img src=".github/social-preview.png" alt="AlyaMotion Banner" width="760">
</p>

**AlyaMotion** is a completely rebranded, modernized, and performance-engineered open-source motion graphics, animation, and video editor for Android phones, tablets, Chromebooks, iPhone, iPad, Mac, Windows, and Linux. Everything runs locally on your device and works fully offline — no subscription, no account, and no advertising.

> **Upstream Attribution:** AlyaMotion is proudly based on [**AbsentMotion**](https://github.com/Comett1225/AbsentMotion) by the AbsentMotion authors under the Apache License 2.0. All original core engine architecture, copyright notices, and third-party licences are preserved transparently. AlyaMotion introduces a complete Alya Mikhailovna Kujou visual identity, a cohesive light cyan &amp; white UI/UX theme system, rebranded website &amp; assets, and a Rust native performance module (`rust/alyamotion-core`).

## What's New in AlyaMotion

- **Alya Mikhailovna Kujou Visual Identity:** Custom Alya-inspired launcher icons, splash/welcome artwork, empty-state visuals, tutorial art, and web banners crafted in a clean, minimal light cyan and white aesthetic.
- **Light Cyan &amp; White UI/UX System:** Centralized design tokens (`Palette.AlyaMotion`, `Palette.AlyaNight`, `Palette.AlyaFrost`) using soft sky blue, light cyan, pure white cards, and balanced slate-blue typography across every Android screen, system bar, and web page.
- **Rust Native Performance Core (`rust/alyamotion-core`):** Memory-safe, panic-guarded Rust JNI library (`libalyamotion_core.so`) accelerating CPU-intensive operations — median-cut ARGB color palette quantization, multi-level audio waveform peak LOD generation, and Hann-windowed radix-2 FFT spectral flux onset analysis — with automatic zero-risk Kotlin fallback on hosts without the native library.
- **100% Core Compatibility Preserved:** Retains full Alight Motion `.amproj`/XML import &amp; export, `.absproj` project compatibility, `.fla` Adobe Animate import, 251+ GPU effects, AI tools, 3D camera, and 26 languages.

## Core Capabilities

<details>
<summary><strong>Layers and a timeline</strong></summary>

Shapes, text, images, video, audio, freehand drawings, groups, reusable elements, 3D models, lights and null objects, with trimming, splitting, moving and stretching several clips at once, parenting, groups you can open and ungroup, clipping masks, label colours, bookmarks, slide-to-select and frame-accurate snapping.

</details>

<details>
<summary><strong>Keyframes with easing</strong></summary>

Any value (position, size, rotation, 3D tilt, skew, opacity, colour, shape and effect parameters) can be keyframed. Easing is a cubic Bezier, bounce, elastic, cyclic, random or stepped curve, edited with handles on a graph.

</details>

<details>
<summary><strong>251+ effects</strong></summary>

Colour, blur, distort, stylize, noise, keying, Move (Auto-Shake, Oscillate, Swing, Spin, Random Displacement, Random Jitter, Pulse, Echo, Offset, Move Along Path, true motion blur, Parenting Helper, Scale Assist), Repeat, 3D objects, Text animators, ASCII art, Copy Background, VHS, Datamosh, Glass, Displacement Map and many more, with animated previews and presets.

</details>

<details>
<summary><strong>Transitions, animations, shapes &amp; text</strong></summary>

One-tap transitions between clips, In / Out / Loop animations written as editable keyframes, Bone Dynamics, parametric shapes, animated vector masks (rotoscoping), SVG import, freehand drawing, color palette extraction (Rust-accelerated), and 50 built-in fonts plus Google Fonts.

</details>

<details>
<summary><strong>Video, 3D camera, audio &amp; AI tools</strong></summary>

Speed ramps, motion/face/object tracking, offline AI background removal, Split into layers, Smooth Slowmo, 3D camera with lights and per-piece depth sorting, audio FX rack, Beat Markers &amp; Beat Link, AI noise reduction, offline text-to-speech, and on-device Whisper auto captions in 31 languages.

</details>

<details>
<summary><strong>Export &amp; offline tools</strong></summary>

MP4, MOV, MKV or WebM video (H.264, HEVC, AV1, VP9, APV, ProRes), transparent WebM/MOV, audio-only (WAV, FLAC, M4A, OGG, MP3), animated GIF, image sequences, plus built-in Compress, Trim, Extract Audio, Make a GIF, and Video Downloader tools.

</details>

## Rust Native Performance Core

AlyaMotion integrates Rust via [`rust/alyamotion-core`](rust/alyamotion-core) compiled as `libalyamotion_core.so` for `arm64-v8a`, `armeabi-v7a`, and `x86_64` (aligned for 16 KB Android memory pages):

| Module | Rust Component | Kotlin Integration | Purpose |
| --- | --- | --- | --- |
| Color Quantization | `rust/alyamotion-core/src/palette.rs` | `Palettes.kt` via `AlyaNativeCore` | Fast median-cut ARGB image palette extraction |
| Audio Waveform LOD | `rust/alyamotion-core/src/waveform.rs` | `Waveform.kt` via `AlyaNativeCore` | Multi-level peak reduction (10ms bins, LOD16, LOD256) |
| Spectral Beat DSP | `rust/alyamotion-core/src/dsp.rs` | `Beats.kt` via `AlyaNativeCore` | Radix-2 FFT + Hann window + spectral magnitude kernel |
| Safe JNI Bridge | `rust/alyamotion-core/src/lib.rs` | `AlyaNativeCore.kt` | `catch_unwind`-protected FFI with pure-Kotlin fallback |

Build the Rust native libraries for Android with [`tools/build_rust.sh`](tools/build_rust.sh):

```sh
tools/build_rust.sh arm64-v8a
```

## Requirements

- **Android (Latest `foss` build):** Android 13 (API 33) or newer, `arm64-v8a` (or `x86_64` Chromebook), Vulkan 1.1 or OpenGL ES 3.0.
- **Android (Compatible `compat` / `compat32` build):** Android 8.0 (API 26) to Android 12 (`arm64-v8a`, `armeabi-v7a`, `x86_64`).
- **Desktop &amp; iOS:** macOS 11+, Windows 10/11 (x64), Linux (glibc 2.35+), iOS/iPadOS 17+.

## Building from Source

The codebase is organized by platform and shared components:
- `shared/` — Shared Kotlin &amp; Jetpack Compose UI, theme system, domain models, C++20/Skia rendering engine, effects, and 26-language string resources.
- `rust/alyamotion-core/` — Rust Cargo crate for native performance-critical DSP and image processing via JNI.
- `android/` — Android application (`applicationId = app.alyamotion`), flavors (`foss`, `compat`, `compat32`), and resources.
- `site/` — Static website &amp; in-app help documentation built via `tools/site_build.py`.
- `pc/`, `macos/`, `windows/`, `linux/`, `ios/` — Desktop and iOS targets.

See [`docs/BUILD.md`](docs/BUILD.md) for complete build instructions (including Skia, Rust/NDK, and Gradle setup).

## Original Source Attribution &amp; Credits

AlyaMotion is a derivative work based on **AbsentMotion**:

- **Original Project:** [AbsentMotion](https://github.com/Comett1225/AbsentMotion) by the AbsentMotion authors (Apache License 2.0).
- **AlyaMotion Modifications:** Rebranding, Alya Mikhailovna Kujou visual theme, light cyan &amp; white UI/UX redesign, website transformation, and Rust native performance integration by [NimzzAI](https://github.com/NimzzAI/AlyaMotion).
- **Character Theme Note:** Visual design is inspired by *Alya Mikhailovna Kujou* from *Alya Sometimes Hides Her Feelings in Russian (Roshidere)*; all character rights belong to their respective copyright holders (Sunsunsun / Momoco / Kadokawa). AlyaMotion does not claim ownership over copyrighted character IP.

### Preserved Upstream Credits

Thanks to the original AbsentMotion contributors and community projects:
- [TrueMotion](https://github.com/Mushroom65/TrueMotion) by Mushroom65 for feature ideas including Particles.
- [Absent Motion Pro](https://github.com/duplexspy/AbsentMotion-pro) by duplexspy for online font search ideas.
- [dexkaua](https://github.com/dexkaua/AbsentMotionteste/tree/codex/font-library-desktop) for desktop font library improvements.
- [krutkrutaya](https://github.com/krutkrutaya), [sanzydev](https://github.com/sanzydev), [Hada45](https://github.com/Hada45), and platinumcm for upstream features, fixes, and preview cache optimizations.

## Licence

AlyaMotion is released under the [Apache License 2.0](LICENSE). Based on AbsentMotion by the AbsentMotion authors (<https://github.com/Comett1225/AbsentMotion>). See [`NOTICE`](NOTICE) and [`THIRD_PARTY_NOTICES.md`](THIRD_PARTY_NOTICES.md) for full licence and third-party attributions.
