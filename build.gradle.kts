import org.jetbrains.kotlin.gradle.plugin.mpp.KotlinNativeTarget

plugins {
    kotlin("multiplatform") version "2.4.0"
    id("com.vanniktech.maven.publish") version "0.36.0"
}

group = "io.github.ignaciodelatorrearias"
version = "0.0.1"

repositories {
    mavenCentral()
}

kotlin {
    mingwX64()
    linuxX64()
    applyDefaultHierarchyTemplate()
    targets.withType<KotlinNativeTarget>().configureEach {
        compilations.getByName("main") {
            cinterops {
                create("libfunction")
            }
        }
        binaries {
            executable {
                entryPoint = "io.github.ignaciodelatorrearias.function.main"
            }
        }
    }
    sourceSets {
        nativeMain {
            dependencies {
                implementation("org.jetbrains.kotlinx:kotlinx-io-core:0.9.1")
            }
        }
    }
}

mavenPublishing {
    publishToMavenCentral()
    coordinates(group.toString(), rootProject.name, version.toString())
    pom {
        name.set("sum function")
        description.set("Kotlin native dynamic library loading testing")
        inceptionYear.set("2026")
        url.set("https://github.com/IgnaciodelaTorreArias/sum-dynamic-kotlin/")
        licenses {
            license {
                name.set("The Apache License, Version 2.0")
                url.set("http://www.apache.org/licenses/LICENSE-2.0.txt")
                distribution.set("http://www.apache.org/licenses/LICENSE-2.0.txt")
            }
        }
        developers {
            developer {
                id.set("IgnaciodelaTorreArias")
                name.set("Ignacio de la Torre Arias")
                url.set("https://github.com/IgnaciodelaTorreArias/")
            }
        }
        scm {
            url.set("https://github.com/IgnaciodelaTorreArias/sum-dynamic-kotlin/")
            connection.set("scm:git:git://github.com/IgnaciodelaTorreArias/sum-dynamic-kotlin.git")
            developerConnection.set("scm:git:ssh://git@github.com/IgnaciodelaTorreArias/sum-dynamic-kotlin.git")
        }
    }
    signAllPublications()
}
