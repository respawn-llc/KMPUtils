plugins {
    id("pro.respawn.shared-library")
    alias(libs.plugins.maven.publish)
    dokkaDocumentation
}

kotlin {
    sourceSets {
        commonMain.dependencies {
            api(projects.common)
        }
        jvmTest.dependencies {
            implementation(libs.bundles.unittest)
            implementation(libs.kotest.junit)
        }
    }
}
