# PocketPCB

### Mobile PCB & Gerber Studio

PocketPCB is an Android-based PCB design environment for creating circuit board layouts, routing connections, and exporting fabrication files directly from a mobile device.

**Version:** 1.0.0  
**Package:** `com.pocketpcb.app`  
**Developer:** Soumen Roy  
**License:** MIT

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

- HTML5
- CSS3
- JavaScript
- Canvas 2D
- Web Audio API
- Apache Cordova
- Java for the Android native bridge
- Gradle

## Project structure

```text
PocketPCBApp/
├── www/
├── platforms/
│   └── android/
│       ├── app/
│       │   └── src/main/
│       │       ├── assets/www/
│       │       └── java/com/pocketpcb/app/
│       │           └── MainActivity.java
│       ├── CordovaLib/
│       └── gradle/
├── res/
├── config.xml
├── package.json
├── package-lock.json
├── README.md
└── LICENSE
```

## Build

### Requirements

- Node.js and npm
- Java JDK 17
- Android SDK
- Android SDK Build Tools
- Android platform tools

### Install dependencies

```bash
npm install
```

### Build the Android debug APK

The Android platform source is included in this repository.

```bash
cd platforms/android
./gradlew assembleDebug
```

The generated APK is located at:

```text
platforms/android/app/build/outputs/apk/debug/app-debug.apk
```

Configure your local Android SDK path in `local.properties` if required. Do not commit local SDK paths or signing credentials.

### Release builds

Release signing requires a private keystore and signing configuration. Never commit your keystore or passwords to the repository.

## Storage

PocketPCB uses browser-based project storage and a native Android bridge for saving and loading project files in device storage.

## License

This project is licensed under the MIT License. See [LICENSE](LICENSE).

## Disclaimer

PocketPCB is an independent personal software project. It is not affiliated with, endorsed by, or associated with any university, company, or organization.

## Developer

**Soumen Roy**  
Independent project developer  
India

---

Made with care for electronics design and mobile engineering.
