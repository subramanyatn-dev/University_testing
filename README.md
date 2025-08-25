# University Student Registration Form - BDD Test Automation

## Table of Contents
1. Overview
2. Scope & Objectives
3. Features
4. Tech Stack
5. Project Structure
6. Scenario Tag Mapping
7. Setup
8. Running Tests
9. Configuration & System Properties
10. Data-Driven Testing (Excel)
11. Reports (Cucumber & TestNG)
12. Extending the Framework
13. Troubleshooting
14. Suggested .gitignore
15. Roadmap / Improvements
16. License
17. Author

## 1. Overview
BDD test automation framework validating a University Student Registration form. Implements Cucumber (Gherkin) + TestNG + Selenium WebDriver using Page Object Model (POM) and Excel-based data support.

## 2. Scope & Objectives
- Validate mandatory field errors (negative scenarios).
- Validate successful submission (positive path).
- Provide readable business-facing specifications (SCRUM-10 … SCRUM-15).
- Produce HTML execution evidence for grading/review.

## 3. Features
- BDD with tagged scenarios (@SCRUM-*).
- Page Object Model abstraction.
- Reusable DriverFactory for browser setup.
- Excel test data ingestion (Apache POI).
- Cucumber HTML + TestNG Surefire reports.
- Easy tag-based selective execution.
- Extensible for parallel runs & JSON/JUnit reporting.

## 4. Tech Stack
| Layer | Tool |
|-------|------|
| Language | Java |
| Build | Maven |
| BDD | Cucumber (io.cucumber) |
| Runner | TestNG (AbstractTestNGCucumberTests) |
| UI Automation | Selenium WebDriver |
| Data Source | Excel (Apache POI) |
| Reporting | Cucumber HTML, TestNG (Surefire) |

## 5. Project Structure
```
src
├── main
│   └── java
│       ├── pages
│       │   ├── LoginPage.java
│       │   └── StudentRegistrationPage.java
│       └── utils
│           ├── DriverFactory.java
│           └── ExcelUtil.java
└── test
    ├── java
    │   ├── hooks
    │   │   └── Hooks.java
    │   ├── runners
    │   │   └── TestRunner.java
    │   └── stepdefs
    │       └── StudentRegistrationSteps.java
    └── resources
        ├── data
        │   └── RegistrationData.xlsx
        └── features
            └── StudentRegistration.feature
pom.xml
testng.xml
README.md
```

## 6. Scenario Tag Mapping
| Tag | Purpose |
|-----|---------|
| @SCRUM-10 | Submit empty form (all required field errors) |
| @SCRUM-11 | Missing some mandatory inputs |
| @SCRUM-12 | SSLC Mark field validation (blank / numeric) |
| @SCRUM-13 | Gender selection omission |
| @SCRUM-14 | Photo upload validation |
| @SCRUM-15 | Full valid submission (happy path) |

## 7. Setup
Prerequisites:
- Java JDK 11+ (8+ if dependencies compatible)
- Maven 3.8+
- Chrome (default) / other browser if supported
- Stable internet for dependency download

Clone:
```
git clone https://github.com/subramanyatn-dev/University_testing.git
cd University_testing
```

Dependency warm-up:
```
mvn -q dependency:resolve
```

## 8. Running Tests
Run all:
```
mvn clean test
```

Single tag:
```
mvn test -Dcucumber.filter.tags="@SCRUM-13"
```

Multiple (OR):
```
mvn test -Dcucumber.filter.tags="@SCRUM-10 or @SCRUM-11"
```

Include + exclude:
```
mvn test -Dcucumber.filter.tags="@SCRUM-15 and not @SCRUM-14"
```

Browser override (if implemented in DriverFactory):
```
mvn test -Dbrowser=chrome
mvn test -Dbrowser=firefox
```

Headless example (if supported):
```
mvn test -Dbrowser=chrome -Dheadless=true
```

## 9. Configuration & System Properties
Typical system properties you can wire in DriverFactory:
| Property | Example | Purpose |
|----------|---------|---------|
| browser | chrome | Choose browser |
| headless | true | Enable headless mode |
| baseUrl | https://example.com | Target environment |

Add retrieval in DriverFactory:
```
System.getProperty("browser", "chrome");
```

## 10. Data-Driven Testing (Excel)
File: `src/test/resources/data/RegistrationData.xlsx`

Workflow:
1. ExcelUtil opens workbook via ClassLoader stream.
2. Retrieve cell values keyed by sheet/row/column.
3. Inject into step definitions (e.g., fill form fields).
4. Extend by mapping a row to a POJO for cleaner code.

Enhancements (future):
- Convert to Scenario Outline using Examples generated at runtime.
- Add caching to avoid reopening workbook per step.

## 11. Reports

### Cucumber HTML
Location:
```
target/cucumber-html-reports
```
Open on macOS:
```
open target/cucumber-html-reports/index.html
```
(If index not present, open overview-features.html.)

### TestNG (Surefire)
Location:
```
target/surefire-reports
```
Key files:
- `emailable-report.html`
- `testng-results.xml`
- Per-class HTML summaries

### Adding JSON/JUnit (Optional)
Edit `@CucumberOptions(plugin={ ... })` to include:
```
"json:target/cucumber-report.json",
"junit:target/cucumber-report.xml"
```
Use JSON/JUnit in CI dashboards or aggregators.

### Published Report (Temporary)
With `publish = true`, console prints a sharing URL after run.

## 12. Extending the Framework
New scenario steps:
1. Add scenario + tag in `StudentRegistration.feature`.
2. Implement step signatures in `StudentRegistrationSteps.java`.
3. Add any new elements in relevant Page Object.
4. Re-run `mvn test -Dcucumber.filter.tags="@YourTag"`.

New page:
1. Create class under `pages/`.
2. Add locators + interaction methods.
3. Instantiate in steps or via dependency pattern.

## 13. Troubleshooting

| Issue | Cause | Resolution |
|-------|-------|------------|
| NoSuchElementException | Element not ready | Add explicit wait |
| StaleElementReferenceException | DOM refreshed | Re-locate after action |
| Path / Excel not found | Wrong classpath | Ensure resource under test/resources |
| WebDriver not starting | Driver mismatch | Use WebDriverManager (if added) |
| Tags ignored | Typo in tag expression | Verify exact tag string |

## 14. Suggested .gitignore
(If not already configured)
```
target/
.DS_Store
.idea/
*.iml
*.log
```

## 15. Roadmap / Improvements
- Parallel execution (thread-safe page objects).
- Allure or Extent advanced reporting.
- Retry logic for flaky interactions.
- Environment property files (dev/qa/prod).
- Dockerized Selenium Grid support.
- Central logging (SLF4J + Logback).
- Improved data binding (POJO mapping of Excel rows).

## 16. License
MIT License (see LICENSE file if present).

## 17. Author
Subramanya Thottimane Nagaprasad
