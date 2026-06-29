plugins {
    id("root.publication")
    //trick: for the same plugin versions in all sub-modules
    alias(libs.plugins.android.library) apply false
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.multiplatform) apply false
    alias(libs.plugins.compose.compiler) apply false
    alias(libs.plugins.compose) apply false
    alias(libs.plugins.kotlin.serialization) apply false
    alias(libs.plugins.dokka)
}

dependencies {
    dokka(project(":SymSpellKt"))
    dokka(project(":Fdic"))
    dokka(project(":SymSpellKtFdic"))
}

dokka {
    // Distinct from the ":SymSpellKt" module name so the aggregation doesn't collide with it.
    moduleName.set("SymSpell Kt")
    dokkaPublications.html {
        outputDirectory.set(rootDir.resolve("docs/api"))
    }
}

tasks.register("updateDocs") {
    group = "documentation"
    description = "Generates the aggregated API docs into docs/api."
    dependsOn("dokkaGenerate")
}
