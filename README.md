# LoggingUtility – Reusable Logging Utility Using Log4j2

## Project Overview
LoggingUtility is a Java Maven project that demonstrates reusable logging using Apache Log4j2. It provides a LoggerFactory class to create loggers and a sample application to demonstrate logging messages at different levels.

## Technologies Used
- Java
- Maven
- Apache Log4j2
- Eclipse IDE

## Project Structure
```text
LoggingUtility/
├── src/
│   └── main/
│       ├── java/
│       │   └── com/example/logging/
│       │       ├── LoggerFactory.java
│       │       ├── LoggingConfig.java
│       │       └── SampleApplication.java
│       └── resources/
│           └── log4j2.xml
├── logs/
├── pom.xml
├── README.md
└── .gitignore
```

## Features
- Reusable logger creation using LoggerFactory.
- Log4j2 configuration through an XML file.
- Support for INFO, WARN, and ERROR log levels.
- Console and file logging configuration.
- Maven-based dependency management.

## How to Run
1. Import the project into Eclipse as an Existing Maven Project.
2. Update Maven dependencies.
3. Ensure `log4j2.xml` is available under `src/main/resources`.
4. Open `SampleApplication.java`.
5. Right-click the file and select **Run As → Java Application**.
6. Check the console for logging messages.

## Sample Output
```text
INFO  SampleApplication - Application started successfully.
WARN  SampleApplication - This is a warning message.
ERROR SampleApplication - This is an error message.
Logging demonstration completed.
```

## Purpose
The purpose of this project is to demonstrate reusable logging, configurable logging settings, and the use of Log4j2 in a Java application.
