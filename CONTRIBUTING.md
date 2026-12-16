# Contributing

Contributions that improve offline reliability, accessibility, documentation and reproducible builds are welcome. Open an issue describing the problem before substantial changes.

## Development
Follow the Android Studio setup in README.md. Use a separate branch and keep changes focused. Run `gradle assembleDebug` and report the result, SDK and device/emulator version. Do not claim tests passed unless executed.

## Safety
Use synthetic score records. Never upload personal match history, signing keys or credentials. Test on a fresh emulator rather than uninstalling a production installation. Preserve the package identity, offline storage compatibility and content security policy; explain any proposed changes to them.

## Pull requests
Describe the problem, solution, verification and any remaining limitations. Include screenshots for visual changes without personal data. Respect third-party asset licences. Repository-wide licensing is pending owner approval; clarify contribution licensing with the owner before submitting code.
