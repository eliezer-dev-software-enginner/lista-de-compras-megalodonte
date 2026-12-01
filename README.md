# Lista de Compras

Megalodonte Android shopping list sample built with native Megalodonte
components. It targets Android 15 (API 35).

## Behavior

- Add items, mark or unmark them by displayed number, and remove them.
- The list is stored on the device with Android `SharedPreferences`.
- If saved data cannot be read, the app offers a reset action.

The screen is implemented in Java with Megalodonte components rendered by the
Android bridge.

## Build and run

This project requires JDK 17, Android SDK Platform 35, and local checkouts of the
Megalodonte Android framework and its required libraries as configured in
[`settings.gradle.kts`](settings.gradle.kts).

From the project root:

```sh
./gradlew :app:assembleDebug :app:lintDebug :app:check
```

The debug APK is generated at `app/build/outputs/apk/debug/app-debug.apk`.

## License

This project is licensed under the [MIT License](LICENSE).
