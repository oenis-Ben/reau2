pluginManagement {
    repositories {
        google {
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
                includeGroupByRegex("androidx.*")
            }
        }
        // My Himi Dash: Google's mirror of Maven Central first (Maven Central answers 429, too many requests, to the shared
        // GitHub runners). Same files: the dependency verification (gradle/verification-metadata.xml) checks every one.
        maven("https://maven-central.storage-download.googleapis.com/maven2/") { name = "MavenCentralGoogleMirror" }
        mavenCentral()
        gradlePluginPortal()
    }
}
plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        // My Himi Dash: Google's mirror of Maven Central first (Maven Central answers 429, too many requests, to the shared
        // GitHub runners). Same files: the dependency verification (gradle/verification-metadata.xml) checks every one.
        maven("https://maven-central.storage-download.googleapis.com/maven2/") { name = "MavenCentralGoogleMirror" }
        mavenCentral()
    }
}

rootProject.name = "REau"
include(":app")
include(":macrobenchmark")
