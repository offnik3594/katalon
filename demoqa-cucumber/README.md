# DemoQA Cucumber Java Project
This project contains a Java + Cucumber BDD framework for https://demoqa.com with 10 test scenarios (feature files).

## Structure
- `src/test/java` - step definitions, runners, page objects
- `src/test/resources/features` - feature files (10)
- Uses Maven, Selenium, WebDriverManager, JUnit, Cucumber

## Run tests
From project root:
```
mvn test
```

Note: Chrome browser must be installed. WebDriverManager will download the appropriate driver automatically.
