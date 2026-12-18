<h1 align="center">Work Profile</h1>

<p align="center">
  Isolate, freeze and control apps in an Android work profile.
</p>

<p align="center">
  <a href="https://github.com/DkWorkProfileApp/work-profile/releases/latest"><img alt="Latest release" src="https://img.shields.io/github/v/release/DkWorkProfileApp/work-profile?label=release&color=7c6cf2"></a>
  <a href="LICENSE"><img alt="License: GPL v3" src="https://img.shields.io/github/license/DkWorkProfileApp/work-profile?color=blue"></a>
  <img alt="Android 7.0+" src="https://img.shields.io/badge/Android-7.0%2B-3ddc84?logo=android&logoColor=white">
</p>

---

## About

**Work Profile** uses Android's built-in work profile feature to give you a separate, isolated space for apps. Apps inside it keep their own data, accounts and storage, and can be frozen so they don't run in the background until you need them.

It is a good fit for running a second copy of an app (for example, a second account of a social or messaging app), keeping work and personal apps apart, or stopping apps from waking up and tracking you in the background.

## Features

- **Isolation** – install or clone any app into the work profile, with its own data and accounts
- **Freeze apps** – stop apps inside the profile from running or being woken up when you aren't using them
- **Auto-freeze** – optionally freeze apps again after the screen is locked
- **Unfreeze-and-launch shortcuts** – home-screen shortcuts that unfreeze and open an app in one tap
- **Two copies of the same app** – run one copy in your main profile and one in the work profile
- **File Shuttle** – move files between the main and work profile
- **Cross-profile allowlist** – let selected apps (e.g. a keyboard) interact across profiles
- **Built-in updates** – the app checks this repository for new releases and installs them for you
- **Light, clean interface** with its own package id (`com.workprofile.app`), so it installs beside other work-profile apps

## Requirements

- Android 7.0 (API 24) or newer
- No root required
- Only one work profile can exist on a device. If another app (such as Shelter or a company MDM) already created one, remove it first in **Settings → Accounts / Users**.

## Install

1. Open the [latest release](https://github.com/DkWorkProfileApp/work-profile/releases/latest).
2. Download `WorkProfile-<version>.apk`.
3. Open the file on your phone and allow **Install unknown apps** for your browser or file manager when asked.
4. Launch **Work Profile** and follow the setup guide to create the work profile.

## Updates

- **In-app:** the app checks for a new release on launch. You can also check manually in **Settings → Check for updates**.
- **Obtainium (optional):** add `https://github.com/DkWorkProfileApp/work-profile` to [Obtainium](https://github.com/ImranR98/Obtainium) to get update notifications.

All releases are signed with the same key, so updates install over the existing app without losing data.

## Uninstall

Delete the work profile first in **Settings → Accounts** (or **Settings → Users**), then uninstall the app normally.

## Known limitations

- Work Profile is only as secure as the work profile implementation of your device's Android version. See [Google's work profile documentation](https://support.google.com/work/android/answer/6191949?hl=en).
- On some Realme / ColorOS builds, the **Personal** tab in system Settings can be slow while any work profile exists.
- Devices with Android's Advanced Protection mode enabled block installing apps from outside the Play Store.

## Reporting issues

Found a bug or have an idea? Please [open an issue](https://github.com/DkWorkProfileApp/work-profile/issues/new/choose). For security problems, see [SECURITY.md](SECURITY.md).

## Developer

Developed and maintained by **Deepak Yadav**.

## License & credits

Work Profile is free software, licensed under the [GNU General Public License v3.0](LICENSE).

It is based on [Shelter](https://gitea.angry.im/PeterCxy/Shelter) by **Peter Cai** and its contributors, also released under GPLv3. Many thanks to the Shelter project for the foundation this app is built on.
