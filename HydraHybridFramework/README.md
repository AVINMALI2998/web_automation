# Hydra Hybrid Framework

A Selenium WebDriver test automation framework built with Java 11, TestNG, and the Page Object Model (POM) pattern.

---

## Table of Contents

- [Framework Overview](#framework-overview)
- [Tech Stack](#tech-stack)
- [Project Structure](#project-structure)
- [Prerequisites](#prerequisites)
- [Setup on Corporate Network](#setup-on-corporate-network)
- [Configuration](#configuration)
- [Running Tests](#running-tests)
- [Running Tests from IntelliJ IDEA](#running-tests-from-intellij-idea)
- [Writing a New Page Object](#writing-a-new-page-object)
- [Writing a New Test](#writing-a-new-test)
- [Logs and Screenshots](#logs-and-screenshots)
- [Test Suite Structure](#test-suite-structure)
- [Troubleshooting](#troubleshooting)

---

## Framework Overview

Hydra Hybrid Framework provides a structured, maintainable base for UI web automation. It handles:

- Browser setup and teardown automatically
- Explicit waits built into every page action (no `Thread.sleep`)
- Screenshot capture on test failure
- Centralized configuration via a single properties file
- Logging to console and file via Log4j2
- Multi-browser support (Chrome, Firefox, Edge)
- Headless mode support

---

## Tech Stack

| Tool | Version | Purpose |
|------|---------|---------|
| Java | 11 | Language |
| Selenium WebDriver | 4.15.0 | Browser automation |
| TestNG | 7.7.1 | Test framework |
| WebDriverManager | 5.6.2 | Automatic driver management |
| Log4j2 | 2.21.1 | Logging |
| Apache Commons IO | 2.11.0 | File utilities (screenshots) |
| Maven | 3.6+ | Build and dependency management |

---

## Project Structure

```
HydraHybridFramework/
├── src/
│   ├── main/java/com/hydra/
│   │   ├── base/
│   │   │   ├── BasePage.java           # Common Selenium actions for all page objects
│   │   │   ├── BaseTest.java           # Setup and teardown for all test classes
│   │   │   └── WebDriverFactory.java  # Creates WebDriver instances per browser
│   │   ├── config/
│   │   │   └── ConfigManager.java     # Reads config.properties (singleton)
│   │   ├── pages/
│   │   │   ├── GoogleHomePage.java    # Page object for Google homepage
│   │   │   └── LoginPage.java         # Page object for login page
│   │   └── utils/
│   │       └── ScreenshotUtils.java   # Captures screenshots on failure
│   └── test/
│       ├── java/com/hydra/tests/
│       │   ├── GoogleSearchTest.java  # Google search test cases
│       │   ├── LoginPageTest.java     # Login page test cases
│       │   ├── DataDrivenTest.java    # Data-driven test example (@DataProvider)
│       │   └── ParameterizedTest.java # Parameterized test example (@Parameters)
│       └── resources/
│           ├── properties/
│           │   └── config.properties  # All configuration values
│           ├── testdata/
│           │   └── testdata.json      # Sample test data
│           └── log4j2.xml             # Logging configuration
├── logs/                              # Test execution logs (auto-generated)
├── screenshots/                       # Failure screenshots (auto-generated)
├── pom.xml                            # Maven dependencies and plugins
├── testng.xml                         # Test suite definition
└── README.md
```

---

## Prerequisites

- **Java 11** or higher — [Download JDK](https://www.oracle.com/java/technologies/javase/jdk11-archive-downloads.html)
- **Maven 3.6+** — [Download Maven](https://maven.apache.org/download.cgi)
- **Google Chrome** (or Firefox / Edge) installed
- **IntelliJ IDEA** (recommended IDE)

Verify your setup:
```bash
java -version    # should show 11 or higher
mvn -version     # should show 3.6 or higher
```

---

## Setup on Corporate Network

> **Important:** This framework is used on a corporate network where the internal Nexus repository uses a self-signed SSL certificate. A one-time setup is required to trust this certificate.

### Step 1 — Export the Corporate Certificate

Run this in PowerShell:
```powershell
$req = [System.Net.HttpWebRequest]::Create('https://nexus.acmcloud.srv.allianz')
$req.Timeout = 5000
$req.ServerCertificateValidationCallback = { $true }
$req.GetResponse() | Out-Null
$cert = $req.ServicePoint.Certificate
$bytes = $cert.Export([System.Security.Cryptography.X509Certificates.X509ContentType]::Cert)
$path = [System.IO.Path]::Combine($env:TEMP, 'nexus_cert.cer')
[System.IO.File]::WriteAllBytes($path, $bytes)
Write-Host "Certificate saved to $path"
```

### Step 2 — Create a Custom Java Truststore

```bash
# Copy the default Java truststore to your .m2 folder
cp "$JAVA_HOME/lib/security/cacerts" "$HOME/.m2/custom-cacerts"

# Import the corporate certificate
keytool -import -trustcacerts -alias "allianz-nexus" \
  -file "$TEMP/nexus_cert.cer" \
  -keystore "$HOME/.m2/custom-cacerts" \
  -storepass changeit -noprompt
```

### Step 3 — Set MAVEN_OPTS (add to your shell profile)

Add this line to `~/.bashrc` or `~/.zshrc` so you don't have to type it every time:
```bash
export MAVEN_OPTS="-Djavax.net.ssl.trustStore=${HOME}/.m2/custom-cacerts -Djavax.net.ssl.trustStorePassword=changeit"
```

Then reload:
```bash
source ~/.bashrc
```

> **Note:** The `pom.xml` already passes the truststore to the test JVM via `argLine` using `${user.home}/.m2/custom-cacerts`. MAVEN_OPTS is only needed for Maven itself to download dependencies.

---

## Configuration

All settings are in `src/test/resources/properties/config.properties`:

```properties
# Application base URL
app.url=https://www.google.com

# Browser: chrome | firefox | edge
browser=chrome

# Headless mode (true = no browser window, useful for CI)
headless.mode=false

# Timeouts in seconds
implicit.wait=10
explicit.wait=20
pageload.wait=30

# Screenshots
screenshot.on.failure=true
screenshot.path=screenshots/

# Reports
report.path=reports/
```

**To switch browser** — change `browser=chrome` to `browser=firefox` or `browser=edge`

**To run headless** — change `headless.mode=false` to `headless.mode=true`

---

## Running Tests

### Run all tests
```bash
mvn test
```

### Run with clean build
```bash
mvn clean test
```

### Run in headless mode (no browser window)
```bash
mvn test -Dheadless.mode=true
```

### Run a specific test class
```bash
mvn test -Dtest=LoginPageTest
```

### Run a specific test method
```bash
mvn test -Dtest=LoginPageTest#testSuccessfulLogin
```

### Run with a different browser
```bash
mvn test -Dbrowser=firefox
```

---

## Running Tests from IntelliJ IDEA

### Import the project
1. Open IntelliJ → **File → Open** → select the `HydraHybridFramework` folder
2. IntelliJ detects `pom.xml` → click **Open as Project**
3. Wait for Maven to sync dependencies (progress bar at bottom)

### Configure SSL for corporate network (one-time)

Go to **File → Settings → Build, Execution, Deployment → Build Tools → Maven → Runner**

Add this to the **VM Options** field:
```
-Djavax.net.ssl.trustStore=C:/Users/<your-username>/.m2/custom-cacerts -Djavax.net.ssl.trustStorePassword=changeit
```

### Running tests from IntelliJ

| What to run | How |
|-------------|-----|
| Full suite | Right-click `testng.xml` → **Run** |
| Single test class | Right-click `LoginPageTest.java` → **Run** |
| Single test method | Click the green arrow next to the method |
| Via Maven | Open Maven panel → `Lifecycle → test` |

---

## Writing a New Page Object

Create a new file under `src/main/java/com/hydra/pages/`:

```java
package com.hydra.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import com.hydra.base.BasePage;

public class DashboardPage extends BasePage {

    // Define locators
    private By welcomeMessage = By.id("welcome-msg");
    private By logoutButton   = By.id("logout-btn");

    public DashboardPage(WebDriver driver) {
        super(driver);
    }

    public String getWelcomeMessage() {
        return getText(welcomeMessage);
    }

    public void clickLogout() {
        click(logoutButton);
    }

    public boolean isDashboardDisplayed() {
        return isElementDisplayed(welcomeMessage);
    }
}
```

### Available BasePage methods

| Method | Description |
|--------|-------------|
| `click(By locator)` | Waits for element to be clickable, then clicks |
| `typeText(By locator, String text)` | Clears field and types text |
| `getText(By locator)` | Returns visible text of element |
| `getAttribute(By locator, String attr)` | Returns attribute value |
| `isElementDisplayed(By locator)` | Returns true/false without throwing exception |
| `isElementSelected(By locator)` | Returns true/false for checkboxes/radio buttons |
| `navigateToURL(String url)` | Navigates to the given URL |
| `getCurrentURL()` | Returns current page URL |
| `getPageTitle()` | Returns current page title |
| `waitForUrlContains(String text)` | Waits until URL contains the given text |
| `scrollToElement(By locator)` | Scrolls element into view |
| `jsClick(By locator)` | Clicks using JavaScript (for hidden/overlapping elements) |

---

## Writing a New Test

Create a new file under `src/test/java/com/hydra/tests/`:

```java
package com.hydra.tests;

import com.hydra.base.BaseTest;
import com.hydra.pages.DashboardPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class DashboardTest extends BaseTest {

    @Test(description = "Dashboard should be visible after login", priority = 1)
    public void testDashboardDisplayed() {
        DashboardPage dashboardPage = new DashboardPage(driver);
        dashboardPage.navigateToURL("https://your-app.com/dashboard");

        Assert.assertTrue(dashboardPage.isDashboardDisplayed(),
                "Dashboard should be displayed");
    }

    @Test(description = "Logout should redirect to login page", priority = 2)
    public void testLogout() {
        DashboardPage dashboardPage = new DashboardPage(driver);
        dashboardPage.navigateToURL("https://your-app.com/dashboard");
        dashboardPage.clickLogout();

        Assert.assertTrue(dashboardPage.getCurrentURL().contains("login"),
                "Should redirect to login page after logout");
    }
}
```

Then add it to `testng.xml`:
```xml
<test name="Dashboard Tests">
    <classes>
        <class name="com.hydra.tests.DashboardTest" />
    </classes>
</test>
```

---

## Logs and Screenshots

### Logs
Automatically written to the `logs/` folder after every run:

| File | Contents |
|------|----------|
| `logs/test_execution.log` | All log messages (DEBUG and above) |
| `logs/test_errors.log` | ERROR level messages only |
| `logs/test_rolling.log` | Rolling log — rotates daily or at 10MB |

### Screenshots
Automatically captured on test failure and saved to `screenshots/` with the format:
```
screenshots/testMethodName_1234567890_28-03-2026_13-04-57.png
```

### TestNG Reports
Generated at `target/surefire-reports/` after each run. Open `index.html` in a browser to view.

---

## Test Suite Structure

`testng.xml` defines which tests run:

```xml
<suite name="Hydra Hybrid Framework Test Suite">

    <test name="Google Search Tests">   <!-- testGooglePageTitle -->
    <test name="Login Page Tests">      <!-- testLoginPageDisplay, testSuccessfulLogin, testLoginWithInvalidCredentials -->
    <test name="Smoke Tests">           <!-- testLoginPageDisplay only -->

</suite>
```

**Currently active tests (5 total):**

| Test Class | Method | Description |
|------------|--------|-------------|
| GoogleSearchTest | `testGooglePageTitle` | Verifies Google page title contains "Google" |
| LoginPageTest | `testLoginPageDisplay` | Verifies login form is visible |
| LoginPageTest | `testSuccessfulLogin` | Login with valid credentials, verify redirect |
| LoginPageTest | `testLoginWithInvalidCredentials` | Login with bad credentials, verify error |
| LoginPageTest (Smoke) | `testLoginPageDisplay` | Smoke check — login page loads |

---

## Troubleshooting

### `PKIX path building failed` (SSL error)
Corporate certificate not trusted by Java. Follow the [Setup on Corporate Network](#setup-on-corporate-network) steps.

### `session not created: ChromeDriver only supports Chrome version X`
Chrome was updated but WebDriverManager cached an old driver. Delete the cached driver:
```bash
rm -rf ~/.cache/selenium
```
Then re-run — WebDriverManager will download the correct version automatically.

### Tests fail with `TimeoutException`
The page took too long to respond. Increase timeouts in `config.properties`:
```properties
explicit.wait=30
pageload.wait=60
```

### Screenshots not saved
Ensure the `screenshots/` directory is writable. The framework creates it automatically, but check folder permissions if it fails.

### IntelliJ shows red imports after opening
Click the Maven refresh button (top-right of Maven panel) or go to **File → Invalidate Caches → Restart**.

---

## Framework Limitations (Known)

The following features are planned but not yet implemented:

- HTML test reports (Allure / ExtentReports)
- Thread-safe WebDriver for parallel execution
- Retry on flaky test failure
- Reading test credentials from external config instead of hardcoding

---

## Version

| Version | Date | Notes |
|---------|------|-------|
| 1.0.0 | March 2026 | Initial release — POM structure, Login + Google tests, Log4j2, Screenshot on failure |
