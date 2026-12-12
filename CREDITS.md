# Credits & Acknowledgments — FioRed OS

## FioRed OS Creator & Maintainer
- **Fioren (Leshoraa)** — [github.com/Leshoraa](https://github.com/Leshoraa)
  - FioRed OS Monochrome UI/UX design & native SystemUI implementation (Lock Screen, Control Panel, Android 12-style Brightness Slider, Slim Capsule Volume Panel, Fastboot Power Menu, Dark DND/QS Detail panels, Landscape QS layout)
  - Native Performance Mode QS Tile (`PerformanceTile`)
  - Native 3-Finger Swipe-Down Screenshot gesture & Power Torch / Double-Tap Sleep defaults
  - Native Uniform Obsidian Dark Monochrome App Icons & Dark Search Bar in `TrebuchetQuickStep`
  - Custom FioRed OS Boot Animation (`1080×1920 @ 30fps`)
  - Kernel 3.10 `getrandom(2)` syscall backport for `hermes`
  - 1.5 GB LZ4 ZRAM, Helio X10 idle/performance tuning, and Fast Deep Doze integration

## Original Upstream Projects & Contributors
FioRed OS stands on the shoulders of these open-source projects and original maintainers:

- **The LineageOS Project** — Base OS (**LineageOS 16.0**), Trebuchet launcher, LineageSettings gestures, and system foundations.
- **The Android Open Source Project (AOSP)** — Android 9.0 Pie (`PQ3A.190801.002`) core framework, SystemUI, and Services.
- **Linux Kernel Contributors** — Linux 3.10 kernel & upstream `getrandom(2)` implementation (Theodore Ts'o).
- **Xiaomi Redmi Note 2 (`hermes`) Device, Vendor & Kernel Maintainers** — Device tree, MT6795 Helio X10 kernel tree, and hardware bring-up patches.
- **ibilux** — Original Spectrum Kernel Manager initialization script (`init.spectrum.rc` / `init.spectrum.sh`) for `hermes`.
- **topjohnwu** — Magisk root & `magiskboot` tooling.
- **Mark Harman** — Open Camera (GPLv3).

All original copyright notices and licenses are preserved in every modified source file.
