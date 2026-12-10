pluginManagement {
    repositories {
        maven {
            url = uri("https://maven.iridium4j.io/releases")
        }
        gradlePluginPortal()
        mavenCentral()
    }
}

plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "0.10.0"
    id("iridium.dev") version "0.0.5"
}

rootProject.name = "iridium-demo-hello"
