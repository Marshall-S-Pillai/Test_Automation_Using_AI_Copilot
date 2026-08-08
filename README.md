# Test Automation Using AI Copilot – SauceDemo (Cucumber + POM + Page Factory)

Ready-to-run **Maven + Selenium 4 + Cucumber 7 + TestNG** framework for SauceDemo login scenarios.

Clone / download → Import into Eclipse → Run. No extra configuration needed for drivers (WebDriverManager handles Chrome & Edge automatically).

---

## Tools & Technologies Involved

| Tool / Library              | Version (approx) | Purpose                                      |
|-----------------------------|------------------|----------------------------------------------|
| **Java JDK**                | 11 or 17+        | Runtime                                      |
| **Eclipse IDE**             | Latest           | Development & execution                      |
| **Maven**                   | 3.8+             | Build & dependency management                |
| **Selenium WebDriver**      | 4.27.0           | Browser automation                           |
| **WebDriverManager**        | 5.9.2            | Auto-download Chrome/Edge drivers            |
| **Cucumber**                | 7.20.1           | BDD (Feature files + Step Definitions)       |
| **TestNG**                  | 7.10.2           | Test runner & assertions                     |
| **Page Object Model + Page Factory** | –         | Clean maintainable page classes              |
| **Apache Commons IO**       | 2.16.1           | Screenshot file handling                     |
| **Chrome / Edge browser**   | Latest           | Target browsers                              |

---

## Project Structure

```
Test_Automation_Using_AI_Copilot/
├── pom.xml
├── testng.xml
├── README.md
├── screenshots/                          ← Screenshots saved here at runtime
└── src/
    ├── main/java/com/saucedemo/
    │   ├── pages/
    │   │   └── LoginPage.java            ← Page Object (Page Factory)
    │   └── utilities/
    │       └── BaseClass.java            ← Browser launch + Screenshot utility
    └── test/
        ├── java/com/saucedemo/
        │   ├── runners/
        │   │   └── TestRunner.java       ← Cucumber + TestNG Runner
        │   └── stepdefinitions/
        │       └── LoginSteps.java       ← Step Definitions + @Before/@After
        └── resources/features/
            └── Login.feature             ← BDD Feature file
```

---

## Prerequisites (One-time setup)

1. **JDK 11 or higher** installed and `JAVA_HOME` set.
2. **Eclipse IDE** (Eclipse IDE for Enterprise Java and Web Developers recommended).
3. **Maven** installed (or use the Maven embedded in Eclipse).
4. **Google Chrome** and/or **Microsoft Edge** installed.
5. (Optional) Eclipse plugins:
   - Cucumber Eclipse Plugin
   - TestNG for Eclipse

---

## How to Run in Eclipse (Step-by-step)

### 1. Download / Clone the project
```bash
git clone https://github.com/Marshall-S-Pillai/Test_Automation_Using_AI_Copilot.git
```
Or download the ZIP from GitHub and extract it.

### 2. Import into Eclipse
1. Open Eclipse → **File → Import…**
2. Select **Maven → Existing Maven Projects** → Next
3. Browse to the project root folder (the one containing `pom.xml`)
4. Ensure the project is selected → **Finish**
5. Wait for Maven to download all dependencies (check Progress view)

### 3. Run the tests

**Option A – Run via Test Runner (Recommended)**
1. Expand `src/test/java` → `com.saucedemo.runners`
2. Right-click **TestRunner.java**
3. **Run As → TestNG Test**

**Option B – Run via Maven**
1. Right-click project → **Run As → Maven test**
   or open Terminal in Eclipse and run:
   ```bash
   mvn clean test
   ```

**Option C – Run on Edge browser**
```bash
mvn clean test -Dbrowser=edge
```

### 4. View Results
- Console output shows scenario status.
- HTML report: `target/cucumber-reports/cucumber-html-report.html`
- Screenshots automatically saved under `screenshots/` folder (Before & After each scenario).

---

## Test Scenarios Covered

| Tag            | Scenario                              | Expected Result                          |
|----------------|---------------------------------------|------------------------------------------|
| `@ValidLogin`  | Login with valid credentials          | Navigate to Products page                |
| `@InvalidLogin`| Login with invalid credentials        | Error message + stay on login page       |
| `@LockedUser`  | Login with locked_out_user            | “this user has been locked out” error    |

Default tag filter in Runner: `@Login` (runs all three).

---

## Browser Support

- **Chrome** (default)
- **Edge**

Switch browser via system property:
```bash
mvn clean test -Dbrowser=edge
```
or set in Eclipse Run Configuration → Arguments → VM arguments:
```
-Dbrowser=edge
```

---

## Screenshots Requirement

As per assignment instructions, screenshots are automatically taken:
- **@Before** → after browser launch (named `Before_<ScenarioName>_timestamp.png`)
- **@After**  → before browser close (named `After_<ScenarioName>_timestamp.png`)

All screenshots land in the `screenshots/` folder at project root.

---

## Useful Commands

```bash
# Run all tests (Chrome)
mvn clean test

# Run on Edge
mvn clean test -Dbrowser=edge

# Run only Smoke / Valid login
mvn clean test -Dcucumber.filter.tags="@Smoke"

# Skip tests, just compile
mvn clean compile
```

---

## Assignment Context

This project fulfills the requirements described in the original assignment:

- **Framework**: Cucumber + POM + Page Factory + Maven
- Packages: `pages`, `utilities`, `stepdefinitions`, `runners`, `features`
- Scenarios: Valid login + Invalid login (+ Locked user bonus)
- Base class methods: `launchChrome()`, `launchEdge()`, `takeScreenshot()`
- Screenshots taken in Before & After hooks

---

## Author

**Marshall S. Pillai**  
GitHub: [Marshall-S-Pillai](https://github.com/Marshall-S-Pillai)

---

Happy Testing!
