#!/usr/bin/env bash
set -euo pipefail

if [ $# -lt 1 ]; then
    echo "Usage: $0 <path-to-lineage-16.0-root>"
    exit 1
fi

ROM_ROOT="$1"
SCRIPT_DIR="$(cd "$(dirname "$0")" && pwd)"

git -C "$ROM_ROOT/frameworks/base" apply "$SCRIPT_DIR/patches/frameworks_base_fiored.patch"
git -C "$ROM_ROOT/device/xiaomi/hermes" apply "$SCRIPT_DIR/patches/device_xiaomi_hermes_fiored.patch"
git -C "$ROM_ROOT/vendor/xiaomi/hermes" apply "$SCRIPT_DIR/patches/vendor_xiaomi_hermes_fiored.patch"
git -C "$ROM_ROOT/kernel/xiaomi/hermes" apply "$SCRIPT_DIR/patches/kernel_xiaomi_hermes_fiored.patch"

mkdir -p \
    "$ROM_ROOT/device/xiaomi/hermes/overlay/frameworks/base/core/res/res/values" \
    "$ROM_ROOT/device/xiaomi/hermes/overlay/frameworks/base/core/res/res/drawable-nodpi" \
    "$ROM_ROOT/device/xiaomi/hermes/overlay/frameworks/base/core/res/res/drawable-xxhdpi" \
    "$ROM_ROOT/device/xiaomi/hermes/overlay/frameworks/base/packages/SettingsProvider/res/values"

cp "$SCRIPT_DIR/overlay/device_xiaomi_hermes/framework_res_colors.xml" \
    "$ROM_ROOT/device/xiaomi/hermes/overlay/frameworks/base/core/res/res/values/colors.xml"
cp "$SCRIPT_DIR/overlay/device_xiaomi_hermes/framework_res_dimens.xml" \
    "$ROM_ROOT/device/xiaomi/hermes/overlay/frameworks/base/core/res/res/values/dimens.xml"
cp "$SCRIPT_DIR/overlay/device_xiaomi_hermes/settings_provider_defaults.xml" \
    "$ROM_ROOT/device/xiaomi/hermes/overlay/frameworks/base/packages/SettingsProvider/res/values/defaults.xml"
cp "$SCRIPT_DIR/assets/default_wallpaper.png" \
    "$ROM_ROOT/device/xiaomi/hermes/overlay/frameworks/base/core/res/res/drawable-nodpi/default_wallpaper.png"
cp "$SCRIPT_DIR/assets/default_wallpaper.png" \
    "$ROM_ROOT/device/xiaomi/hermes/overlay/frameworks/base/core/res/res/drawable-xxhdpi/default_wallpaper.png"

echo "FioRed patches and overlays applied cleanly!"
