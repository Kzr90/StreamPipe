# StreamPipe

[![Get it on Orion Store](https://raw.githubusercontent.com/RookieEnough/Orion-Store/main/assets/orion-badge.png)](https://rookieenough.github.io/Orion-Data/app/?id=streampipe)

StreamPipe is a free and open-source Android app for browsing and playing videos from YouTube, NicoNico and BiliBili. It is a modified version of PipePipe with a redesigned interface, a new name and a new icon.

> StreamPipe is an unofficial app. It is not affiliated with or endorsed by YouTube, Google, NicoNico, BiliBili, PipePipe or NewPipe.

## What changed from PipePipe

- Material 3 interface, built with Jetpack Compose
- Redesigned video page with a Subscribe button and compact actions
- New look for comments, live chat and video descriptions
- Grouped settings, cleaner side menu and new long-press menu
- Compact search bar and search filters
- New name, icon and package name (`com.streampipe.app`)
- No promotional pop-ups and no in-app update checker
- Debugging tools removed from the app

## Requirements

Android 7.0 or newer.

## Download

Get the latest APK from the [Releases](../../releases) page. Most modern phones need the `arm64-v8a` file.

## Build from source

You need JDK 25 and the Android SDK.

```bash
cd PipePipeClient
./gradlew assembleRelease -DskipFormatKtlint
```

Signing uses the environment variables `KEY_PATH`, `KEY_STORE_PASSWORD`, `KEY_ALIAS` and `KEY_PASSWORD`. No keys are stored in this repository.

## Credits

- [PipePipe](https://github.com/InfinityLoop1308/PipePipe) by InfinityLoop1308 and contributors
- [NewPipe](https://github.com/TeamNewPipe/NewPipe) by Team NewPipe and contributors

Modified by Kzr90 in 2026 and 2027.

## License

[GNU General Public License v3.0](LICENSE). This software comes without any warranty.
