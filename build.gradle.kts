plugins {
    java
}

group = "org.example"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(11))
    }
}

dependencies {
// Selenium
    testImplementation("org.seleniumhq.selenium:selenium-java:4.19.1")

// WebDriverManager
    testImplementation("io.github.bonigarcia:webdrivermanager:5.7.0")

// TestNG
    testImplementation("org.testng:testng:7.8.1")

// Optional: simple logger to avoid SLF4J warnings
    testImplementation("org.slf4j:slf4j-simple:2.0.7")
}

tasks.test {
    useTestNG()
// point to testng suite file
    useTestNG {
        suites("src/test/resources/testng.xml")
    }
}