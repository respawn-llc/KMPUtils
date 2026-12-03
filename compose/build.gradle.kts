import com.android.build.api.dsl.KotlinMultiplatformAndroidLibraryTarget
import org.jetbrains.kotlin.gradle.ExperimentalKotlinGradlePluginApi
import org.jetbrains.kotlin.gradle.plugin.KotlinCompilation
import org.jetbrains.kotlin.gradle.targets.js.ir.KotlinJsIrTarget

plugins {
    kotlin("multiplatform")
    id("com.android.kotlin.multiplatform.library")
    alias(libs.plugins.compose)
    alias(libs.plugins.compose.compiler)
    alias(libs.plugins.maven.publish)
    dokkaDocumentation
}

kotlin {
    configureMultiplatform(project)

    targets.withType<KotlinMultiplatformAndroidLibraryTarget>().configureEach {
        // Compose UI requires API 24 on Android.
        minSdk = 24
        androidResources.enable = true
    }

    targets.withType<KotlinJsIrTarget>().configureEach {
        val testSources = files(compilations.named(KotlinCompilation.TEST_COMPILATION_NAME).map { compilation ->
            compilation.allKotlinSourceSets.map { it.kotlin }
        })
        val checkName = "checkComposeUiTestConfigurationFor${name.replaceFirstChar(Char::uppercaseChar)}"
        tasks.named(checkName) {
            // Compose detects Skiko on the test classpath even when the library has no browser tests.
            onlyIf("the browser test compilation has Kotlin sources") { !testSources.isEmpty }
        }
    }

    @OptIn(ExperimentalKotlinGradlePluginApi::class)
    applyDefaultHierarchyTemplate {
        common {
            group("web") {
                withJs()
                withWasmJs()
            }
        }
    }
    sourceSets {
        commonMain.dependencies {
            api(libs.compose.resources)

            api(libs.lifecycle.runtime)
            api(libs.lifecycle.compose)
            api(libs.compose.window.size)
            implementation(libs.compose.runtime)
            implementation(libs.compose.foundation)
            implementation(libs.compose.animationGraphics)
            implementation(libs.compose.animation)
        }
        jvmMain.dependencies {
            implementation(libs.compose.desktop)
        }
        androidMain.dependencies {
            api(libs.androidx.lifecycle.viewmodel)
            api(libs.androidx.activity.compose)
            implementation(projects.system)
        }
    }
}
