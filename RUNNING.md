# ▶ Run the Automation

1. Install Java 17+ and Maven.
2. Start the chatbot application locally.
3. Update `src/test/resources/config.properties`.
4. From `09-Automation`, run:

```bash
mvn clean test
```

Reports:
- `test-output/ExtentReport.html`
- `test-output/screenshots/`
- `target/surefire-reports/`

**Note:** Update the locators in `ChatbotPage.java` if your chatbot HTML uses different IDs/classes. CI/CD is intentionally not included.
