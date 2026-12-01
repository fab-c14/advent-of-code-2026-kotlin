plugins {
    kotlin("jvm") version "2.0.21"
}

repositories { mavenCentral() }

kotlin { jvmToolchain(18) }

// Each day_N folder plus common/ is a Kotlin source folder.
sourceSets.main {
    kotlin.srcDirs(
        listOf(file("common")) +
        (file(".").listFiles()?.filter { it.isDirectory && it.name.startsWith("day_") } ?: emptyList())
    )
}
