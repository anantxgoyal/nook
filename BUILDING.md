# Building the Nook foundation

**Phase 1** builds a small debug launcher. The [prototype features](PLAN-0.1.0.md) are still planned. A phone is optional for compiling, running local tests and lint. Use a physical phone to check the launcher itself.

## Quick start

In PowerShell, open the repository root where `gradlew.bat` lives. With the prerequisites below, run these one at a time.

```powershell
.\gradlew.bat --version
.\gradlew.bat :app:assembleDebug
.\gradlew.bat :app:testDebugUnitTest :app:lintDebug
```

1. **Wrapper** — the first command downloads the selected Gradle distribution, checks its SHA-256 and reports the Gradle and Java versions. Expect Gradle 9.6.0 and JDK 17. The JAR embedded in the project starts this process.
2. **Build** — the second command downloads dependencies, compiles the launcher and creates `app/build/outputs/apk/debug/app-debug.apk`. Android generates a local debug key if needed. A debug APK is for development only.
3. **Verify** — the third command runs the [host tests and Android lint](TESTING.md#foundation-checks). Look for `BUILD SUCCESSFUL` and open the reports if a task fails.

On Linux and macOS replace `.\gradlew.bat` with `./gradlew`. The first build needs internet access for tools and dependencies. After the cache is populated, repeat with `--offline` to check cached inputs. The app's offline behaviour is a separate device check.

## Toolchain decision, 30 December 2026

Prefer a physical Android phone and a lightweight editor on an 8 GB laptop. Android Studio is optional for Compose previews, integrated debugging, profiling or inspection. Keep the SDK shared across editors. No emulator, NDK, system Gradle, separate Kotlin compiler or global KSP install is needed for the planned first milestone.

| Tool | Phase 1 selection | Reason |
| --- | --- | --- |
| OpenJDK | Current patched Temurin 17 x64 | Matches the [Android Gradle plugin requirements](https://developer.android.com/build/releases/agp-9-4-0-release-notes) |
| SDK packages | Stable command-line tools, platform 37.1, Build Tools 36.0.0 and recent Platform-Tools | Compose UI 1.13.1 requires compile SDK 37.1. Target API 37 and support devices from Android 8.0 (API 26) |
| Android Gradle plugin and Gradle | 9.4.1 and Wrapper 9.6.0 | [AGP 9.5.3](https://developer.android.com/build/releases/agp-9-5-0-release-notes) is newer. Stay within the [published Kotlin compatibility range](https://kotlinlang.org/docs/gradle-configure-project.html) first |
| Kotlin and Compose compiler plugin | 2.5.0 for both | Use [built-in Kotlin](https://developer.android.com/build/migrate-to-built-in-kotlin) with an [explicit higher KGP version](https://developer.android.com/build/releases/agp-9-0-0-release-notes). Both compilers resolve to 2.5.0 in the app lockfile |
| Compose | [BOM 2026.12.00](https://developer.android.com/develop/ui/compose/bom), [Activity Compose 1.13.1](https://developer.android.com/jetpack/androidx/releases/activity) | The BOM selects the UI and Material 3 libraries. The compiler plugin is separate |
| Host tests | JUnit 4.13.2 | Check the merged debug manifest without starting an emulator |

The [version catalog](gradle/libs.versions.toml) records direct versions. Navigation 3, KSP, Room, bundled SQLite and DataStore are future work. Recheck compatibility, licensing and F-Droid requirements before adding them.

## Dependency updates

For a normal build, use the quick start commands. Gradle checks downloaded files against [verification metadata](gradle/verification-metadata.xml). The [app lockfile](app/gradle.lockfile) records resolved versions for the configurations covered by the build.

Only when intentionally updating dependencies, review the upstream releases and licences, edit the catalog, then regenerate the affected records.

```powershell
.\gradlew.bat --write-locks --write-verification-metadata sha256 :app:assembleDebug :app:testDebugUnitTest :app:lintDebug
git diff -- settings-gradle.lockfile app/gradle.lockfile gradle/verification-metadata.xml
```

The generated hashes describe what was downloaded. Check new files against trusted upstream sources, including the Linux version of AAPT2 used in CI. Investigate unexpected changes before accepting them. Rerun the quick start checks with verification enabled. Never regenerate hashes just to silence a failure.

## Windows prerequisites

1. Use [Git for Windows](https://git-scm.com/download/win) and an editor such as [VS Code](https://code.visualstudio.com/). [GitHub CLI](https://cli.github.com/) is optional. Public cloning needs no sign-in. Open the existing clone with `code .` from its root.
2. Install [Temurin JDK 17](https://adoptium.net/temurin/releases/?version=17) for your architecture. Set the user variable `JAVA_HOME` to its folder containing `bin`. Check existing installations first.
3. Get [Google's command-line tools only](https://developer.android.com/studio#downloads) for Windows. Review the licence and verify the archive. Use `%LOCALAPPDATA%\Android\Sdk` as the user variable `ANDROID_HOME`. Put the extracted contents under `cmdline-tools\latest` so `bin\android.exe` is directly beneath it. With command-line tools 24.0, the first run downloads Android CLI. Google [deprecates sdkmanager](https://developer.android.com/tools/sdkmanager) in favour of this CLI.
4. In **Edit environment variables for your account**, add `%JAVA_HOME%\bin` and `%ANDROID_HOME%\cmdline-tools\latest\bin` to the user Path. Prefer one ADB location on Path. Close and reopen your editor and terminal to inherit changes.
5. For missing packages only, run the following in a fresh PowerShell window. Review any licence prompts. Gradle expects Platform-Tools inside the SDK and may install them there even when a standalone ADB works on Path. The Android CLI can collect tool usage data by default. These commands opt out with `--no-metrics`.

```powershell
android --no-metrics sdk list
android --no-metrics sdk install "platforms/android-37.1" "build-tools/36.0.0" platform-tools
```

## Verify without building

```powershell
git --version
git status --short --branch
java -version
javac -version
android --no-metrics --version
android --no-metrics sdk list
Test-Path "$env:ANDROID_HOME\platforms\android-37.1\android.jar"
& "$env:ANDROID_HOME\build-tools\36.0.0\aapt2.exe" version
Get-Command adb -All
& "$env:ANDROID_HOME\platform-tools\adb.exe" version
& "$env:ANDROID_HOME\platform-tools\adb.exe" devices -l
```

Expect JDK 17, the chosen SDK packages, a true platform file check and a working ADB command. A blank device list means no device is connected for debugging. See [TESTING.md](TESTING.md). Never post unredacted device listings or authentication output.

## Maintaining the build

Keep the [Gradle Wrapper](https://docs.gradle.org/current/userguide/gradle_wrapper.html) launchers, JAR and properties together. Compare `Get-FileHash .\gradle\wrapper\gradle-wrapper.jar` and the distribution SHA-256 in the properties with [Gradle's published checksums](https://gradle.org/release-checksums/). Keep the Unix launcher executable in Git. Never commit workstation SDK paths, debug keys or APKs.

The project defaults to two workers, a 1.5 GiB Gradle heap and in-process Kotlin compilation. These are starting values for an 8 GB machine. If memory is tight, add `--max-workers=1` to the build command and stop the daemon after work with `.\gradlew.bat --stop`.

The [Android workflow](.github/workflows/android.yml) checks pull requests into main and pushes to main. It uses a hosted Ubuntu runner, verifies the Wrapper, checks Kotlin formatting, runs the Gradle checks and inspects the APK. Successful pushes to main retain a debug artifact for three days. GitHub Actions builds can use different debug keys from a developer workstation. Do not assume one can update the other.

Keep release compilation and signing behind the [release checklist](CONTRIBUTING.md#releasing-later). No production credentials are needed for development.
