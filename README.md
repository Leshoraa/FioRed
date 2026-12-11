# FioRed OS — Custom LineageOS 16.0 for Xiaomi Redmi Note 2 (`hermes`)

Lightweight, fast, and modern monochrome custom ROM build based on **LineageOS 16.0 (Android 9.0 Pie)** for **Xiaomi Redmi Note 2 (`hermes`, MT6795)**.

## Highlights
- **Solid Monochrome UI (Zero Glassmorphism, Zero Outlines):**
  - **Lock Screen:** Bold 2-line stacked clock (`HH / mm`), solid rounded dark notification cards with zero outlines, custom monochrome mountain wallpaper (`1080×1920`).
  - **Notification Shade & Control Panel:** Date on top-left (`Fri, Dec 11`), clock centered, battery on top-right; 5 centered rounded-square quick toggles; 2-column horizontal pill QS tiles (solid white active, matte dark gray inactive); thick pill brightness slider; white-to-gray 3-dot page indicator; dark 2-column QS Edit customizer & bright monochrome QS Detail sub-panels.
  - **Power Menu with Fastboot:** Right-aligned concentric rounded card (`36dp` outer / `24dp` inner pills) with a direct solid white **Fastboot** button.
- **Performance & Memory Tuning (2 GB RAM):**
  - Automatic **1.0 GB LZ4 ZRAM** (4 compression streams) on boot via `init.spectrum.sh`.
  - Dalvik `heapstartsize=8m`, `dex2oat-threads=4`, `boot-dex2oat-threads=8`, `ro.lmk.*`, `bg_apps_limit=24`.
  - Default `0.5x` window/transition animation scale, `iostats=0`, `add_random=0`, `zen` I/O scheduler, responsive `interactive` CPU governor profile, and `FootejCamera2` removed.

## Repository Contents
- `local_manifests/hermes.xml` — Device, vendor, and kernel manifest for `hermes`.
- `patches/frameworks_base_fiored.patch` — All FioRed SystemUI, Fastboot Power Menu, and MT6795 `frameworks/base` changes.
- `patches/device_xiaomi_hermes_fiored.patch` — Performance props, Dalvik heap, ZRAM boot script, Spectrum Balance tuning, and updated `audio.h`/`MtkCameraParameters.h`.
- `patches/vendor_xiaomi_hermes_fiored.patch` — `fstab.mt6795` and `init.mt6795.rc` ZRAM/I/O tuning.
- `overlay/device_xiaomi_hermes/` — Monochrome `framework-res` colors/dimens and `SettingsProvider` `0.5x` animation overlay.
- `assets/default_wallpaper.png` — Default monochrome wallpaper (`1080×1920`).
- `apply_fiored.sh` — Helper script to apply all FioRed patches and overlays to a fresh LineageOS 16.0 tree.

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
   m -j6 bacon
   ```

## Prebuilt ROM
Download the flashable ROM ZIP from the [Releases](https://github.com/Leshoraa/FioRed/releases) tab (`v1.0`).
