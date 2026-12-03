import com.android.build.api.dsl.KotlinMultiplatformAndroidLibraryTarget

plugins {
    id("pro.respawn.shared-library")
    alias(libs.plugins.maven.publish)
    dokkaDocumentation
}

kotlin {
    targets.withType<KotlinMultiplatformAndroidLibraryTarget>().configureEach {
        // AndroidX Core and Activity require API 23.
        minSdk = 23
    }

    sourceSets {
        named("androidMain") {
            dependencies {
                api(libs.androidx.core)
                api(libs.androidx.activity)
            }
        }
        commonMain.dependencies {
            api(projects.common)
        }
    }
}
