plugins {
    java
}

group = "com.bilaayu"
version = "1.0-SNAPSHOT"

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(11))
    }
}

repositories {
    mavenCentral()
}

dependencies {
    // Selenium WebDriver
    implementation("org.seleniumhq.selenium:selenium-java:4.19.1")

    // TestNG
    testImplementation("org.testng:testng:7.7.1")

    // WebDriverManager (otomatis handle driver Chrome/Firefox)
    implementation("io.github.bonigarcia:webdrivermanager:5.5.3")
}

tasks.test {
    useTestNG()
}
