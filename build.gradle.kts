plugins {
    id("java")
    id("com.gradleup.shadow") version "9.0.0-beta16" apply true
}

group = "com.quickshopcommunity.addon"
version = "1.0-SNAPSHOT"
//Replace with the latest QS version
val qsVersion = "6.2.0.10"
val paperApiVersion = "1.21.4-R0.1-SNAPSHOT"

repositories {
    mavenCentral()

    maven {
        name = "codemc-public"
        url = uri("https://repo.codemc.io/repository/maven-public/")
    }

    maven {
        name = "papermc"
        url = uri("https://repo.papermc.io/repository/maven-public/")
    }
}

dependencies {
    testImplementation(platform("org.junit:junit-bom:5.10.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    compileOnly("com.ghostchu:quickshop-api:$qsVersion")
    compileOnly("com.ghostchu:quickshop-bukkit:$qsVersion")
    compileOnly("com.ghostchu:quickshop-common:$qsVersion")
    compileOnly("io.papermc.paper:paper-api:$paperApiVersion")
}

java {

    toolchain {
        languageVersion = JavaLanguageVersion.of(21)
    }
}

tasks {
    compileJava {
        sourceCompatibility = "21"
        targetCompatibility = "21"
    }

    jar {
        dependsOn(shadowJar)
        archiveFileName = "original-QSAddonTemplate-${project.version}.jar"
    }

    shadowJar {
        archiveFileName = "QSAddonTemplate-${project.version}.jar"
        archiveClassifier = ""

        configurations = listOf(project.configurations.shadow.get())
    }
}

tasks.test {
    useJUnitPlatform()
}

description = "A template to help you get started with making a QuickShop Addon."