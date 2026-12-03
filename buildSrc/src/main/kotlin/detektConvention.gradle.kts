import dev.detekt.gradle.Detekt

plugins {
    id("dev.detekt")
}

detekt {
    config.setFrom(rootProject.layout.projectDirectory.file("detekt.yml"))
    buildUponDefaultConfig = true
}

dependencies {
    val libs by versionCatalog
    detektPlugins(libs.requireBundle("detekt"))
}

val checks = tasks.withType<Detekt>()
checks.configureEach {
    val generatedOutput = layout.buildDirectory.get().asFile
    include("**/*.kt", "**/*.kts")
    exclude { it.file.startsWith(generatedOutput) }
}

// Track empty source sets too: adding their first file changes the cached task graph.
abstract class HasDetektSources : ValueSource<Boolean, HasDetektSources.Parameters> {
    interface Parameters : ValueSourceParameters {
        val sources: ConfigurableFileCollection
    }

    override fun obtain() = !parameters.sources.isEmpty
}

val sourceSetChecks = checks.named { it.endsWith("SourceSet") }
tasks.register("detektAll") {
    group = "verification"
    description = "Check the module's handwritten Kotlin source sets."
    dependsOn(providers.provider {
        sourceSetChecks.names.map { checks.named(it).get() }.filter { task ->
            providers.of(HasDetektSources::class) { parameters.sources.from(task.source) }.get()
        }
    })
}
