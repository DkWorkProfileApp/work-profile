# Changelog

All notable changes to Work Profile are listed here. Release builds are available on the [Releases page](https://github.com/DkWorkProfileApp/work-profile/releases).

## 0.1.9

- Launcher icon disguise: Settings → Privacy → Launcher icon changes the home-screen name and icon to Calculator or Notes (or back to Work Profile).

## 0.1.8

- Two accounts in any app: every app in the Main tab now has a **Clone** button that adds a second, separate copy to the Work Profile.
- New tip card in the Main tab explaining how to get a third copy with Android's Private Space (Android 15 and later).

## 0.1.7

- New lavender shield app icon with adaptive icon support.

## 0.1.6

- Focus pause: long-press an app in the Work Profile tab → Pause (Focus). The app is suspended (greyed icon, notifications hidden) without being frozen; tap again to resume.
- Bug Report and Translate links in Settings now point to this project on GitHub.

## 0.1.5

- Professional README, security policy and issue templates.

## 0.1.4

- In-app updates: checks for a new release on launch and from Settings → Check for updates, then downloads and installs the signed APK.

## 0.1.3

- Developer credit and project links updated across the app.
- User-facing text renamed to Work Profile.

## 0.1.0 – 0.1.2

- First release of Work Profile, based on Shelter 1.9.1.
- New name and own package id (`com.workprofile.app`), so it installs beside Shelter.
- Light lavender theme.
- Signed release builds published automatically on GitHub Releases.

---

# Shelter history (upstream)

The entries below are from the original [Shelter](https://gitea.angry.im/PeterCxy/Shelter) project by Peter Cai.

1.9.1 (445)
===

- Hotfix crashes below Android 11.

1.9
===

- Updated targetSDK to 34 (Android 14) with compatibility fixes.
- More reliable delayed freezing using AlarmManager (thanks parmaster84).
- Support for cross-profile interactions allowlisting (e.g. for Gboard).
- Removed "Fake Camera" feature as it has not been supported since R.
- Version displayed within the app has now been changed to also reflect the exact Git commit when the app is built.
- File Shuttle no longer appends ".null" or ".bin" suffixes unnecessarily. This should make it work much better with file managers such as Material Files.
- File Shuttle now triggers media scanning much more robustly. Media files (pictures, videos, etc.) copied into the work profile should now show up much quicker in gallery apps.
- Added a fake NFC payment service to workaround a bug in Android that prevents payment apps inside the work profile from being used if none is present in the main profile.
- Fixed unintuitive colors of navigation icons under dark mode.

1.8
===

- Updated targetSDK to 33 (Android 13) with compatibility fixes.
- UI style revamp with Material You support on Android 12+.

1.7
===

- Revamped the initial setup process to include a full setup guide for better clarity and less confusion.
- Upgraded targetSDK to 31 (Android 12) with compatibility fixes.
- Upgraded dependencies.
- Translation updates thanks to our wonderful community.

1.6
===

- Start of in-repo changelogs
- Add support for Android 11 (c147377, 3852bd, and more) (__Note__: For now, File Shuttle is not available in the version on Google Play due to policy reasons, as they will not be allowing apps with All Files permission before 2021.)
- Shelter can no longer be installed to external storage (removable SD cards) (9a6777 by Camilio Alejo)
- Allow more browsable intents to be passed across work / main profile boundary (43444b by Camilio Alejo)
- A new shortcut to Documents UI is available in the three-dot menu of Shelter, because on Pixels the Google Files app may not be able to open File Shuttle correctly (a121ee)
- You can now choose to block or allow cross-profile contact access via a settings option (749ad1)
- Thanks to translators participating in our Weblate instance (https://weblate.typeblog.net), Shelter is now available in more languages. You can now contribute translations easier than ever by using the Weblate interface.
