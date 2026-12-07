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
    implementation("androidx.viewpager2:viewpager2:1.0.0")
    implementation("androidx.recyclerview:recyclerview:1.3.2")
}