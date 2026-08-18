# AI_Chatbot_Automation
End-to-end QA testing project for an AI chatbot covering manual testing, test cases, bug reporting, and Java Selenium automation.

# 🤖 AI Chatbot — Selenium Automation

> **QA Automation Portfolio Project | Java • Selenium • TestNG • Maven**

## ⚡ Recruiter Snapshot

| Area | What I implemented |
|---|---|
| 🧪 UI Automation | Selenium WebDriver + Java |
| 🏗️ Framework | Page Object Model (POM) |
| 🔄 Test Execution | TestNG + Maven |
| 📊 Test Data | JSON-based Data-Driven Testing |
| 🤖 AI Testing | Response, keyword, context & edge-case validation |
| 📸 Evidence | Failure screenshots |
| 📋 Reporting | ExtentReports HTML |
| 🌐 Browsers | Chrome, Firefox, Edge |

## 🎯 What This Project Demonstrates

**Manual QA → Automation QA**

- Converted important chatbot scenarios into automated UI tests.
- Validated user input, chatbot responses, validations and conversation flows.
- Used **POM** to keep locators and test logic maintainable.
- Used **TestNG DataProvider** with external JSON test data.
- Added **explicit waits** for dynamic chatbot responses.
- Captured screenshots on failures and generated an HTML execution report.
- Kept the framework modular with browser/configuration utilities.

## 🧪 Automation Coverage

| ID | Scenario | Type |
|---|---|---|
| AUTO-001 | Verify chatbot launches | Smoke |
| AUTO-002 | Verify message input | Smoke |
| AUTO-003 | Verify message sending | Smoke / Regression |
| AUTO-004 | Verify chatbot response | AI Validation |
| AUTO-005 | Verify empty message validation | Regression |
| AUTO-006 | Verify multiple messages | Regression |
| AUTO-007 | Verify conversation context | AI Validation |
| AUTO-008 | Verify Clear Chat | Regression |
| AUTO-009 | Verify long input handling | AI Validation |
| AUTO-010 | Verify out-of-scope question handling | AI Validation |

## 🏗️ Framework Architecture

```text
                    ┌──────────────────────┐
                    │   ChatbotTest.java   │
                    └──────────┬───────────┘
                               │
                         TestNG Tests
                               │
                    ┌──────────▼───────────┐
                    │   ChatbotPage.java   │
                    │     Page Object      │
                    └──────────┬───────────┘
                               │
                         Selenium WebDriver
                               │
                    ┌──────────▼───────────┐
                    │    Chatbot Web UI    │
                    └──────────────────────┘

Config → WebDriverFactory → DriverManager
Data → JSON → DataProvider → Test
Failure → Screenshot → ExtentReport
```

## 📁 Project Structure

```text
09-Automation/
├── README.md
├── pom.xml
├── testng.xml
└── src/test/
    ├── java/
    │   ├── base/
    │   ├── listeners/
    │   ├── models/
    │   ├── pages/
    │   ├── tests/
    │   └── utils/
    └── resources/
        ├── chatbot-test-data.json
        └── config.properties
```

## 🛠️ Tech Stack

`Java 17` • `Selenium WebDriver` • `TestNG` • `Maven` • `Page Object Model` • `Jackson` • `ExtentReports`

## ▶️ Run Locally

Prerequisites:

- JDK 17+
- Maven
- Chrome / Firefox / Edge
- Chatbot application running locally

Set the application URL in:

```text
src/test/resources/config.properties
```

Run:

```bash
mvn clean test
```

## 📊 Reports

After execution:

```text
test-output/
├── ExtentReport.html
└── screenshots/
```

Maven/TestNG reports:

```text
target/surefire-reports/
```

Generated reports are intentionally excluded from Git using `.gitignore`.

## 🔐 Security

No real company application, confidential project data, credentials or API keys are included. This is a **portfolio demonstration project** created to showcase QA automation skills.

## 👨‍💻 QA Skills Demonstrated

**Manual Testing • UI Automation • Selenium • Java • TestNG • Maven • POM • Data-Driven Testing • AI Response Validation • Defect-Oriented Testing • Test Reporting • Screenshot Evidence • Cross-Browser Setup**

---

**⭐ Quick review:** Start with `ChatbotTest.java`, `ChatbotPage.java`, and `chatbot-test-data.json` to see the automation approach quickly.
