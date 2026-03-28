# Testsigma BDD Framework

Production-ready **Maven + Cucumber 7 + Selenium 4 + TestNG** BDD framework,
built for direct integration with **Testsigma**.

---

## Project Structure

```
testsigma-bdd-framework/
├── pom.xml                                     ← Maven dependencies & build config
├── testng.xml                                  ← TestNG suite (Smoke + Regression)
├── .github/workflows/ci.yml                    ← GitHub Actions CI with Testsigma upload
│
├── src/test/
│   ├── java/com/testsigma/bdd/
│   │   ├── runners/
│   │   │   ├── SmokeTestRunner.java            ← Runs @smoke scenarios
│   │   │   └── RegressionTestRunner.java       ← Runs @regression scenarios
│   │   ├── hooks/
│   │   │   └── Hooks.java                      ← @Before/@After: driver init + screenshots
│   │   ├── pages/
│   │   │   ├── BasePage.java                   ← Common POM actions (click, type, wait)
│   │   │   ├── LoginPage.java
│   │   │   ├── DashboardPage.java
│   │   │   ├── CartPage.java
│   │   │   └── CheckoutPage.java
│   │   ├── stepdefinitions/
│   │   │   ├── LoginStepDefinitions.java
│   │   │   ├── DashboardStepDefinitions.java
│   │   │   └── CartStepDefinitions.java
│   │   └── utils/
│   │       ├── DriverManager.java              ← ThreadLocal WebDriver (parallel-safe)
│   │       ├── ConfigManager.java              ← Reads config.properties + -D overrides
│   │       ├── WaitUtils.java                  ← Explicit wait wrappers
│   │       ├── ScreenshotUtils.java            ← Failure screenshots + Cucumber attach
│   │       └── ScenarioContext.java            ← PicoContainer shared state
│   │
│   └── resources/
│       ├── features/
│       │   ├── login/Login.feature             ← Login BDD scenarios
│       │   ├── dashboard/Dashboard.feature     ← Products page scenarios
│       │   └── search/Cart.feature             ← Cart + checkout scenarios
│       ├── config/
│       │   └── config.properties               ← URLs, browser, timeouts, API keys
│       ├── cucumber.properties                 ← Cucumber plugin config
│       ├── extent.properties                   ← ExtentReports adapter config
│       └── log4j2.xml                          ← Logging config
```

---

## Prerequisites

| Tool | Version |
|------|---------|
| Java JDK | 11+ |
| Maven | 3.8+ |
| Chrome / Firefox / Edge | Latest |

---

## Quick Start

### 1. Clone / Import

```bash
git clone <your-repo-url>
cd testsigma-bdd-framework
```

### 2. Update config

Edit `src/test/resources/config/config.properties`:

```properties
# Point to your application
base.url.staging=https://www.saucedemo.com

# Browser: chrome | firefox | edge
browser=chrome
headless=false
```

### 3. Run Smoke Tests

```bash
mvn clean test -Dtags="@smoke"
```

### 4. Run Regression Tests

```bash
mvn clean test -Dtags="@regression"
```

### 5. Run with overrides (CI-style)

```bash
mvn clean test \
  -Dbrowser=chrome \
  -Denv=staging \
  -Dheadless=true \
  -Dcucumber.filter.tags="@smoke"
```

---

## Integrating with Testsigma

### Option A — GitHub Repository Connection (Recommended)

1. Push this project to your GitHub repo.
2. In Testsigma: **Settings → Integrations → GitHub** → connect your repo.
3. Go to **Test Plans → Create Plan → Select "Hybrid" or "Custom"**.
4. Point to your repo, branch `main`, and set the Maven command:
   ```
   mvn clean test -Dheadless=true -Dcucumber.filter.tags="@smoke"
   ```
5. Testsigma will execute and pull JUnit XML results from `target/cucumber-reports/`.

### Option B — CI Upload via REST API

After your pipeline runs, upload results automatically:

```bash
curl -X POST "https://app.testsigma.com/api/v1/test_plan_results" \
  -H "Authorization: Bearer YOUR_TESTSIGMA_API_KEY" \
  -H "Content-Type: application/json" \
  -d '{
    "testPlanId": "YOUR_TEST_PLAN_ID",
    "buildNo": "1.0.0"
  }'
```

Get your API key from: **Testsigma → Settings → API Keys**

### Option C — Testsigma Agent (Local Execution)

1. Download and install the **Testsigma Agent** from your dashboard.
2. Start the agent: `./start.sh` (Mac/Linux) or `start.bat` (Windows).
3. In Testsigma: **Test Plans → Add Machine → Local Agent**.
4. Run the test plan — the agent picks up your local Chrome/browser.

---

## Reports

| Report | Location |
|--------|----------|
| Cucumber HTML | `target/cucumber-reports/smoke/cucumber.html` |
| Cucumber JSON | `target/cucumber-reports/smoke/cucumber.json` |
| JUnit XML (for Testsigma) | `target/cucumber-reports/smoke/cucumber.xml` |
| ExtentReports | `target/extent-reports/index.html` |
| Screenshots | `target/screenshots/` |
| Logs | `target/logs/test-execution.log` |

---

## Tags Reference

| Tag | Purpose |
|-----|---------|
| `@smoke` | Critical path tests |
| `@regression` | Full regression suite |
| `@login` | Login module |
| `@dashboard` | Dashboard/products module |
| `@cart` | Cart and checkout module |
| `@negative` | Negative/error scenarios |
| `@data-driven` | Scenario outline tests |

---

## Parallel Execution

Parallel mode is enabled via TestNG's `@DataProvider(parallel = true)` in the runners.
Set thread count in `testng.xml`:

```xml
<suite ... parallel="methods" thread-count="4">
```

The `DriverManager` uses `ThreadLocal<WebDriver>` — fully thread-safe.

---

## Adding New Features

1. Create `src/test/resources/features/<module>/YourFeature.feature`
2. Add step definitions in `src/test/java/.../stepdefinitions/YourStepDefinitions.java`
3. Add page objects in `src/test/java/.../pages/YourPage.java`
4. Tag scenarios with `@smoke` or `@regression` as needed
5. Push to GitHub — Testsigma picks up automatically

---

## Configured for Morgan Stanley Environment

`DriverManager.java` includes:
```java
System.setProperty("se.manager.enabled", "false");
```
This disables the Selenium Manager security popup in restricted networks.
