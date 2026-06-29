pluginManagement {
    includeBuild("convention-plugins")
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
        maven("https://maven.pkg.jetbrains.space/public/p/compose/dev")
    }
}
plugins {
	id("org.gradle.toolchains.foojay-resolver-convention") version "0.8.0"
}

dependencyResolutionManagement {
    repositories {
        google()
        mavenCentral()
        maven("https://maven.pkg.jetbrains.space/public/p/compose/dev")
    }
}

// Distinct from the ":SymSpellKt" module so Dokka aggregation doesn't conflate the two.
rootProject.name = "SymSpellKtLibraries"

include(":SymSpellKt", ":sampleCompose")
include(":Fdic", ":FdicCli", ":SymSpellKtFdic")
