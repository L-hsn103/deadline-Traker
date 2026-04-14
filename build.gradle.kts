// Top-level build file where you can add configuration options common to all sub-projects/modules.
plugins {
    alias(libs.plugins.android.application) apply false

    // UPDATED: Version 4.4.2 is stable, but let's ensure it's explicitly set
    // to work with the API 36 environment.
    id("com.google.gms.google-services") version "4.4.2" apply false
}