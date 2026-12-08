import java.net.URI

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.kotlin.serialization)
}

val configuredApi = providers.gradleProperty("ternakApiUrl").orNull
configuredApi?.let {
    val url = URI(it)
    require(
        url.scheme in listOf("http", "https") && url.host != null &&
            url.userInfo == null && url.query == null && url.fragment == null &&
            url.path.endsWith("/api/v1/") && '\\' !in it && '"' !in it
    ) {
        "ternakApiUrl must be an HTTP or HTTPS base URL ending in /api/v1/"
    }
}

android {
    namespace = "com.example.ternakku"
    compileSdk {
        version = release(37)
    }

    defaultConfig {
        applicationId = "com.example.ternakku"
        minSdk = 26
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"
        buildConfigField(
            "String", "API_URL",
            "\"https://ternakku.invalid/api/v1/\""
        )
    }

    buildTypes {
        debug {
            val debugUrl = configuredApi ?: "http://10.0.2.2:3000/api/v1/"
            buildConfigField("String", "API_URL", "\"$debugUrl\"")
        }
        release {
            configuredApi?.takeIf { URI(it).scheme == "https" }?.let {
                buildConfigField("String", "API_URL", "\"$it\"")
            }
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }

    buildFeatures {
        compose = true
        buildConfig = true
    }
}

dependencies {
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.lifecycle.viewmodel.compose)
    implementation(libs.lifecycle.runtime.compose)
    implementation(libs.navigation.compose)
    implementation(libs.retrofit.serialization)
    implementation(libs.kotlinx.serialization.json)
    implementation(libs.okhttp)
}
