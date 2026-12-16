# Shogun Scorekeeper — recovered v2.3

Recovered from the owner's `Shogun-Offline-v2.3.apk`. The HTML/CSS/JS, embedded fonts, font license and five app icons are byte-for-byte original. The three Java classes reconstruct the small original Android wrapper using its DEX method instructions. The manifest is reconstructed, and the app theme is approximated; original project metadata, comments, build scripts and signing key were not available. No private key is included.

## Android Studio
1. Extract this ZIP and open the `Shogun-Scorekeeper` directory in Android Studio.
2. Install Android SDK Platform 36 and use JDK 17 or Android Studio's compatible embedded JDK.
3. Select local Gradle 8.11.1 (install from https://gradle.org/releases/ if needed). The Gradle wrapper JAR and launch scripts are not included because they were unavailable in the recovery environment. If you have Gradle installed, run `gradle wrapper --gradle-version 8.11.1` from the project directory to generate them.
4. Sync Gradle, select `app`, then Run on an emulator or device.
5. CLI: `gradle assembleDebug` or `gradle bundleRelease`. GitHub Actions configuration is supplied, but has not been run.

## Compatibility and safety
- Package: `com.shogun.offlinejournal`; original version code 10, version name 2.3; min SDK 23; target SDK 36. Compile SDK is set to 36 for the reconstructed Gradle project (original APK reported 35).
- Native persistence: SharedPreferences `offline_series`, key `book`; JS bridge `ShogunDevice` (`read`, `write`, `root`). No network permission.
- Do not uninstall an installed copy with saved scores just to test this project. Debug signing differs from the original release signing; in-place installation requires the original matching certificate and a suitable version code. Release bundles need owner-controlled signing.
- APK does not include the user's installed match data. The original APK should be retained separately as a backup.
- Recovery checks are recorded in `RECOVERY.md`. No Android compilation, emulator run, signing verification, or device update has been performed in this environment.

## License

Original project code and documentation are available under the [MIT License](LICENSE). Third-party fonts, libraries and assets remain subject to their respective licenses and notices; the MIT license does not supersede those terms.
