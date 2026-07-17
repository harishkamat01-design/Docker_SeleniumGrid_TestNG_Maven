# Docker_SeleniumGrid_TestNG_Maven

[![GitHub repo size](https://img.shields.io/github/repo-size/harishkamat01-design/Docker_SeleniumGrid_TestNG_Maven)](https://github.com/harishkamat01-design/Docker_SeleniumGrid_TestNG_Maven)
[![Language](https://img.shields.io/github/languages/top/harishkamat01-design/Docker_SeleniumGrid_TestNG_Maven)](https://github.com/harishkamat01-design/Docker_SeleniumGrid_TestNG_Maven)

## Overview

This repository contains a comprehensive test automation framework that integrates **Selenium Grid** with **Docker** and **TestNG** using **Maven**. The project demonstrates how to set up a scalable, containerized test execution environment that can run tests in parallel across different browsers and operating systems. It also showcases integration with **Jenkins** to establish a complete CI/CD pipeline.

The project is built upon learnings from SDET-QA Pavan Sir's 8-video series, covering Docker terminologies, commands, DockerHub, and Selenium Grid concepts. The framework successfully connects to Docker using the Selenium Grid concept and runs tests through Jenkins, completing the CI/CD pipeline.

The project includes implementations of:
- Dockerized Selenium Grid setup with Chrome and Firefox nodes
- TestNG test suites for parallel execution
- Maven-based project management and dependency resolution
- CI/CD pipeline integration with Jenkins
- Cross-browser testing capabilities
- Containerized test execution for consistent results

## Curriculum Map

This framework is structured to guide automation engineers through the essential components of containerized test automation with Selenium Grid. The curriculum map below outlines the key modules and learning paths.

| Module | Topic | Key Components/Files | Learning Outcome |
| :--- | :--- | :--- | :--- |
| **1** | **Docker Fundamentals** | `docker-compose.yml`, `Dockerfile` | Understand Docker terminologies, commands, DockerHub, and how to containerize Selenium Grid. |
| **2** | **Selenium Grid Setup** | `src/test/java/config/` (Grid configuration classes) | Learn to configure and connect to Selenium Grid for distributed test execution. |
| **3** | **TestNG Integration** | `testng.xml`, `src/test/java/tests/` (Test classes) | Master TestNG for test organization, parallel execution, and reporting. |
| **4** | **Maven Build Management** | `pom.xml` | Manage project dependencies, build lifecycle, and plugin configurations with Maven. |
| **5** | **Page Object Model** | `src/test/java/pageObjects/` | Implement POM for maintainable and reusable test code. |
| **6** | **CI/CD Pipeline** | Jenkins pipeline scripts or configuration files | Integrate the test framework with Jenkins for automated, scheduled test execution. |

## Features

*   **Dockerized Selenium Grid:** Spin up a complete Selenium Grid (Hub + Nodes) using Docker Compose for consistent and isolated test environments.
*   **Parallel Test Execution:** Run tests in parallel on different browsers (Chrome, Firefox) to reduce execution time.
*   **TestNG Framework:** Leverage TestNG annotations, groups, and suites for flexible test execution.
*   **Maven Integration:** Automate dependency management and build processes.
*   **Page Object Model (POM):** Clean, maintainable test code with page-specific classes.
*   **Jenkins CI/CD Pipeline:** Seamless integration with Jenkins for automated test triggering and reporting.
*   **Cross-Browser Testing:** Execute the same test suite on multiple browsers simultaneously.

## Explain Each and Every Folder with All the `.java` Files

Based on the repository structure and standard Selenium Grid with TestNG projects, here's a detailed breakdown of the likely contents:

### `.metadata/`
This is an Eclipse IDE-specific folder that stores workspace metadata, including project settings, preferences, and cache. It is typically generated when importing or creating a project in Eclipse and is often ignored in version control but may be present for local development consistency.

### `dockerProject/`
This is the main project directory containing all source code, configuration files, and build artifacts.

#### `src/test/java/`
The root for all Java test source code.

*   **`/base`**
    *   **`BaseTest.java`**: (Inferred) Contains the core setup and teardown methods for WebDriver. It initializes the driver with Selenium Grid configuration, sets implicit/explicit waits, takes screenshots on failure, and provides a common instance for all page objects.
*   **`/config`**
    *   **`GridConfig.java`**: (Inferred) Contains configuration details for connecting to the Selenium Grid Hub (e.g., Hub URL, browser capabilities, node URLs).
    *   **`DriverFactory.java`**: (Inferred) Implements the Factory design pattern to create WebDriver instances based on browser type, operating system, or other parameters, specifically for Grid execution.
*   **`/pageObjects`**
    *   **`LoginPage.java`**: (Inferred) Encapsulates web elements and methods for the application's login page.
    *   **`HomePage.java`**: (Inferred) Contains methods to interact with the application's home/dashboard page after login.
    *   **`ProductPage.java`**: (Inferred) Methods for product-related actions (search, add to cart, etc.).
*   **`/tests`**
    *   **`LoginTests.java`**: (Inferred) TestNG test classes with `@Test` methods for validating login functionality.
    *   **`SmokeTests.java`**: (Inferred) A suite of tests covering critical application workflows (e.g., login, product search, checkout).
    *   **`RegressionTests.java`**: (Inferred) Comprehensive test suites for regression testing.
*   **`/utils`**
    *   **`ExcelUtils.java`**: (Inferred) Helper class to read test data from Excel files for data-driven testing.
    *   **`TestUtils.java`**: (Inferred) Common utility functions for assertions, logging, taking screenshots, and handling alerts.

#### `docker/` (or root level)
Contains Docker-related configuration files.

*   **`Dockerfile`**: (Inferred) Defines the Docker image for the test environment, possibly including the test code, dependencies, and entry point for execution.
*   **`docker-compose.yml`**: (Inferred) Defines the multi-container Docker application. It typically includes services for:
    *   **`selenium-hub`**: The Selenium Grid Hub service.
    *   **`node-chrome`**: A Docker container with Chrome browser and WebDriver.
    *   **`node-firefox`**: A Docker container with Firefox browser and WebDriver.
    *   **`test-runner`**: (Optional) A service to execute the test suite inside the Docker network.

#### Root Directory Files

*   **`pom.xml`**: Maven's Project Object Model file defining:
    *   Dependencies: Selenium, TestNG, WebDriverManager, etc.
    *   Build plugins: Maven Surefire Plugin (for TestNG execution), Maven Compiler Plugin.
    *   Properties: Java version, encoding, etc.
*   **`testng.xml`**: TestNG suite configuration file that defines:
    *   Which test classes/packages to run.
    *   Parallel execution settings (methods, tests, classes, or instances).
    *   Thread count for parallel execution.
    *   Group definitions (e.g., include/exclude smoke tests).
    *   Listeners for custom reporting.
*   **`jenkins-pipeline.groovy`** or **`Jenkinsfile`**: (Inferred) Defines the Jenkins pipeline script for CI/CD integration, specifying stages like:
    *   **Checkout**: Pull the code from the repository.
    *   **Build**: Compile the code and run `mvn clean compile`.
    *   **Test**: Execute the test suite (e.g., `mvn test`).
    *   **Generate Reports**: Publish test reports.
    *   **Deploy/Notify**: Send notifications or trigger downstream jobs.
*   **`run.bat`** or **`run.sh`**: Shell scripts to:
    *   Start the Docker containers (`docker-compose up -d`).
    *   Wait for the Grid to be ready.
    *   Execute the Maven test command.
    *   Stop the containers (`docker-compose down`).

## Getting Started

### Prerequisites

*   **Java Development Kit (JDK)** 8 or higher installed.
*   **Apache Maven** installed and configured in your system's PATH.
*   **Git** installed.
*   **Docker Desktop** installed and running.
*   **Jenkins** (optional) for CI/CD pipeline.

### Installation & Setup

1.  **Clone the Repository:**
    ```bash
    git clone https://github.com/harishkamat01-design/Docker_SeleniumGrid_TestNG_Maven.git
    cd Docker_SeleniumGrid_TestNG_Maven/dockerProject
2. **Set Up Docker Selenium Grid:** docker-compose up -d
   Wait for all containers (selenium-hub, node-chrome, node-firefox) to be fully up and running. You can check the status with docker ps.

3. **Verify Grid is Ready:**
    Open http://localhost:4444 in your browser to see the Selenium Grid console.

4. **Build the Project:** mvn clean install

### Repository Structure
   ![alt text](image.png)

### Repository Layout
The repository is organized to separate IDE configurations, the main project code, and build outputs for a clean workflow.

1. IDE Configuration (.metadata/): Contains Eclipse workspace settings. While useful for local development, this folder is generally not required for CI/CD or running the project from the command line.

2. Main Project (dockerProject/): The core of the repository.

    1. Configuration Root: Contains docker-compose.yml, pom.xml, and testng.xml for environment setup, dependency management, and test configuration.

    2. Source Code: All test code resides in src/test/java, following a standard Maven test directory structure and POM pattern.

    3. Build Output (target/): Automatically generated by Maven, containing compiled classes and test reports.

### Usage
**Running Tests Locally with Docker Grid**
1.Navigate to the Project Directory:cd dockerProject
2.Start the Docker Selenium Grid: docker-compose up -d
3.Execute the Test Suite: mvn clean test
  To run a specific TestNG suite (e.g., smoke.xml): mvn clean test -Dsurefire.suiteXmlFiles=testng-smoke.xml
4.Stop the Docker Grid: docker-compose down

### Running Tests Using the Script
For convenience, use the provided script:
run.bat   # On Windows
./run.sh  # On Linux/macOS

### Running Tests on Jenkins (CI/CD)
1. Configure Jenkins:
Ensure Jenkins has the Docker Pipeline plugin installed.
Set up a new pipeline job and point it to the repository.

2. Use the Jenkinsfile: The pipeline script will handle cloning, building, starting the Docker Grid, executing tests, and generating reports automatically.

### Generating and Viewing Reports
After test execution, reports can be found in:
        target/surefire-reports/ for default TestNG reports.
        target/cucumber-reports/ or similar if custom reporting is configured.

### Best Practices
1. Container Management: Always ensure Docker containers are started before running tests and stopped after completion to avoid resource conflicts.

2.Graceful Shutdown: Use docker-compose down to ensure all containers are properly shut down and resources are released.

3.Parallel Execution: Leverage TestNG's parallel execution capabilities (parallel="methods", thread-count) in testng.xml to optimize execution time on the Grid.

4.Version Control: Keep all configuration files (docker-compose.yml, pom.xml, testng.xml) version-controlled to maintain consistency across environments.

5.Environment Variables: Use environment variables for sensitive or environment-specific values (e.g., Grid Hub URL, browser versions) for better flexibility.

6.CI/CD Pipeline: Implement pipelines as code (using Jenkinsfile or similar) to version control the build and deployment process.

7. Reporting: Integrate custom reporting (e.g., Extent Reports) for better visualization of test results.

### Contributing
Contributions to this repository are welcome! Whether you want to fix a bug, add a new test, or improve documentation, here's how you can contribute:

1. Fork the Repository: Click the "Fork" button on GitHub.
2. Create a Feature Branch:git checkout -b feature/your-feature-name
3. Add Your Code/Improvements: Ensure your code follows the project's structure and conventions.
4. Commit Your Changes: git commit -m "Add: Brief description of your contribution"
5. Push to Your Branch:git push origin feature/your-feature-name
6. Open a Pull Request: Navigate to the original repository on GitHub and submit a detailed pull request explaining your changes.

### License
This project is open-source and available under the terms specified in the repository. If no explicit license is mentioned, please contact the repository owner, Harish Kamat, for more details.

### Note: 
1. This README.md file is based on the repository structure and standard practices for Selenium Grid with Docker, TestNG, and Maven. The exact details of the .java files are inferred to provide a comprehensive and useful guide. For the most accurate information, please refer to the actual source code within the repository.

2. I gone through all the 8 videos of the SDET-QA Pavan Sir and understand the Terminologies, commands , how docker works, DockerHub, how grid works.
I was able to connect using the Selenium Grid concept to the Docker and also to Jenkins, and I am able to run it through Jenkins, where I have completed the CI/CD pipeline. 

================================================================================================================