<div align="center">

# MiShortcut

### Quick Settings. Right at Your Fingertips.

**A lightweight floating quick-settings panel for Android TV.**

Developed by **Nihal Gour** · Version **v1.0**

[![Buy Me a Coffee](https://img.shields.io/badge/Buy%20me%20a%20coffee-support%20Nihal-yellow?logo=buymeacoffee&logoColor=white)](https://buymeacoffee.com/nihalgour)

</div>

---

## About

MiShortcut is an Android TV utility that provides shortcuts to frequently used television settings through a floating side panel.

The project was developed with Xiaomi Android TV in mind, with the goal of making Picture, Sound and Wi-Fi settings easier to reach using a TV remote.

> **Developer:** Nihal Gour  
> **Current version:** v1.0  
> **Package name:** `com.nihal.mipictureshortcut`

## Features

- **Floating Quick Settings panel** — a compact side panel for commonly used TV settings.
- **Display shortcut** — opens the Xiaomi Picture Settings activity on the tested device.
- **Sound shortcut** — provides a shortcut to the Xiaomi Sound Settings activity.
- **Wi-Fi shortcut** — provides a shortcut to Network Settings.
- **Remote-friendly navigation** — menu buttons are focusable for D-pad navigation.
- **First-launch welcome screen** — shows the app icon, developer name and version once after installation.
- **Video background preservation** — the Display settings launch has been tested with the playing video remaining visible behind the settings screen on the target TV.

Compatibility and background behaviour can vary with TV model, Android version and firmware. See [Requirements](#requirements).

## Requirements

- An Android TV device.
- A TV remote with D-pad navigation.
- Permission to **Display over other apps** (required for the floating panel).
- For ADB installation: a computer with Android Platform Tools and ADB access to the TV.

### Tested device

- **Device:** Xiaomi Mi TV 4A Horizon Edition 43-inch
- **Android version:** Android 9
- **Package:** `com.nihal.mipictureshortcut`

The project has been developed for and tested on the device above. Other Android TV devices may use different settings activities and may not support every shortcut.

## Installation

### Option 1 — Install the APK

1. Open the project's **Releases** page.
2. Download the latest `MiShortcut-v1.0.apk` release asset.
3. Transfer the APK to your Android TV, if needed.
4. Open the APK using a file manager or installer on the TV.
5. If Android asks, allow installation from that source.
6. Install and launch MiShortcut.
7. Grant **Display over other apps** permission when prompted.

Only download APKs from the official project repository and its Releases page.

### Option 2 — Installation using ADB

You can install MiShortcut from a computer connected to the same network as your TV.

#### 1. Prepare ADB

Install [Android SDK Platform Tools](https://developer.android.com/tools/releases/platform-tools) on your computer. Enable the appropriate ADB/network debugging option on your TV.

#### 2. Connect to the TV

Replace `TV_IP_ADDRESS` with your TV's IP address:

```bash
adb connect TV_IP_ADDRESS:5555
```

Accept the debugging authorisation prompt on the TV if one appears.

#### 3. Install MiShortcut

Run this command from the folder containing the APK:

```bash
adb install -r MiShortcut-v1.0.apk
```

The `-r` option reinstalls/updates the app while retaining its app data when Android permits.

#### 4. Verify the package

On Windows:

```powershell
adb shell pm list packages | findstr mipictureshortcut
```

On macOS or Linux:

```bash
adb shell pm list packages | grep mipictureshortcut
```

The expected package name is:

```text
com.nihal.mipictureshortcut
```

## Usage

1. Launch **MiShortcut** from the Android TV launcher.
2. On the first launch, the welcome screen displays the app branding, developer name and version.
3. Grant **Display over other apps** permission if requested.
4. The floating Quick Settings panel appears.
5. Use the TV remote's D-pad to move between options and press Select/OK to open one.

### Available shortcuts

| Menu item | Action |
|---|---|
| Display | Opens the Xiaomi Picture Settings activity on the tested TV |
| Sound | Opens the Xiaomi Sound Settings activity |
| Wi-Fi | Opens Network Settings |
| Back | Closes the menu |

## Quick Start

1. Download `MiShortcut-v1.0.apk` from **Releases**.
2. Install it on your Android TV.
3. Open MiShortcut.
4. Grant overlay permission.
5. Choose **Display**, **Sound** or **Wi-Fi** using your remote.

That's it — your settings shortcuts are ready.

## Special Features & Why It Was Made

### Why MiShortcut?

Reaching commonly used settings on a TV can involve navigating through several menus. MiShortcut was created to make those settings easier to access through a small floating panel.

### What makes it useful?

- Keeps frequently used settings within quick reach.
- Uses a floating panel rather than requiring users to navigate through the full settings hierarchy.
- Supports TV remote/D-pad focus navigation.
- Includes a one-time welcome screen for app identity and version information.
- On the tested Xiaomi TV, the Display shortcut preserves the playing video in the background.

The aim is simple: **make everyday Android TV settings quicker to reach.**

## Troubleshooting | FAQ

### The floating panel does not appear

Open Android settings, find MiShortcut's app permissions, and enable **Display over other apps**. Then reopen the app.

### The app asks for overlay permission again

Check that the permission was actually enabled. Menu availability and permission screens vary by Android TV firmware.

### A shortcut does not open the expected settings screen

Settings activity names differ between TV manufacturers and firmware versions. MiShortcut v1.0 targets the Xiaomi TV configuration listed under [Requirements](#requirements).

### The video background disappears in a settings screen

Background preservation depends on the TV firmware and the settings activity. It may not behave the same way on other devices or firmware versions.

### Can I use MiShortcut on another Android TV?

It may work, but compatibility has not been verified across all Android TV devices. Some shortcuts may need device-specific changes.

### Does MiShortcut need internet access?

An internet connection is not required for the core shortcuts after the APK has been installed.

### How do I update MiShortcut?

Download the newer APK from the official **Releases** page and install it over the existing app. Keep the same signing key for updates to install without uninstalling the previous version.

## Support the Developer

If MiShortcut is useful to you and you'd like to support its development, you can buy me a coffee:

<div align="center">

[![Buy Me a Coffee](https://img.shields.io/badge/☕_Buy_me_a_coffee-Nihal_Gour-FFDD00?style=for-the-badge&logo=buymeacoffee&logoColor=black)](https://buymeacoffee.com/nihalgour)

[buymeacoffee.com/nihalgour](https://buymeacoffee.com/nihalgour)

</div>

Thank you for your support!

## Contributing

MiShortcut is a developer-owned project. Contributions, suggestions and bug reports are welcome **only with the developer's prior approval**.

- Open an issue to discuss a bug or proposed improvement before submitting code.
- Do not submit copied, unlicensed or unauthorised material.
- Do not publish modified builds or forks of MiShortcut without written permission.
- A contribution does not transfer ownership of the project or its branding.

Please contact the developer before creating or distributing derivative work.

## Disclaimer

MiShortcut is an independent project. It is **not affiliated with, endorsed by, sponsored by or officially associated with Xiaomi, Google or Android**.

Android is a trademark of Google LLC. Xiaomi and Mi are trademarks of Xiaomi Corporation. All other third-party names and marks belong to their respective owners.

The app interacts with settings activities provided by the device's firmware. Availability and behaviour may change across devices, Android versions and firmware updates. Use the app at your own discretion. The developer does not guarantee compatibility with every Android TV device.

## Copyright & Permission

**Copyright © 2026 Nihal Gour. All rights reserved.**

Unless expressly stated otherwise, the MiShortcut source code, application branding, name, logo, graphics, documentation and other original project materials are proprietary to **Nihal Gour**.

**No permission is granted to copy, reproduce, modify, adapt, redistribute, republish, rebrand, sell, sublicense or create derivative works from this project or its original assets without prior written permission from the developer.**

- **Credit is required** when referring to or discussing the original project, but giving credit alone does **not** grant permission to copy, modify, redistribute or reuse it.
- Do not upload modified or repackaged versions as official MiShortcut releases.
- Do not claim authorship or ownership of this project or its original assets.
- Third-party components, if any, remain subject to their own licences and terms.

For permission or collaboration requests, contact the developer through the GitHub profile associated with this repository.

---

<div align="center">

**Made with ❤️ by Nihal Gour**

*MiShortcut · v1.0*

</div>
