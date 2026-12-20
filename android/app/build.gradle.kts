plugins {
    id("com.android.application")
}

android {
    // The code's internal package name. You can leave this as it is.
    namespace = "com.example.wonderlab"
    compileSdk = 36

    defaultConfig {
        // >>> CHANGE THIS before your first upload. It is the app's permanent ID on Google Play.
        // Use a reversed domain you own, for example "ca.yourcompany.wonderlab". Google Play rejects "com.example".
        applicationId = "com.example.wonderlab"
        minSdk = 26          // Android 8.0 and newer
        targetSdk = 36       // Android 16: required by Google Play for new apps
        versionCode = 1      // Increase by 1 for every upload
        versionName = "1.0"
    }

    buildTypes {
        release {
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}
