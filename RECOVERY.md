# Recovery verification

Original APK SHA-256: `0fff95171e2d032200b8886d8df8959304e748d08323c54351784a3b7aa03b5d`

- All seven extracted asset/icon files verified byte-for-byte against APK.
- Original DEX class names, methods, manifest package/version/SDK values, storage names and WebView settings inspected.
- Recreated Gradle files, manifest, Java wrapper and approximate theme. No original signing key or installed game history included.
- style 0: CSP SHA-256 matches
- script 1: CSP SHA-256 matches; node --check passed
- script 2: CSP SHA-256 matches; node --check passed
- Android build and runtime tests not executed: SDK and Gradle unavailable; outbound download failed.
