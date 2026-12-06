# TestNG Assignment – Sauce Demo Test Automation

![Java](https://img.shields.io/badge/Java-24-orange)
![Selenium](https://img.shields.io/badge/Selenium-4.34.0-green)
![TestNG](https://img.shields.io/badge/TestNG-7.11.0-red)
![Maven](https://img.shields.io/badge/Build-Maven-blue)

End-to-end UI test automation for the [Sauce Demo](https://www.saucedemo.com/) e-commerce demo site, built with **Selenium WebDriver**, **TestNG** and **Maven**.

The suite walks through a complete shopping journey in a single ordered flow: logging in, verifying the menu and inventory items, working with the cart, validating the checkout form (invalid and valid input), and finishing with order completion and logout.

---

## Tech Stack

| Tool | Version | Purpose |
|------|---------|---------|
| Java | 24 | Programming language |
| Selenium WebDriver | 4.34.0 | Browser automation |
| TestNG | 7.11.0 | Test framework, ordering and suite execution |
| Maven | 3.9.9 | Build and dependency management |
| SLF4J + Logback | 2.0.13 / 1.5.13 | Logging (removes the "No SLF4J providers" warning) |

---

## Test Scenarios

All tests live in `com.saucedemo.ShoppingCartVerification` and run in the order defined in `testng.xml` (`preserve-order="true"`):

| # | Test method | What it verifies |
|---|-------------|------------------|
| 1 | `getTitle` | The application loads and the page title is correct |
| 2 | `userLogin` | A valid user can log in |
| 3 | `menuButtonVerification` | The side menu opens and its options are present |
| 4 | `itemOneVerification` | First product details and add-to-cart behaviour |
| 5 | `itemTwoVerification` | Second product details and add-to-cart behaviour |
| 6 | `yourCartPage` | The cart shows the expected items |
| 7 | `checkoutPageInvalidScenario` | Checkout form validation with invalid or missing data |
| 8 | `checkoutPageValidScenario` | Checkout proceeds with valid customer information |
| 9 | `overViewPage` | The order overview page shows correct item and summary details |
| 10 | `checkoutCompletePage` | The order confirmation page is displayed |
| 11 | `logOut` | The user can log out successfully |

> The tests are dependent and run sequentially, so a failure early in the flow can affect later steps.

---

## Project Structure

```
TestNG-Assignment
├── src
│   └── test
│       └── java
│           └── com
│               └── saucedemo        # Test classes
├── testng.xml                       # TestNG suite configuration
├── pom.xml                          # Maven dependencies and build config
└── README.md
```

---

## Prerequisites

- **JDK 24** (or update `maven.compiler.source/target` in `pom.xml` to the version you have installed)
- **Apache Maven 3.9+**
- A supported web browser installed (Selenium Manager downloads the matching driver automatically)
- Internet access to reach https://www.saucedemo.com/

Verify your setup:

```bash
java -version
mvn -version
```

---

## Getting Started

**1. Clone the repository**

```bash
git clone https://github.com/ShiranK90/TestNG-Assignment.git
cd TestNG-Assignment
```

**2. Install dependencies**

```bash
mvn clean install -DskipTests
```

---

## Running the Tests

**Run the full suite via Maven (uses `testng.xml`)**

```bash
mvn clean test
```

> `testng.xml` must be wired to Maven's Surefire plugin for `mvn test` to use it. If Maven reports no tests, run the suite from your IDE instead (see below), or add the Surefire plugin with `<suiteXmlFiles>` to `pom.xml`.

**Run from IntelliJ IDEA**

1. Open the project as a Maven project.
2. Right-click `testng.xml` and choose **Run**.

---

## Reports

After a run, TestNG generates its default reports in the `test-output/` folder:

- `index.html` – summary report
- `emailable-report.html` – shareable single-file report
- `testng-results.xml` – raw results

Open `test-output/index.html` in a browser to review results.

---

## Test Data

The tests use the public credentials published on the Sauce Demo login page, for example the `standard_user` account. These are demo credentials intended for practice and are not sensitive.

---

## Possible Improvements

- Introduce the Page Object Model to separate page logic from test logic
- Add explicit waits and a reusable base test class for driver setup/teardown
- Add screenshot capture on test failure
- Add Surefire configuration so `mvn test` runs `testng.xml` directly
- Integrate with a CI pipeline (GitHub Actions)
- Add Allure or ExtentReports for richer reporting

---

## Author

**Shiran Karunasena** – Senior QA / Test Automation Engineer

- LinkedIn: [shiran-karunasena](https://www.linkedin.com/in/shiran-karunasena-702283185/)
- GitHub: [@ShiranK90](https://github.com/ShiranK90)
