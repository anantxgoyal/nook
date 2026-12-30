# Preparing to build Nook

**Status — no Android project or wrapper yet.** These steps check your workstation. A successful tool check does not establish that Nook builds. Do not run Gradle tasks until the project exists.

## Toolchain decision, 30 December 2026

Prefer a physical Android phone and a lightweight editor on an 8 GB laptop. Android Studio is optional for Compose previews, integrated debugging, profiling or inspection. Keep the SDK shared across editors. No emulator, NDK, system Gradle, separate Kotlin compiler or global KSP install is needed for the planned first milestone.

| Tool | Candidate | Reason |
| --- | --- | --- |
| OpenJDK | Current patched Temurin 17 x64 | Matches the [Android Gradle plugin requirements](https://developer.android.com/build/releases/agp-9-4-0-release-notes) |
| SDK packages | Stable command-line tools, platform 37.0, Build Tools 36.0.0 and one recent Platform-Tools installation | Use the base API 37 platform and the plugin's default build tools. API 26 is the proposed minimum runtime, independent of the compile SDK |
| Android Gradle plugin and Gradle | 9.4.1 and Wrapper 9.6.0 | [AGP 9.5.3](https://developer.android.com/build/releases/agp-9-5-0-release-notes) is newer. Stay within the [published Kotlin compatibility range](https://kotlinlang.org/docs/gradle-configure-project.html) first |
| Kotlin and Compose compiler plugin | 2.5.0 for both | Use [built-in Kotlin](https://developer.android.com/build/migrate-to-built-in-kotlin) with an [explicit higher KGP version](https://developer.android.com/build/releases/agp-9-0-0-release-notes). Check the resolved compiler before adoption |
| Kotlin processors and async work | [KSP 2.3.16](https://github.com/google/ksp/releases/tag/2.3.16), [coroutines 1.11.0](https://github.com/Kotlin/kotlinx.coroutines/releases/tag/1.11.0) | Use KSP2 and StateFlow. Verify Room processing in the first approved build |
| Compose and navigation | [BOM 2026.12.00](https://developer.android.com/develop/ui/compose/bom), [Navigation 3 1.2.2](https://developer.android.com/jetpack/androidx/releases/navigation3) | Let the BOM select UI 1.13.1 and Material 3 1.5.0. The compiler plugin is separate |
| Local storage | [Room 3.0.3](https://developer.android.com/jetpack/androidx/releases/room3), [SQLite bundled 2.7.1](https://developer.android.com/jetpack/androidx/releases/sqlite), [DataStore 1.3.0](https://developer.android.com/jetpack/androidx/releases/datastore) | Add only when used. Test FTS5 with the bundled driver |

This is a candidate set from upstream releases. Recheck stable versions, Android library requirements and KSP compatibility before pinning. End-to-end compatibility requires a clean build and device tests.

## Windows prerequisites

1. Use [Git for Windows](https://git-scm.com/download/win) and an editor such as [VS Code](https://code.visualstudio.com/). [GitHub CLI](https://cli.github.com/) is optional. Public cloning needs no sign-in. Open the existing clone with `code .` from its root.
2. Install [Temurin JDK 17](https://adoptium.net/temurin/releases/?version=17) for your architecture. Set the user variable `JAVA_HOME` to its folder containing `bin`. Check existing installations first.
3. Get [Google's command-line tools only](https://developer.android.com/studio#downloads) for Windows. Review the licence and verify the archive. Use `%LOCALAPPDATA%\Android\Sdk` as the user variable `ANDROID_HOME`. Put the extracted contents under `cmdline-tools\latest` so `bin\android.exe` is directly beneath it. With command-line tools 24.0, the first run downloads Android CLI. Google [deprecates sdkmanager](https://developer.android.com/tools/sdkmanager) in favour of this CLI.
4. In **Edit environment variables for your account**, add `%JAVA_HOME%\bin` and `%ANDROID_HOME%\cmdline-tools\latest\bin` to the user Path. Keep one ADB location. Add `%ANDROID_HOME%\platform-tools` only if using the SDK copy. Close and reopen your editor and terminal to inherit changes.
5. For missing packages only, run the following in a fresh PowerShell window. Review any licence prompts. If ADB already works outside the SDK, keep that installation for USB checks and verify SDK discovery when Android builds begin. The Android CLI can collect tool usage data by default. These commands opt out with `--no-metrics`.

```powershell
android --no-metrics sdk list
android --no-metrics sdk install "platforms/android-37.0" "build-tools/36.0.0"
# Only when Platform-Tools is missing
android --no-metrics sdk install platform-tools
```

## Verify without building

```powershell
git --version
git status --short --branch
java -version
javac -version
android --no-metrics --version
android --no-metrics sdk list
Test-Path "$env:ANDROID_HOME\platforms\android-37.0\android.jar"
& "$env:ANDROID_HOME\build-tools\36.0.0\aapt2.exe" version
Get-Command adb -All
adb version
adb devices -l
```

Expect JDK 17, the chosen SDK packages, a true platform file check and a working ADB command. A blank device list means no device is connected for debugging. See [TESTING.md](TESTING.md). Never post unredacted device listings or authentication output.

## Once implementation is authorized

Generate the [Gradle Wrapper](https://docs.gradle.org/current/userguide/gradle_wrapper.html) from a verified official Gradle distribution. Commit both launchers, the wrapper JAR and properties with the official distribution SHA-256. Verify the JAR independently. Use the binary distribution, Kotlin DSL, a version catalog, fixed plugin and dependency versions, dependency verification and reviewed lock files. Keep SDK paths in ignored local configuration.

Start with two Gradle workers and a 1.5 GiB maximum Gradle heap on an 8 GB machine. Adjust against measured memory pressure. Keep personal tuning outside version control. Use a single daemon while iterating and stop it when done if memory is tight.

Future PowerShell checks, once the app module and corresponding tasks exist, are `.\gradlew.bat --version`, `.\gradlew.bat --max-workers=2 lintDebug testDebugUnitTest assembleDebug` and `.\gradlew.bat connectedDebugAndroidTest`. Initial downloads require internet. A warmed cache can be tested with `--offline`. App offline behaviour is a separate device check.

Keep release compilation and signing behind the [release checklist](CONTRIBUTING.md#releasing-later). No production credentials are needed for development.
