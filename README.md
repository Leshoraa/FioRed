# FioRed OS — Custom LineageOS 16.0 for Xiaomi Redmi Note 2 (`hermes`)

Lightweight, fast, and modern monochrome custom ROM based on **LineageOS 16.0 (Android 9.0 Pie)** for **Xiaomi Redmi Note 2 (`hermes`, MT6795)**, created and maintained by **Fioren (Leshoraa)**.

## Highlights
- **Solid Obsidian Monochrome UI (Zero Glassmorphism, Zero Outlines):**
  - **Lock Screen:** Bold 2-line stacked clock (`HH / mm`), solid rounded dark notification cards (`#1C1C1F`) with crisp white action contrast and zero outlines, custom monochrome mountain wallpaper (`1080×1920`).
  - **Notification Shade & Control Panel:** Date on top-left, clock centered, battery on top-right; 5 centered rounded-square quick toggles; 2-column horizontal pill QS tiles (solid white active, matte dark gray inactive) with full landscape support; Android 12-style thin-rail brightness slider with distinct ON/OFF auto-brightness icon; white-to-gray 3-dot page indicator; dark monochrome DND (`ZenModePanel`), QS Edit customizer, and QS Detail sub-panels.
  - **Slim Full-Capsule Volume Panel:** `54dp` obsidian capsule with dotted rail, `12dp` white pill slider, centered chevron, and right-edge-anchored GPU expand/collapse animation.
  - **Power Menu with Fastboot:** Right-aligned concentric rounded card (`36dp` outer / `24dp` inner pills) with a direct solid white **Fastboot** button.
  - **Custom FioRed OS Boot Animation:** Vector-rendered `1080×1920 @ 30fps` 3D gyro comet orbit animation with respectful **Based on LineageOS** emblem at the bottom.
- **Native Monochrome Launcher (`TrebuchetQuickStep`):**
  - Automatic uniform obsidian dark monochrome (`#18181B`) app icons with crisp silver-white glyphs across Home Screen, Dock, App Drawer, Folders, and Recents.
  - Matching dark obsidian `#18181B` App Drawer search pill.
- **Native Features & Hardware Savers:**
  - **Performance Mode QS Tile (`perf`):** 1-tap switching between **Balanced**, **Gaming**, and **Battery** profiles directly from the Control Panel.
  - **Physical Button Savers:** Native **Double-Tap to Sleep** (status bar & lock screen), **Long-Press Power for Torch** (screen off), and **3-Finger Swipe-Down Screenshot** (`PhoneWindowManager`).
- **Kernel, Performance & Battery Tuning (2 GB RAM):**
  - Native **Linux `getrandom(2)` syscall backport** to `kernel/xiaomi/hermes` (3.10.108) for modern Android apps (e.g., Facebook non-Lite).
  - **1.5 GB LZ4 ZRAM** (4 streams), LMK/VM tuning, `zen` I/O scheduler, balanced **Helio X10 1.95 GHz** `interactive` governor & idle-friendly HPS (`num_base_perf_serv=1`).
  - Native **Fast Deep Doze (6 min)** and disabled background Wi-Fi/BLE scan wakeups.

## Repository Contents
- `local_manifests/hermes.xml` — Device, vendor, and kernel manifest for `hermes`.
- `patches/frameworks_base_fiored.patch` — All FioRed SystemUI, Brightness/Volume UI, Performance Tile, 3-Finger Screenshot, Power Torch, Fastboot Power Menu, and MT6795 `frameworks/base` changes.
- `patches/packages_apps_Trebuchet_fiored.patch` — Uniform dark monochrome app icons and obsidian search bar in `TrebuchetQuickStep`.
- `patches/device_xiaomi_hermes_fiored.patch` — Performance props, Dalvik heap, 1.5 GB LZ4 ZRAM & idle-friendly `init.spectrum.sh`, `SettingsProvider` defaults, and `audio.h`/`MtkCameraParameters.h`.
- `patches/kernel_xiaomi_hermes_fiored.patch` — Native `sys_getrandom(2)` syscall backport for arm64 & arm compat.
- `patches/vendor_xiaomi_hermes_fiored.patch` — `fstab.mt6795` and `init.mt6795.rc` ZRAM/I/O tuning.
- `new_files/` — New FioRed OS source files (`PerformanceTile.java`, vector icons, drawables).
- `overlay/device_xiaomi_hermes/` — Monochrome `framework-res` colors/dimens and `SettingsProvider` defaults.
- `assets/` — Custom FioRed OS boot animation (`bootanimation.zip`) and default monochrome wallpaper.
- `apply_fiored.sh` — Helper script to apply all FioRed patches and overlays to a fresh LineageOS 16.0 tree.
- `CREDITS.md` — Full author & upstream open-source attribution.

## Rebuilding from Scratch
1. Initialize LineageOS 16.0 and copy `local_manifests/hermes.xml` into `.repo/local_manifests/`, then `repo sync`.
2. Run `bash device/xiaomi/hermes/patches/install.sh` (skipping `frameworks/base` if applying `frameworks_base_fiored.patch`, which already includes those patches).
3. Apply FioRed patches & overlays:
   ```bash
   ./apply_fiored.sh /path/to/lineage-16.0
   ```
4. Build:
   ```bash
   source build/envsetup.sh
   lunch lineage_hermes-userdebug
   m -j$(nproc) bacon
   ```

## Author & Credits
- **FioRed OS Author & Maintainer:** **Fioren (Leshoraa)** ([github.com/Leshoraa](https://github.com/Leshoraa))
- **Upstream Base & Original Contributors:** See [CREDITS.md](CREDITS.md) for full acknowledgments to **The LineageOS Project**, **The Android Open Source Project (AOSP)**, **Linux Kernel Contributors**, **Xiaomi Redmi Note 2 (`hermes`) maintainers**, and **ibilux** (Spectrum base).

## Prebuilt ROM
Download the flashable ROM ZIP from the [Releases](https://github.com/Leshoraa/FioRed/releases) tab.
