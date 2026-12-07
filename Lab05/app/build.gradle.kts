plugins { id("com.android.application") }
android {
    namespace = "vn.edu.uit.lab05"
    compileSdk = 34
    defaultConfig {
        applicationId = "vn.edu.uit.lab05"
        minSdk = 24
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
    }
}
dependencies {
    implementation("androidx.activity:activity:1.8.0")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.6.4")
    implementation("androidx.fragment:fragment:1.5.4")
    implementation("androidx.core:core-ktx:1.12.0")
    implementation("org.jetbrains.kotlin:kotlin-stdlib:1.9.24")
    implementation("androidx.viewpager2:viewpager2:1.1.0-beta02")
    implementation("androidx.recyclerview:recyclerview:1.3.2")
}