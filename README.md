# Widgetify Patches

## A familiar app. A new look.
### Back on Android 16+.

An unofficial collection of optional patches for the beloved Widgetify web widget app. The main goal is to restore widget pinning and refresh on Android 16 and newer, with a refreshed Midnight Aurora interface and other optional improvements.

> Private validation build 1.0.0: RC2 compiled successfully on GitHub Actions and basic widget pinning, manual refresh and UI were demonstrated on Android 17. The final subtitle fix and scheduled-refresh behavior still require device acceptance. Compatibility is not guaranteed for every Android version or launcher.

## Why this project exists

Widgetify by BinarySmith is a much-loved app for turning selected parts of web pages into home-screen widgets. The last known original release, 1.9.28.10a, dates to June 2023. According to [AppBrain](https://www.appbrain.com/app/widgetify/com.binarysmith.webclipwidget.ad) and [Chrome-Stats](https://chrome-stats.com/d/com.binarysmith.webclipwidget.ad), it disappeared from Google Play in February 2025. Users upgrading to Android 16 have encountered compatibility problems.

In August 2025, BinarySmith announced a planned successor, Web Crop Widget, in the [Widgetify Support listing](https://play.google.com/store/apps/details?id=com.binarysmith.widgetifySupport). As of 17 December 2026, we have not found a confirmed public release of the successor. An earlier attempt by this project's maintainer to contact the original developer went unanswered. The reasons for the original app's removal and the current status of its development remain unknown.

Widgetify Patches is an independent effort to keep the familiar original app usable, not an official successor. Full credit for the original app goes to BinarySmith.

## Original app

The original Widgetify 1.9.28.10a is listed at [APKPure](https://apkpure.net/widgetify/com.binarysmith.webclipwidget.ad) (also [APKPure.com](https://apkpure.com/widgetify/com.binarysmith.webclipwidget.ad)). This is a third-party download source, not a distribution operated or verified by this project. Verify the file's provenance and version before patching. The [original Manual & FAQ](https://www.binarysmith.com/app/WebClipWidget/manual-en.html) remains available.

## Patches

| 01 General | Description | Default |
| --- | --- | --- |
| Android 16+ compatibility | Restores pinning and refresh, including scrolling widgets. | On |
| Clone package | Installs as a separate app with its own data. | Off |
| Modern Android compatibility | Optional migration to target SDK 35; verify background behavior on your device. | Off |
| Remove ads | Removes native ad banners and related lifecycle calls. | On |
| Secure WebView | Optional stricter WebView settings; some sites may stop working. | Off |

| 02 Appearance | Description | Default |
| --- | --- | --- |
| Enhanced widget appearance | Optional subtitle and widget appearance customization. | Off |
| Modern UI | Midnight Aurora styling, modern globe-and-scissors icon, refreshed dialogs and menus. | On |
| Start screen cleanup | Cleaner startup hub with updated help and download links. | On |

## Midnight Aurora — screenshots

Screenshots from the patched Widgetify clone running on Android 17.

| Start screen | Default Settings |
| :---: | :---: |
| <img src="docs/media/start-screen.jpg" width="300" alt="Widgetify start screen"> | <img src="docs/media/default-settings.jpg" width="300" alt="Midnight Aurora default settings"> |

| Widget menu | Global menu |
| :---: | :---: |
| <img src="docs/media/widget-menu.jpg" width="300" alt="Widget context menu"> | <img src="docs/media/global-menu.jpg" width="300" alt="Global menu"> |

## Installation (local validation build)

1. Obtain the original Widgetify **1.9.28.10a** XAPK (version code 2810, package `com.binarysmith.webclipwidget.ad`), not a modified APK. A third-party listing is [APKPure](https://apkpure.com/widgetify/com.binarysmith.webclipwidget.ad); verify provenance before installing.
2. Build this source using APK Builder or the included build scripts (JDK 21, Gradle 9.9.4). Import the generated `Widgetify-Patches-1.0.0.mpp` as a local source in [Morphe Manager](https://github.com/MorpheApp/morphe-manager).
3. Select the original input, choose the desired patches, build and install the result. For an isolated test, enable Clone package. A different package or signing certificate requires a separate installation; back up your existing sources first. Do not uninstall a working installation just to test the RC.
4. Create a disposable test widget, then verify pinning, resize, manual and scheduled refresh. The optional Modern Android compatibility patch is distinct from the core Android 16+ fix.

## Support and limitations

Only the specified original version is targeted. Other versions, launchers, Android builds and websites may behave differently. Battery management and website changes can affect widget updates. Secure WebView does not guarantee complete security. Do not share logs or widget exports that contain private URLs, tokens, scripts, headers or credentials. This project distributes patches and their source, not original or patched APKs.

## Build and verification

- `bash build.sh` (Linux/Termux) or `Build-WidgetifyPatches.ps1` (Windows).
- `python3 tools/verify_public_scope.py` verifies the eight production declarations and six modules.
- `for f in tools/test_*.sh; do bash "$f" || exit; done` runs the supplied JVM test doubles.
- See [device acceptance checklist](docs/DEVICE-ACCEPTANCE.md) and [release preparation](docs/RELEASE-PREPARATION.md).

## Credits and license

Original Widgetify by BinarySmith. Built with the Morphe patching ecosystem. Independent, unofficial project; no affiliation or endorsement is implied. The original patch code in this repository is licensed under [GPL-3.0-only](LICENSE). See [NOTICE](NOTICE) for upstream branding terms and credits. This license does not cover the original Widgetify APK, third-party services or their assets.
