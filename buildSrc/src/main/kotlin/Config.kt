@file:Suppress(
    "MemberVisibilityCanBePrivate",
    "MissingPackageDeclaration",
    "UndocumentedPublicClass",
    "UndocumentedPublicProperty",
    "ConstPropertyName"
)

import com.android.build.api.dsl.CompileSdkSpec
import org.jetbrains.kotlin.gradle.dsl.JvmTarget

object Config {

    const val group = "pro.respawn"
    const val artifact = "kmmutils"

    const val artifactId = "$group.$artifact"

    const val majorRelease = 1
    const val minorRelease = 7
    const val patch = 1
    const val postfix = ""
    const val versionName = "$majorRelease.$minorRelease.$patch$postfix"

    const val supportEmail = "hello@respawn.pro"
    const val vendorName = "Respawn Open Source Team"
    const val vendorId = "respawn-app"
    const val url = "https://github.com/respawn-llc/kmputils"
    const val developerUrl = "https://respawn.pro"
    const val licenseName = "The Apache Software License, Version 2.0"
    const val licenseUrl = "https://www.apache.org/licenses/LICENSE-2.0.txt"
    const val scmUrl = "https://github.com/respawn-llc/KMPUtils.git"
    const val description = """A collection of Kotlin Multiplatform essentials"""
    const val name = "KMPUtils"
    // kotlin

    val compileSdk: CompileSdkSpec.() -> Unit = {
        version = release(37) { minorApiLevel = 2 }
    }
    const val minSdk = 21

    val jvmTarget = JvmTarget.JVM_11
    val optIns = listOf(
        "kotlin.RequiresOptIn",
        "kotlin.experimental.ExperimentalTypeInference",
        "kotlin.uuid.ExperimentalUuidApi",
        "kotlin.contracts.ExperimentalContracts",
        "kotlin.time.ExperimentalTime",
    )
    val compilerArgs = listOf(
        "-Xdont-warn-on-error-suppression",
        "-Xexpect-actual-classes",
        "-Xconsistent-data-class-copy-visibility",
        "-Xwarning-level=NOTHING_TO_INLINE:disabled",
        "-Xwarning-level=UNUSED_ANONYMOUS_PARAMETER:disabled",
        "-Xcallable-references-to-contextual",
        "-Xcollection-literals",
        "-Xcompanion-blocks",
        "-Xcontext-sensitive-resolution",
        "-Xeager-lambda-analysis",
        "-Xexplicit-context-arguments",
        "-Xreturn-value-checker=check",
        "-Xstrict-equality-for-structural-classes",
    )
    val jvmCompilerArgs = buildList {
        add("-jvm-default=no-compatibility")
        add("-Xstring-concat=inline")
        add("-Xlambdas=indy")
        add("-Xjdk-release=${jvmTarget.target}")
    }

    val wasmCompilerArgs = listOf("-Xwasm-use-new-exception-proposal", "-Xwasm-debugger-custom-formatters")

    // android
    const val namespace = artifactId

    // build scripts
    val stabilityLevels = listOf("preview", "eap", "dev", "alpha", "beta", "m", "cr", "rc")
    val minStabilityLevel = stabilityLevels.indexOf("beta")

    object Detekt {

        const val configFile = "detekt.yml"
        val includedFiles = listOf("**/*.kt", "**/*.kts")
        val excludedFiles = listOf("**/resources/**", "**/build/**", "**/.idea/**")
    }
}
