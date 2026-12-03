plugins {
    id("pro.respawn.shared-library")
    alias(libs.plugins.maven.publish)
    dokkaDocumentation
}

kotlin {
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
