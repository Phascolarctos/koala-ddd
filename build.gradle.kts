plugins {
    application
}

repositories {
    // Use Maven Central for resolving dependencies.
    mavenCentral()
}

dependencies {

    implementation("org.apache.commons:commons-text:1.14.0")

    testImplementation("org.junit.jupiter:junit-jupiter:6.0.1")

    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(25)
    }
}

application {
    // Define the main class for the application.
    mainClass = "top.monkeyfans.ddd.App"
}

tasks.named<Test>("test") {
    useJUnitPlatform()
}
