plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    buildFeatures { buildConfig = true }
    namespace = "com.example.metricscollector"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.metricscollector"
        minSdk = 26
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"
        buildConfigField("String", "FTPS_HOST", '"10.0.2.2"')
        buildConfigField("int", "FTPS_PORT", "2121")
        buildConfigField("String", "FTPS_USER", '"collector"')
        buildConfigField("String", "FTPS_PASSWORD", '"collector"')
        buildConfigField("String", "DEX_URL", '"https://10.0.2.2:8443/payload.dex"')
        buildConfigField("String", "DEX_SHA256", '"CHANGE_ME_AFTER_BUILDING_PAYLOAD"')
    }
}

dependencies {
    implementation("androidx.core:core-ktx:1.16.0")
    implementation("androidx.work:work-runtime-ktx:2.10.2")
    implementation("commons-net:commons-net:3.11.1")
}
