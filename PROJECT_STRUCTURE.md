# Patient Management System - Project Structure

## Overview
This is a **multi-module Maven project** using Spring Boot 4.0.3 and Java 25.

## Directory Structure

```
patient-management/                          (ROOT - Parent POM)
│
├── pom.xml                                   (Parent POM - packaging=pom)
├── mvnw                                      (Maven Wrapper for Unix/Linux)
├── mvnw.cmd                                  (Maven Wrapper for Windows)
├── .mvn/                                     (Maven configuration)
│   └── wrapper/
│       ├── maven-wrapper.jar
│       ├── maven-wrapper.properties
│       └── MavenWrapperDownloader.java
│
├── .github/                                  (GitHub workflows & CI/CD)
├── .vscode/                                  (VS Code settings)
├── .idea/                                    (IntelliJ IDEA settings)
├── .gitignore                                (Git ignore rules)
├── .gitattributes                            (Git attributes)
│
├── HELP.md                                   (Help documentation)
├── README.md                                 (Project documentation)
├── PROJECT_STRUCTURE.md                      (This file)
│
├── api-requests/                             (API test requests)
│   └── patient-service/
│       └── http-request.http                 (HTTP request examples)
│
├── target/                                   (Build output - parent)
│
└── patient-service/                          (CHILD MODULE - patient-service)
    │
    ├── pom.xml                               (Module POM - parent ref to root)
    ├── mvnw                                  (Maven Wrapper for Unix/Linux)
    ├── mvnw.cmd                              (Maven Wrapper for Windows)
    ├── .mvn/                                 (Maven configuration)
    │   └── wrapper/
    │       ├── maven-wrapper.jar
    │       ├── maven-wrapper.properties
    │       └── MavenWrapperDownloader.java
    │
    ├── classpath.txt                         (Generated classpath - ignore)
    ├── cp.txt                                (Generated classpath - ignore)
    ├── HELP.md                               (Help file)
    │
    ├── src/
    │   ├── main/
    │   │   ├── java/
    │   │   │   └── com/dmp/patientservice/
    │   │   │       ├── PatientServiceApplication.java  (Main application class)
    │   │   │       ├── controller/
    │   │   │       │   └── PatientController.java       (REST API endpoints)
    │   │   │       ├── service/
    │   │   │       │   └── PatientService.java          (Business logic)
    │   │   │       ├── repository/
    │   │   │       │   └── PatientRepository.java       (JPA repository)
    │   │   │       ├── entity/
    │   │   │       │   └── Patient.java                 (JPA entity)
    │   │   │       ├── dto/
    │   │   │       │   ├── PatientRequestDto.java       (Input DTO)
    │   │   │       │   ├── PatientResponseDto.java      (Output DTO)
    │   │   │       │   └── validators/
    │   │   │       │       └── CreatePatientValidatorGroup.java
    │   │   │       ├── exception/
    │   │   │       │   ├── GlobalExceptionHandler.java  (Exception handling)
    │   │   │       │   ├── EmailAlreadyExistsException.java
    │   │   │       │   └── PatientNotFoundException.java
    │   │   │       ├── mapper/
    │   │   │       │   └── PatientMapper.java           (Entity-DTO mapping)
    │   │   │       └── model/
    │   │   │           └── Patient.java                 (Domain model)
    │   │   │
    │   │   └── resources/
    │   │       ├── application.properties               (Config - port 9090)
    │   │       ├── data.sql                             (Sample data)
    │   │       ├── static/                              (Static files if needed)
    │   │       └── templates/                           (HTML templates if needed)
    │   │
    │   └── test/
    │       └── java/
    │           └── com/dmp/patientservice/
    │               └── PatientServiceApplicationTests.java
    │
    └── target/                                (Build output - module)
        ├── classes/                          (Compiled classes)
        ├── test-classes/
        ├── generated-sources/
        ├── generated-test-sources/
        ├── maven-status/
        └── surefire-reports/
```

## Key Files

### Root POM Configuration (`patient-management/pom.xml`)
- **Type**: Parent POM (`<packaging>pom</packaging>`)
- **Spring Boot Version**: 4.0.3
- **Java Version**: 25
- **Modules**: Declares `patient-service` as a module
- **Purpose**: Centralized dependency management and build configuration

### Module POM (`patient-service/pom.xml`)
- **Type**: JAR module (`<packaging>jar</packaging>`)
- **Parent**: `patient-management-system` (at root)
- **Purpose**: Patient service REST API

## Maven Build Commands

### From Root (Builds all modules):
```bash
# Windows
mvnw clean compile
mvnw clean package
mvnw clean test

# Unix/Linux
./mvnw clean compile
./mvnw clean package
./mvnw clean test
```

### From Module (Builds only patient-service):
```bash
cd patient-service

# Windows
mvnw clean compile
mvnw clean package

# Unix/Linux
./mvnw clean compile
./mvnw clean package
```

## Running the Application

### Using Maven:
```bash
cd patient-service
mvnw spring-boot:run
```

### Using Java directly:
```bash
cd patient-service
# Regenerate classpath if needed:
mvnw dependency:build-classpath -Dmdep.outputFile=classpath.txt

# Run with Java 25:
$cp = Get-Content classpath.txt
& "C:\Program Files\Java\jdk-25.0.2\bin\java.exe" -cp "target\classes;$cp" com.dmp.patientservice.PatientServiceApplication
```

## API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/patients` | Get all patients |
| GET | `/patients/{id}` | Get patient by ID |
| POST | `/patients` | Create new patient |
| PUT | `/patients/{id}` | Update patient |
| DELETE | `/patients/{id}` | Delete patient |

## Database

- **Type**: H2 (In-memory)
- **JDBC URL**: `jdbc:h2:mem:testdb`
- **Username**: `admin`
- **Password**: `Dnyana@1234`
- **Console URL**: `http://localhost:9090/h2-console`
- **Auto-Init**: Loads `data.sql` on startup

## Dependencies

### Core
- Spring Boot 4.0.3
- Spring Data JPA
- Spring Validation
- Spring Web

### Database
- H2
- PostgreSQL (optional)

### Tools
- Spring Boot DevTools
- Hibernate 7.2.4
- SLF4J / Logback

## Virtual Threads Support

- **Java Version**: 25 LTS
- **Spring Boot**: 4.0.3 (full support)
- **Project**: Ready for virtual threads with `spring.threads.virtual.enabled=true`

## Common Issues & Solutions

### Port Already in Use
Edit `patient-service/src/main/resources/application.properties`:
```properties
server.port=8080  # Change to available port
```

### Database Connection Issues
Check `application.properties` for correct JDBC URL and credentials.

### Compilation Errors
Ensure Java 25 is in `JAVA_HOME`:
```bash
$env:JAVA_HOME = 'C:\Program Files\Java\jdk-25.0.2'
```

## Structure Validation

✅ **Multi-module project properly configured**
✅ **Parent POM with packaging=pom**
✅ **Module properly inherits from parent**
✅ **Java 25 compatibility verified**
✅ **Spring Boot 4.0.3 validated**
✅ **Maven wrapper configured**
✅ **Build successful - no errors**

---
Last Updated: 2026-03-27
