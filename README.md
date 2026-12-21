# Java REST Assured API Automation Framework

A Java-based REST API automation framework built using **Rest Assured, TestNG, Maven and Jackson**. This project demonstrates reusable API automation architecture, configuration management, request specifications, CRUD operations, response validation and test cleanup.

## Project Overview

This framework automates end-to-end API scenarios against the [Restful Booker API](https://restful-booker.herokuapp.com/apidoc/index.html).

### Key Features

- Reusable Rest Assured request specification.
- API client layer for endpoint interactions.
- Centralized configuration management.
- Request and response POJO serialization/deserialization using Jackson.
- Authentication token generation.
- HTTP connection and response timeout configuration.
- Request and response logging when Rest Assured validation fails.
- TestNG-based test execution and assertions.
- End-to-end booking CRUD lifecycle validation.
- Cleanup logic to remove test data when a test fails.

## Technology Stack

| Technology | Purpose |
|---|---|
| Java 17 | Programming language |
| Rest Assured | REST API automation |
| TestNG | Test execution and assertions |
| Maven | Build and dependency management |
| Jackson | JSON serialization and deserialization |

## Project Architecture

```text
java-rest-assured-testing-api-automation/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── io/github/subbu_kongani_dev/api/
│   │   │       ├── client/
│   │   │       │   ├── AuthClient.java
│   │   │       │   └── BookingClient.java
│   │   │       │
│   │   │       ├── config/
│   │   │       │   └── Config.java
│   │   │       │
│   │   │       ├── model/
│   │   │       │   ├── AuthRequest.java
│   │   │       │   ├── AuthResponse.java
│   │   │       │   ├── Booking.java
│   │   │       │   ├── BookingDates.java
│   │   │       │   └── CreateBookingResponse.java
│   │   │       │
│   │   │       └── spec/
│   │   │           └── RequestSpecFactory.java
│   │   │
│   │   └── resources/
│   │       └── config.properties
│   │
│   └── test/
│       ├── java/
│       │   └── io/github/subbu_kongani_dev/api/
│       │       ├── base/
│       │       │   └── BaseApiTest.java
│       │       │
│       │       └── tests/
│       │           └── BookingCrudE2ETest.java
│       │
│       └── resources/
│           └── testng.xml
│
├── .gitignore
├── pom.xml
└── README.md
```

## Prerequisites

- Java JDK 17 or later
- Apache Maven
- Git

Verify your installations:

```bash
java -version
mvn -version
git --version
```

## Clone the Repository

```bash
git clone <YOUR_GITHUB_REPOSITORY_URL>
cd java-rest-assured-testing-api-automation
```

## Execute Tests

Run the complete test suite:

```bash
mvn clean test
```

## Current End-to-End Scenario

The booking CRUD test validates the following workflow:

1. Generate authentication token.
2. Create a booking using POST.
3. Retrieve booking details using GET.
4. Update booking details using PUT.
5. Partially update booking details using PATCH.
6. Delete the booking using DELETE.
7. Verify the deleted booking is no longer accessible.
8. Clean up test data if the test fails before deletion.

## Configuration

Application configuration is maintained in:

```text
src/main/resources/config.properties
```

The framework supports configuration overrides through system properties and environment variables.

The current configuration targets the Restful Booker demo API.

## Test Execution

TestNG test execution is configured through:

```text
src/test/resources/testng.xml
```

Maven Surefire executes the TestNG suite during:

```bash
mvn clean test
```

## Future Enhancements

- Data-driven API testing.
- JSON Schema validation.
- Negative and boundary test scenarios.
- Reusable assertion utilities.
- Environment-specific configuration.
- Maven formatting and static code analysis.
- GitHub Actions CI pipeline.
- Allure test reporting.
- API contract testing.

## Author

**Subramanyam Kongani**

Java | Rest Assured | TestNG | API Automation | Quality Engineering