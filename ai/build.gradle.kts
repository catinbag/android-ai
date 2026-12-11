plugins {
    alias(libs.plugins.android.library)
}

android {
    namespace = "org.demo.ai.mediapipe"
    compileSdk = 33

    defaultConfig {
        minSdk = 26
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }
}

dependencies {
    implementation(project(":core"))
    implementation(libs.mediapipe.tasks.genai)
    testImplementation(libs.junit)
}
