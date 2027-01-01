plugins {
    java
    application
    id("com.gradleup.shadow") version "9.6.1"
}

group = "me.braydon"
version = "1.0"

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(25)
    }
}

repositories {
    mavenCentral()
}

dependencies {
    compileOnly("org.projectlombok:lombok:1.18.48")
    annotationProcessor("org.projectlombok:lombok:1.18.48")

    implementation("com.google.code.gson:gson:2.15.0")
    implementation("net.lingala.zip4j:zip4j:2.12.0")
    implementation("dnsjava:dnsjava:3.7.1")
}

application {
    mainClass = "me.braydon.pia.PIAServerList"
}

tasks.withType<JavaCompile>().configureEach {
    options.encoding = "UTF-8"
}

tasks.shadowJar {
    // A fixed name so the workflow can run the jar without knowing the version
    archiveFileName = "PIA-ServerList.jar"
    // dnsjava registers its resolver providers through META-INF/services
    mergeServiceFiles()
    filesMatching("META-INF/services/**") {
        duplicatesStrategy = DuplicatesStrategy.INCLUDE
    }
}
