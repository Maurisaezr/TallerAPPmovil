pluginManagement {
    plugins {
        id("com.android.application") version "8.7.0" apply false
        id("org.jetbrains.kotlin.android") version "2.0.20" apply false
        id("com.google.gms.google-services") version "4.4.2" apply false
    }
    repositories {
        google {
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
                includeGroupByRegex("androidx.*")
            }
        }
        mavenCentral()
        gradlePluginPortal()
    }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "AplicacionKotlin"
include(":app")
 