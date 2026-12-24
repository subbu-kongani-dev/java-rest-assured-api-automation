# 🚀 Java REST Assured API Automation Framework

<p align="center">

**A maintainable, reusable and scalable REST API automation framework built with Java, Rest Assured and TestNG.**

<br/>

![Java](https://img.shields.io/badge/Java-17%2B-orange?logo=openjdk)
![Rest Assured](https://img.shields.io/badge/Rest%20Assured-5.5.6-brightgreen)
![TestNG](https://img.shields.io/badge/TestNG-7.11.0-red)
![Maven](https://img.shields.io/badge/Maven-3.9.11-blue?logo=apachemaven)
![Jackson](https://img.shields.io/badge/Jackson-JSON-yellow)
![API Automation CI](https://github.com/subbu-kongani-dev/java-rest-assured-api-automation/actions/workflows/api-automation.yml/badge.svg?branch=main)

</p>

---

## 📌 Overview

This repository demonstrates a Java-based REST API automation framework designed with maintainability, reusability and clean architecture in mind.

The framework automates end-to-end API scenarios against the [Restful Booker API](https://restful-booker.herokuapp.com/apidoc/index.html).

It demonstrates practical API automation engineering concepts, including:

- Reusable API client architecture.
- Centralized request specification management.
- Configurable environment and HTTP settings.
- JSON serialization and deserialization using Jackson.
- Authentication and secured API operations.
- HTTP response validation.
- Test lifecycle management using TestNG.
- Test data cleanup and failure handling.
- Automated CI execution using GitHub Actions.

**Objective:** Demonstrate practical Java API automation engineering, framework design and quality engineering best practices.

## ✨ Key Features

| Feature | Description |
|---|---|
| 🔌 API Client Layer | Dedicated clients for authentication and booking operations |
| ⚙️ Configuration Management | Centralized configuration with environment and JVM overrides |
| 📦 POJO Models | Strongly typed request and response models using Jackson |
| 🔐 Authentication | Dynamic authentication token generation |
| 🌐 Request Specification | Reusable HTTP configuration and common headers |
| ⏱️ Timeout Management | Configurable connection and response timeouts |
| 📝 Conditional Logging | Request and response logging when Rest Assured validation fails |
| 🧪 TestNG Integration | Test execution and assertion management |
| 🔄 CRUD Validation | Complete booking lifecycle validation |
| 🧹 Test Cleanup | Attempts to remove test-created data when execution fails |
| 📦 Maven Wrapper | Consistent Maven execution without a separate Maven installation |
| 🚀 GitHub Actions CI | Automated test execution on pushes and pull requests |

## 🛠️ Technology Stack

| Technology | Version | Responsibility |
|---|---|---|
| Java | 17+ | Programming language |
| Rest Assured | 5.5.6 | REST API automation |
| TestNG | 7.11.0 | Test execution and assertions |
| Maven | 3.9.11 | Build and dependency management |
| Jackson | 2.18.3 | JSON serialization and deserialization |
| GitHub Actions | GitHub-hosted | Continuous integration |

## 🏗️ Framework Architecture

The framework follows a layered structure to separate configuration, request construction, API interactions, data models and test execution.

### High-level architecture

```mermaid
flowchart TD
    A["🧪 Test Layer<br/>BookingCrudE2ETest"] --> B["🏗️ Base Test Layer<br/>BaseApiTest"]
    B --> C["🔌 API Client Layer<br/>AuthClient / BookingClient"]
    C --> D["⚙️ Request Specification<br/>RequestSpecFactory"]
    D --> E["🌐 Restful Booker API"]

    F["📦 Model Layer<br/>Request and Response POJOs"] <--> C
    G["⚙️ Configuration Layer<br/>Config / config.properties"] --> D
    G --> C

    style A fill:#dbeafe,stroke:#2563eb,color:#172554
    style B fill:#e0e7ff,stroke:#4f46e5,color:#1e1b4b
    style C fill:#dcfce7,stroke:#16a34a,color:#14532d
    style D fill:#fef3c7,stroke:#d97706,color:#78350f
    style E fill:#fce7f3,stroke:#db2777,color:#831843
    style F fill:#ede9fe,stroke:#7c3aed,color:#3b0764
    style G fill:#cffafe,stroke:#0891b2,color:#164e63
```

### Project structure

```text
java-rest-assured-testing-api-automation/
│
├── .github/
│   └── workflows/
│       └── api-automation.yml
│
├── .mvn/
│   └── wrapper/
│       └── maven-wrapper.properties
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
├── mvnw
├── mvnw.cmd
├── pom.xml
└── README.md
```

### Component responsibilities

| Component | Responsibility |
|---|---|
| `client` | Encapsulates API endpoint interactions |
| `config` | Loads and resolves framework configuration |
| `model` | Represents API request and response payloads |
| `spec` | Builds reusable Rest Assured request specifications |
| `base` | Provides common test initialization |
| `tests` | Contains end-to-end API test scenarios |
| `resources` | Maintains configuration and TestNG suite definitions |
| `.github/workflows` | Defines automated GitHub Actions CI execution |

## 🔄 Implemented API Workflow

The current end-to-end test validates a complete booking lifecycle.

### CRUD execution flow

```mermaid
flowchart TD
    A(["Start Test"]) --> B["Generate Authentication Token"]
    B --> C["POST - Create Booking"]
    C --> D{"Booking Created?"}
    D -->|Yes| E["Capture Booking ID"]
    D -->|No| X(["Test Failure"])
    E --> F["GET - Retrieve Booking"]
    F --> G["Validate Booking Details"]
    G --> H["PUT - Replace Booking"]
    H --> I["Validate Updated Details"]
    I --> J["PATCH - Partial Update"]
    J --> K["Validate Partial Update"]
    K --> L["DELETE - Remove Booking"]
    L --> M["GET - Verify HTTP 404"]
    M --> N(["Test Passed"])
    E -.-> O["Finally Block: Cleanup if Needed"]
    O -.-> P["Attempt Booking Deletion"]

    style A fill:#dbeafe,stroke:#2563eb,color:#172554
    style N fill:#dcfce7,stroke:#16a34a,color:#14532d
    style X fill:#fee2e2,stroke:#dc2626,color:#7f1d1d
    style O fill:#fef3c7,stroke:#d97706,color:#78350f
```

### Implemented scenarios

| Step | HTTP Method | Operation | Expected Status |
|---:|---|---|---:|
| 1 | POST | Create booking | 200 |
| 2 | GET | Retrieve booking | 200 |
| 3 | PUT | Replace booking details | 200 |
| 4 | PATCH | Partially update booking | 200 |
| 5 | DELETE | Delete booking | 201 |
| 6 | GET | Verify deleted booking | 404 |

**Additional validations:**

- Generated booking ID is greater than zero.
- Booking response contains booking details.
- Guest information is validated.
- Updated booking information is validated.
- Partial updates are validated.
- Cleanup is attempted if the test fails before successful deletion.

> Note: These status codes represent the expectations currently implemented in the test class.

## 🚀 Getting Started

### Prerequisites

- Java JDK 17 or later.
- Git.
- Internet connectivity to access the demo API.

Maven installation is not mandatory because the project includes Maven Wrapper.

Verify Java and Git:

```bash
java -version
git --version
```

### Clone the repository

```bash
git clone https://github.com/subbu-kongani-dev/java-rest-assured-api-automation.git

cd java-rest-assured-api-automation
```

### Execute the test suite

**macOS / Linux**

```bash
./mvnw clean test
```

**Windows**

```bash
mvnw.cmd clean test
```

**Using locally installed Maven**

```bash
mvn clean test
```

### Expected execution

```text
[INFO] Tests run: 1, Failures: 0, Errors: 0, Skipped: 0

[INFO] BUILD SUCCESS
```

The exact output depends on the execution environment and API availability.

## ⚙️ Configuration Management

Framework configuration is maintained in:

```text
src/main/resources/config.properties
```

### Default configuration

```properties
environment=qa
base.url=https://restful-booker.herokuapp.com

api.username=admin
api.password=password123

content.type=application/json
accept.type=application/json

connection.timeout=10000
response.timeout=15000
```

### Configuration override strategy

The framework supports the following configuration precedence:

```mermaid
flowchart TD
    A["JVM System Properties"] --> B{"Value Provided?"}
    B -->|Yes| C["Use JVM Property"]
    B -->|No| D["Environment Variables"]
    D --> E{"Value Provided?"}
    E -->|Yes| F["Use Environment Variable"]
    E -->|No| G["config.properties"]
    G --> H{"Value Provided?"}
    H -->|Yes| I["Use Properties Value"]
    H -->|No| J["Use Default Value"]

    style C fill:#dcfce7,stroke:#16a34a,color:#14532d
    style F fill:#dcfce7,stroke:#16a34a,color:#14532d
    style I fill:#dbeafe,stroke:#2563eb,color:#172554
    style J fill:#fef3c7,stroke:#d97706,color:#78350f
```

### Override using environment variables

```bash
export BASE_URL=https://restful-booker.herokuapp.com
export API_USERNAME=admin
export API_PASSWORD=password123

./mvnw clean test
```

### Override using JVM system properties

```bash
./mvnw clean test \
  -Dbase.url=https://restful-booker.herokuapp.com \
  -Dapi.username=admin \
  -Dapi.password=password123
```

JVM system properties take precedence over environment variables.

**Security note:** The credentials currently configured are public demo API credentials. Never commit private credentials, access tokens or production secrets. Use environment variables or a secure CI/CD secret store for sensitive environments.

## 🚀 Continuous Integration – GitHub Actions

The project integrates GitHub Actions to automatically execute API automation tests.

### CI triggers

| Trigger | Description |
|---|---|
| Push to `main` | Executes the API automation suite |
| Pull request targeting `main` | Executes tests before merging |
| Manual workflow dispatch | Allows manual workflow execution |

### CI execution flow

```mermaid
flowchart TD
    A["Developer Push / Pull Request"] --> B["GitHub Actions Trigger"]
    B --> C["Checkout Repository"]
    C --> D["Setup Java 17"]
    D --> E["Configure Maven Cache"]
    E --> F["Execute ./mvnw clean test"]
    F --> G{"Tests Passed?"}
    G -->|Yes| H["CI Successful"]
    G -->|No| I["CI Failed"]
    H --> J["Upload Test Reports"]
    I --> J
    J --> K["Review Workflow Results"]

    style H fill:#dcfce7,stroke:#16a34a,color:#14532d
    style I fill:#fee2e2,stroke:#dc2626,color:#7f1d1d
    style J fill:#dbeafe,stroke:#2563eb,color:#172554
```

### CI capabilities

- Automated Java 17 setup.
- Maven dependency caching.
- Maven Wrapper-based test execution.
- Automated test execution on pushes and pull requests.
- Test report artifact upload.
- Workflow execution visibility through GitHub Actions.

**View CI execution:** [GitHub Actions Workflow Runs](https://github.com/subbu-kongani-dev/java-rest-assured-api-automation/actions)

## 🧪 Test Execution and Reports

The TestNG suite is configured in:

```text
src/test/resources/testng.xml
```

Maven Surefire executes the configured TestNG tests during the Maven test lifecycle.

### Run tests

```bash
./mvnw clean test
```

### View execution reports

After execution, inspect:

```text
target/surefire-reports/
```

The reports provide test execution results, including passed tests, failures and errors.

GitHub Actions also uploads the Surefire reports as workflow artifacts, where available.

## 🧩 Design Principles

This framework follows practical engineering principles:

- **Separation of concerns:** API clients, configuration, models and tests have distinct responsibilities.
- **Reusability:** Common HTTP configuration is maintained centrally.
- **Maintainability:** API endpoint interactions are encapsulated within client classes.
- **Configurability:** Environment settings and timeouts can be overridden without source-code changes.
- **Readability:** Explicit Java models, meaningful method names and JavaDoc documentation.
- **Reliability:** Test-created booking data is cleaned up when the test fails before deletion.
- **Continuous integration:** Automated test execution provides early feedback on code changes.

## 🗺️ Future Enhancements

The following capabilities are planned but are not yet implemented:

- [ ] Data-driven API testing.
- [ ] JSON Schema validation.
- [ ] Negative and boundary test scenarios.
- [ ] Reusable assertion utilities.
- [ ] Environment-specific configuration profiles.
- [ ] Maven formatting and static code analysis.
- [ ] Allure reporting integration.
- [ ] API contract testing.
- [ ] Expanded endpoint-level test coverage.

## 👨‍💻 Author

**Subramanyam Kongani**

Quality Engineering | Java | Rest Assured | TestNG | API Automation

[GitHub Profile](https://github.com/subbu-kongani-dev) · [Project Repository](https://github.com/subbu-kongani-dev/java-rest-assured-api-automation)

---

<p align="center">

**Built to demonstrate practical API automation engineering with Java and Rest Assured.**

⭐ If you find this project useful, consider giving it a star!

</p>