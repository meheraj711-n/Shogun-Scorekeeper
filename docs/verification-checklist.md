# Release verification checklist

All items are pending unless independently verified and recorded with evidence.

- [ ] Install SDK 36, JDK 17 and Gradle 8.11.1 as documented.
- [ ] Run `gradle assembleDebug` and record output.
- [ ] Install debug APK on a fresh emulator; never uninstall a user's existing app.
- [ ] Launch offline and verify the scorekeeper interface renders.
- [ ] Create synthetic score records; verify persistence after restart.
- [ ] Check score editing and deletion where supported.
- [ ] Check rotation, back navigation and small-screen readability.
- [ ] Verify no network permission and review WebView bridge exposure.
- [ ] Verify content security policy hashes if embedded scripts or styles change.
- [ ] Review asset licences and repository-wide licensing.
- [ ] Verify release signing compatibility separately before any in-place upgrade.

Record device/API level, commit SHA, steps, expected and actual results, and unresolved failures. Do not publish an APK as verified until the relevant checks pass.
