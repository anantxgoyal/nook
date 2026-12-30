# Third-party notices

Nook's own code is covered by [LICENSE](LICENSE). The following inputs retain their upstream licences.

## Project and build

- The launchers and Wrapper JAR come from [Gradle 9.6.0](https://github.com/gradle/gradle/tree/v9.6.0) under [Apache 2.0](https://github.com/gradle/gradle/blob/v9.6.0/LICENSE). The JAR includes its licence at `META-INF/LICENSE`. The launchers retain their copyright notices.
- The Android Gradle plugin comes from [Android build tools](https://android.googlesource.com/platform/tools/base/). Kotlin and its Compose compiler plugin come from [JetBrains Kotlin](https://github.com/JetBrains/kotlin/blob/v2.5.0/license/LICENSE.txt).
- [JUnit 4](https://github.com/junit-team/junit4/blob/r4.13.2/LICENSE-junit.txt) is a host test dependency under EPL 1.0. [ktlint](https://github.com/ktlint/ktlint/blob/2.0.0/LICENSE) checks formatting in CI under the MIT licence. These tools are outside the app runtime.

## App

The direct AndroidX runtime dependencies are Activity Compose, Compose UI and Material 3. See the [AndroidX licence](https://github.com/androidx/androidx/blob/androidx-main/LICENSE.txt) and the [Kotlin licence](https://github.com/JetBrains/kotlin/blob/v2.5.0/license/LICENSE.txt). The house and drawer vector is original to Nook. Text uses system fonts.

## Before a distribution

Review the resolved release dependency graph, including transitive licences and notices. Include all required materials with the distributed build. This initial inventory does not establish F-Droid acceptance or reproducibility.
