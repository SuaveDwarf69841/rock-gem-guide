plugins { id("com.android.application") }
android {
    namespace = "au.rockgem.guide"
    compileSdk = 35
    defaultConfig {
        applicationId = "au.rockgem.guide"
        minSdk = 26
        targetSdk = 35
        versionCode = 24
        versionName = "1.1"
    }
    buildTypes { release { isMinifyEnabled = true; isShrinkResources = true; proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt")) } }
    compileOptions { sourceCompatibility = JavaVersion.VERSION_17; targetCompatibility = JavaVersion.VERSION_17 }
}
dependencies { implementation("androidx.webkit:webkit:1.12.1") }
