# DemoBlaze Automation Framework

## Overview
This project automates sanity test scenarios for the DemoBlaze application using:

- Selenium WebDriver
- Java
- Maven
- Cucumber BDD
- TestNG
- Apache POI
- Page Object Model (POM)

## Framework Design
The framework follows layered architecture:

- Pages → Web element locators
- Flows → Business logic
- Step Definitions → Cucumber implementation
- Utils → Reusable utilities
- Features → Gherkin scenarios

## Automated Test Scenarios

### Edu_1
Verify DemoBlaze URL launches successfully through Google search.

### Edu_2
Verify homepage welcome content is displayed.

### Edu_3
Verify successful user signup and existing user validation.

### Edu_4
Verify valid username entry in signup form.

## Features Implemented

- Page Factory Design Pattern
- Explicit Waits
- Reusable Utilities
- Logging using SLF4J
- Externalized Test Data using Apache POI
- Scenario Outline & Parameterization
- Alert Handling
- Google Search Navigation
- Maven Build Management
- TestNG Execution
- Cucumber Reporting

## Run Framework

Execute using:

```bash
mvn test