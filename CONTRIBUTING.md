# Contributing to PocketPCB

Thank you for your interest in improving PocketPCB.

## Before contributing

- Check existing issues and pull requests before starting duplicate work.
- For major changes, open an issue first to discuss the scope.
- Keep changes focused and explain the reason for each change.
- Do not commit APK/AAB files, keystores, signing properties, passwords, local SDK paths, or generated build directories.
- Do not include personal data in screenshots, logs or test files.

## Development

1. Fork the repository and create a focused branch.
2. Install dependencies with `npm ci`.
3. Build the Android debug application from `platforms/android` using `./gradlew assembleDebug`.
4. Test changes on a real Android device where possible.
5. Update documentation when behaviour, setup or compatibility changes.
6. Open a pull request describing the change, test steps and any known limitations.

## Pull request expectations

- Follow the existing project style.
- Include screenshots for meaningful UI changes.
- Mention any permission, storage, native bridge or dependency changes.
- Never add credentials or signing material.
- Be respectful and follow the [Code of Conduct](CODE_OF_CONDUCT.md).

By submitting a contribution, you agree that your contribution is provided under the repository's MIT license, unless you and the maintainer agree otherwise in writing.
