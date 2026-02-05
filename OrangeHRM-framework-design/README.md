```markdown
# OrangeHRM Test Automation Framework

A Selenium-based test automation framework for OrangeHRM application, developed as part of my QA Automation Internship.

## About

This project is a smoke test automation framework for the [OrangeHRM](https://opensource-demo.orangehrmlive.com) application. It follows the Page Object Model (POM) design pattern and implements best practices for test automation with Selenium WebDriver and Java.

The framework was developed as part of my QA Automation Internship to demonstrate skills in:
- Test automation architecture design
- Page Object Model implementation
- Secure credential management
- Maven project configuration
- TestNG test framework

## Technologies Used

- **Java** - JDK 25.0.2 LTS
- **Selenium WebDriver** - 4.16.1
- **TestNG** - 7.8.0
- **Maven** - Build and dependency management
- **WebDriverManager** - 5.6.2 (Automatic driver management)
- **dotenv-java** - 3.0.0 (Environment variables management)


## Prerequisites

Before you begin, ensure you have the following installed:

- **Java Development Kit (JDK)** - Version 25.0.2 LTS or higher
  - Download from: [Oracle Java Downloads](https://www.oracle.com/java/technologies/downloads/)
  - Verify installation: `java -version`
- **Google Chrome** - Latest version (or Firefox/Edge if configured)
## Installation & Setup

### 1. Clone the Repository

```bash
git clone https://github.com/amilatucovic/orangehrm-selenium-java.git
cd OrangeHRM-framework-design
```

### 2. Configure Environment Variables

The project uses `.env` file for secure credential management. **Never commit the `.env` file to version control.**

**Step 1:** Copy the example file
```bash
cp .env.example .env
```

**Step 2:** Edit `.env` file and fill in your credentials

**Note:** The `.env.example` file is provided as a template. Use it to understand the required configuration format.

### 3. Install Dependencies

```bash
mvn clean install
```

This will download all required dependencies specified in `pom.xml`.

## ▶Running Tests

### Run All Tests

```bash
mvn clean test
```

### Run Specific Test Suite

```bash
mvn test -DsuiteXmlFile=testng.xml
```

### Run from IDE

1. Right-click on `testng.xml`
2. Select **Run 'testng.xml'**

Or right-click on any test class/method and select **Run**

## Configuration

### Browser Configuration

By default, the framework uses **Chrome** browser. To change the browser, add the following to your `.env` file:

```properties
BROWSER=chrome   # Options: chrome, firefox, edge
```
## License

This project was created for educational purposes as part of my Quality Assurance Automation Internship.

## Author

**Amila Tucović**
- GitHub: [@amilatucovic](https://github.com/amilatucovic)
---

⭐ If you find this project helpful or interesting, please consider giving it a star!
---
