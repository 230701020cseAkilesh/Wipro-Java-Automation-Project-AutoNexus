# AutoNexus – Unified Web, API & Mobile Test Automation Framework
**Java • Maven • Selenium • Cucumber • TestNG • RestAssured • Appium • Apache POI**

[![Automation CI](https://github.com/230701020cseAkilesh/Wipro-Java-Automation-Project-AutoNexus/actions/workflows/api-tests.yml/badge.svg)](https://github.com/230701020cseAkilesh/Wipro-Java-Automation-Project-AutoNexus/actions/workflows/api-tests.yml)

A modular Java test-automation capstone covering a demo shopping website, two public REST APIs, and an optional Android Settings smoke test. UI and API tests are independent demonstrations, not a shared application backend.

## Applications and scope
| Module | Application | Checks |
| --- | --- | --- |
| Web UI | [Sauce Demo](https://www.saucedemo.com/) | Positive/negative login (Excel data), logout, add/remove cart items, both price sort directions, checkout |
| API | [JSONPlaceholder](https://jsonplaceholder.typicode.com/) | GET, POST, PUT, PATCH, DELETE, 404, JSON schema, response time |
| Authenticated API | [Restful Booker](https://restful-booker.herokuapp.com/) | Negative authentication; optional token-authenticated create/read/update/patch/delete and cleanup |
| Mobile (optional) | Android Settings | Launch and connectivity option visibility; requires Appium and Android device/emulator |

JSONPlaceholder simulates writes: POST/PUT/DELETE responses do **not** persist data. The combined UI/API scenario demonstrates orchestration of two independent services, not integrated backend verification.

## Tech stack
Java 11+, Maven 3.8+, Selenium 4, Cucumber 7 + TestNG, RestAssured, Appium Java Client 9, PicoContainer, Log4j2, Extent reporting, Apache POI.

## Architecture
```text
Gherkin features -> Cucumber step definitions -> TestContext (scenario-scoped)
                                       |-> Page Objects -> Selenium WebDriver
                                       |-> API Objects -> RestAssured
                                       |-> Mobile Page Object -> Appium
Hooks -> driver lifecycle, screenshots on UI/mobile failure
TestNG runner -> Cucumber / Extent / Surefire reports
```

## Project layout
```text
pom.xml                         Maven dependencies and test runner
testng.xml                      Main TestNG suite
testng-rerun.xml                Failed-scenario rerun suite
src/main/java/com/wipro/capstone/
  api/                          API clients, posts and booking endpoints
  config/                       Property configuration
  driver/                       Browser and Android driver management
  pages/                        Web and Android Page Objects
  utils/                        Screenshot utilities
src/test/java/com/wipro/capstone/
  context/                      Scenario-scoped shared state
  data/                         Excel test-data reader
  hooks/                        Browser/mobile setup and teardown
  runners/                      Cucumber + TestNG runners
  stepdefinitions/              Gherkin implementation
src/test/resources/
  features/api/                 REST API scenarios
  features/ui/                  Login, shopping and combined workflow
  features/mobile/              Optional Android scenario
  schemas/                      JSON schema
  testdata/                     Excel login cases
  config.properties             Environment defaults
  extent.properties             Report settings
.github/workflows/api-tests.yml Automated web and API checks
.github/workflows/booking-live.yml Optional live booking integration
```

## Prerequisites
Install **JDK 11 or later**, **Maven 3.8+**, and Chrome (or Firefox/Edge) for UI tests. Internet access is required for both demo services. Selenium Manager resolves browser drivers automatically when supported.

## Run locally
From the **repository root**:
```bash
java -version
mvn -version
mvn clean test
```
The default suite runs UI and core API scenarios (including negative booking authentication). It excludes Android and the optional live booking lifecycle. For focused runs:
```bash
mvn clean test -Dcucumber.filter.tags="@api and not @booking-live"
mvn clean test -Dcucumber.filter.tags="@booking"
mvn clean test -Dcucumber.filter.tags="@datadriven" -Dheadless=true
mvn clean test -Dcucumber.filter.tags="@ui"
mvn clean test -Dcucumber.filter.tags="@smoke and not @mobile"
mvn clean test -Dheadless=true
mvn test -DsuiteXmlFile=testng-rerun.xml
```
Rerun only after a previous test has generated `target/failed_scenarios.txt`. The rerun command must not start with `clean`, because cleaning deletes that file.

## Data-driven and authenticated testing

- The Excel workbook `src/test/resources/testdata/login-cases.xlsx` supplies six named negative-login cases. Apache POI reads them by case ID; Gherkin selects each case. Missing or duplicate case IDs fail explicitly.
- Booking tests use public sandbox credentials, obtain a token without logging it, create a uniquely named record, check persisted changes, then delete only that record. A cleanup hook also attempts deletion if a scenario fails.
- JSONPlaceholder write operations are simulated; Restful Booker exercises real temporary state in a shared public sandbox. External service behavior can affect these tests. The live booking creation request returned HTTP 418 in two validation runs; it is therefore opt-in (`@booking-live`) rather than part of the default suite. The negative authentication scenario passed.

## Reports
- Cucumber HTML: `target/cucumber-reports/cucumber.html`
- Cucumber JSON: `target/cucumber-reports/cucumber.json`
- Extent Spark: `target/extent-reports/SparkReport.html`
- Maven Surefire: `target/surefire-reports/`
- Failure screenshots: `target/screenshots/`
- Failed scenarios list: `target/failed_scenarios.txt`

Reports are generated by executing tests; they are not committed as pre-made evidence. A passing run depends on external site availability and local browser setup.

## Optional Android/Appium
Install Node.js, Android Studio and Appium 2:
```bash
npm install -g appium
appium driver install uiautomator2
appium
```
Start an Android emulator or connect a device with USB debugging; check `adb devices`. Configure `mobile.device.name` and other settings in `src/test/resources/config.properties`, then run:
```bash
mvn clean test -Dcucumber.filter.tags="@mobile"
```
Android tests are **not** part of the default CI or local suite and have not been verified on a device in this repository review.

## CI
`.github/workflows/api-tests.yml` runs two independent jobs for core API scenarios and headless Chrome web/hybrid scenarios. The optional live booking workflow is manually triggered. Each uploads reports even when tests fail. Android is excluded because it requires Appium and a device. Inspect the Actions tab for actual results.

## Design choices
- **Page Object Model** centralizes locators and actions.
- **Cucumber** describes behavior in Given/When/Then scenarios.
- **TestNG** executes Cucumber scenarios through a suite runner.
- **PicoContainer** shares scenario-local state between steps.
- **ThreadLocal** browser management prepares for safe isolation; execution is currently sequential.
- **Hooks** initialize and close drivers, and attach screenshots when UI/mobile scenarios fail.
- **ConfigReader** allows overriding properties with `-Dkey=value`.

## Demonstration walkthrough
1. Open `src/test/resources/features/ui/login.feature` to explain BDD.
2. Open `LoginSteps.java` and `pages/LoginPage.java` to explain step definitions versus Page Objects.
3. Open `features/api/posts.feature`, `ApiSteps.java`, and `api/PostsApi.java` to explain RestAssured.
4. Run an API-only test, then show the generated Cucumber report.
5. Explain that Appium requires a separately configured emulator and is optional.

## Author
Akilesh Prasad I K — B.E. Computer Science and Engineering, Rajalakshmi Engineering College, Chennai.

**Verification:** See the [Actions tab](https://github.com/230701020cseAkilesh/Wipro-Java-Automation-Project-AutoNexus/actions) for actual test results. Android execution requires a separately configured emulator or device.