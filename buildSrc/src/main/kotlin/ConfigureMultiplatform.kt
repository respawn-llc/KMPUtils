@file:Suppress("MissingPackageDeclaration", "UndocumentedPublicFunction")

import com.android.build.api.dsl.KotlinMultiplatformAndroidLibraryTarget
import org.gradle.api.Project
import org.gradle.kotlin.dsl.withType
import org.jetbrains.kotlin.gradle.ExperimentalKotlinGradlePluginApi
import org.jetbrains.kotlin.gradle.ExperimentalWasmDsl
import org.jetbrains.kotlin.gradle.dsl.KotlinMultiplatformExtension
import org.jetbrains.kotlin.gradle.targets.js.dsl.KotlinJsBinaryMode

@OptIn(ExperimentalKotlinGradlePluginApi::class)
fun KotlinMultiplatformExtension.configureMultiplatform(project: Project) {
    explicitApi()
    withSourcesJar()
    compilerOptions {
        extraWarnings.set(true)
        progressiveMode.set(true)
        optIn.addAll(Config.optIns)
        freeCompilerArgs.addAll(Config.compilerArgs)
    }
    jvm {
        compilerOptions {
            jvmTarget.set(Config.jvmTarget)
            freeCompilerArgs.addAll(Config.jvmCompilerArgs)
        }
    }
    targets.withType<KotlinMultiplatformAndroidLibraryTarget>().configureEach {
        namespace = project.namespaceByPath()
        compileSdk(Config.compileSdk)
        minSdk = Config.minSdk
        // Keep the published AAR's consumer compile SDK independent of the SDK used to build it.
        aarMetadata { minCompileSdk = 1 }
        compilerOptions {
            jvmTarget.set(Config.jvmTarget)
            freeCompilerArgs.addAll(Config.jvmCompilerArgs)
        }
    }
    js {
        browser()
        nodejs()
        binaries.library()
        binaries.configureEach {
            if (mode == KotlinJsBinaryMode.PRODUCTION) {
                linkTask.configure { compilerOptions.freeCompilerArgs.add("-Xenable-advanced-optimizations") }
            }
        }
    }
    @OptIn(ExperimentalWasmDsl::class)
    wasmJs {
        outputModuleName.set(project.name)
        browser()
        nodejs()
        binaries.library()
        compilerOptions.freeCompilerArgs.addAll(Config.wasmCompilerArgs)
    }
    iosArm64()
    iosSimulatorArm64()
    macosArm64()
}
