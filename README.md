# PocketPCB

### Mobile PCB & Gerber Studio

PocketPCB is an Android-based PCB design environment for creating circuit board layouts, routing connections, and exporting fabrication files directly from a mobile device.

**Version:** 1.0.0  
**Package:** `com.pocketpcb.app`  
**Developer:** Soumen Roy  
**License:** MIT

[![Latest Release](https://img.shields.io/github/v/release/soumenroyunofficial-tech/PocketPCB?label=Download)](https://github.com/soumenroyunofficial-tech/PocketPCB/releases/latest)
[![License: MIT](https://img.shields.io/badge/License-MIT-blue.svg)](LICENSE)\n[![Android debug build](https://github.com/soumenroyunofficial-tech/PocketPCB/actions/workflows/android-debug.yml/badge.svg)](https://github.com/soumenroyunofficial-tech/PocketPCB/actions/workflows/android-debug.yml)

## Download

**[Download PocketPCB v1.0.0 APK](https://github.com/soumenroyunofficial-tech/PocketPCB/releases/download/v1.0.0/PocketPCB-v1.0-signed.apk)**

1. Download the APK to your Android device.
2. Open the downloaded file.
3. If Android asks, allow installation from that source.
4. Review the requested permissions and complete installation.

Only install APKs from this repository's official [Releases](https://github.com/soumenroyunofficial-tech/PocketPCB/releases) page. Android may display a warning because the APK is distributed outside Google Play.

## Screenshots

### PCB Editor
![PocketPCB PCB Editor](Screenshot_20261206_100311_PocketPCB.png)

### Component Footprint Library
![PocketPCB Component Footprint Library](Screenshot_20261206_100352_PocketPCB.png)

### Gerber & Drill Inspector
![PocketPCB Gerber Inspector](Screenshot_20261206_100402_PocketPCB.png)

### Projects & Import
![PocketPCB Projects and Import](Screenshot_20261206_100408_PocketPCB.png)

### PCB Export Center
![PocketPCB Export Center](Screenshot_20261206_100451_PocketPCB.png)

## Features

- Interactive PCB editor with grid-based placement
- Component library with 40 electronic footprints
- Two-layer PCB routing
- Top and bottom copper layers
- Vias and 45° / 90° routing
- Component, trace, and via selection
- Touch gestures, pinch zoom, and canvas panning
- Project import and export using JSON
- Local project storage
- Native Android project file storage
- PNG board export
- 1:1 black-and-white PCB etch masks
- Gerber RS-274X export
- Excellon drill file export
- Built-in Gerber Inspector
- Audio feedback and interactive interface

## Technology

- HTML5, CSS3 and JavaScript
- Canvas 2D and Web Audio API
- Apache Cordova 15.1.0
- Java Android bridge
- Gradle

## Repository layout

- `config.xml` — Cordova application configuration
- `package.json` / `package-lock.json` — Node dependencies and locked versions
- `platforms/android/` — Android platform project and native bridge
- `platforms/android/app/src/main/assets/www/` — packaged web application assets
- `Screenshot_*.png` — application screenshots
- `LICENSE` — PocketPCB MIT license
- `THIRD_PARTY_NOTICES.md` — third-party dependency license inventory

## Continuous integration\n\nGitHub Actions attempts an Android debug build for pushes to `main`, pull requests targeting `main`, and manual workflow runs. The workflow result is visible in the [Actions tab](https://github.com/soumenroyunofficial-tech/PocketPCB/actions).\n\n## Build from source

### Requirements

- Node.js and npm
- JDK 17
- Android SDK with the Android platform and Build Tools required by the checked-in Cordova Android project

Install the Node dependencies from the repository root:

```bash
npm ci
```

Build the Android debug APK:

```bash
cd platforms/android
./gradlew assembleDebug
```

The generated APK is:

```text
platforms/android/app/build/outputs/apk/debug/app-debug.apk
```

If needed, configure your local Android SDK path in `platforms/android/local.properties`. This file is machine-specific and must not be committed.

### Release signing

A release build must be signed with a private Android signing key. The keystore and signing properties are intentionally excluded from version control. Never upload signing keys, passwords, or private signing configuration to GitHub. See [GitHub's release page](https://github.com/soumenroyunofficial-tech/PocketPCB/releases) for the published APK.

## Compatibility and permissions

PocketPCB is distributed as an Android APK. The app is configured for landscape orientation. Android version compatibility depends on the minimum SDK configured by the checked-in Cordova Android project.

The current Android manifest requests storage-related permissions, including All files access. Grant permissions only if you understand why the app needs them. The permission model and Google Play policy requirements should be reviewed before any Play Store distribution.

## License

PocketPCB's original project code and documentation are released under the [MIT License](LICENSE), copyright © 2026 Soumen Roy.

Third-party components retain their own licenses. See [THIRD_PARTY_NOTICES.md](THIRD_PARTY_NOTICES.md). The MIT license for PocketPCB does not replace third-party license terms.

## Security

Please do not publish exploitable security issues in public issues. See [SECURITY.md](SECURITY.md) for responsible reporting guidance.

## Contributing

Bug reports, suggestions and code contributions are welcome. Please read [CONTRIBUTING.md](CONTRIBUTING.md) before opening a pull request and follow the [Code of Conduct](CODE_OF_CONDUCT.md).

## Disclaimer

PocketPCB is an independent personal software project. It is not affiliated with, endorsed by, or associated with any university, company, or organization.

## Developer

**Soumen Roy**  
Independent project developer  
India

---

Made with care for electronics design and mobile engineering.
