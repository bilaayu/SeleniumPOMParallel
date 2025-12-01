# SeleniumDay30 - POM + Parallel (TestNG)

**How to use**

1. Import project into IntelliJ as a Gradle project.
2. Make sure Java 11 is available (or adjust toolchain in build.gradle.kts).
3. Run tests:
- From IntelliJ: run `src/test/resources/testng.xml` or run the TestNG configuration.
- From command line: `./gradlew test` (this uses the testng.xml suite file).

**Notes**
- If Chrome/Chromedriver compatibility issues occur (e.g., Chrome 142), consider:
- Using JS fallback to set input values (document.getElementById(...).value)
- Downgrading Chrome or updating `selenium-devtools` dependency accordingly
- For parallel safety, BaseTest uses `ThreadLocal<WebDriver>` so each test thread gets its own driver instance.
