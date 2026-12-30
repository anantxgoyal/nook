plugins {
    alias(libs.plugins.android.application) apply false
    // Select the Kotlin version for AGP's built-in support without applying kotlin-android.
    alias(libs.plugins.kotlin.android) apply false
    alias(libs.plugins.compose.compiler) apply false
}
