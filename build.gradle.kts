import com.github.jengelman.gradle.plugins.shadow.tasks.ShadowJar

plugins {
    id("java")
    id("com.gradleup.shadow") version "8.3.0"
}

group = "cat.psychward"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    implementation("org.apache.logging.log4j:log4j-core:2.17.0")
    implementation("org.apache.logging.log4j:log4j-api:2.17.0")
    compileOnly(files("lib/goober-stdlib.jar"))

    implementation("org.ow2.asm:asm:9.1")
    implementation("org.ow2.asm:asm-commons:9.1")
    implementation("org.ow2.asm:asm-tree:9.1")
    implementation("org.ow2.asm:asm-util:9.1")
}

tasks.withType<ShadowJar> {
    archiveClassifier.set("final")

    relocate("org.objectweb.asm", "cat.psychward.asm")

    dependencies {
        include(dependency("org.ow2.asm:.*"))

        exclude("goober-stdlib.jar")
    }
}

java {
    sourceCompatibility = JavaVersion.VERSION_1_8
    targetCompatibility = JavaVersion.VERSION_1_8
}