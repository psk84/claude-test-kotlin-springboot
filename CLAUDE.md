# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project Overview

A multi-module Spring Boot 3.2.2 Java application with group `com.sk`. The project implements a RESTful user management API backed by PostgreSQL. It targets **Java 21** and uses **Gradle 8.10** with Kotlin DSL.

## Architecture

This is a **multi-module Gradle project** (`claude-test-project`) with two modules:

- **`domain`** — Data layer containing JPA entities and Spring Data repositories. Built as a library (`java-library` plugin, no bootJar).
- **`api`** — Presentation layer with REST controllers and the Spring Boot application entry point. Depends on `domain`. Produces an executable bootJar.

```
├── domain/
│   └── src/main/java/com/sk/domain/
│       ├── User.java              # JPA entity (users table)
│       └── UserRepository.java    # Spring Data JPA repository
├── api/
│   └── src/main/java/com/sk/api/
│       ├── ApiApplication.java    # Spring Boot entry point
│       └── UserController.java    # REST controller + DTO records
│   └── src/main/resources/
│       └── application.yml        # App configuration
├── build.gradle.kts               # Root build config (shared settings)
└── settings.gradle.kts            # Module declarations
```

**Entry point:** `com.sk.api.ApiApplication.main()` (port 8080)

## Build Commands

```bash
./gradlew build          # Build all modules
./gradlew clean          # Clean build artifacts
./gradlew test           # Run all tests
./gradlew :api:bootRun   # Run the Spring Boot application
./gradlew :api:bootJar   # Build executable JAR
./gradlew tasks          # List available tasks
```

**Module-specific builds:**
```bash
./gradlew :domain:build
./gradlew :api:build
```

## Testing

Uses JUnit Jupiter (JUnit 5) via `spring-boot-starter-test`. Test files go in each module's `src/test/java/` directory following the same package structure.

```bash
./gradlew test                                    # Run all tests
./gradlew :api:test                               # Run tests in api module only
./gradlew test --tests "com.sk.api.SomeTest"      # Run a specific test class
./gradlew test --info                             # Verbose test output
```

**Note:** No test files currently exist in the project.

## Dependencies

| Dependency | Scope | Module |
|---|---|---|
| `spring-boot-starter-web` | implementation | api |
| `spring-boot-starter-data-jpa` | api (exposed) | domain |
| `postgresql` | runtimeOnly | domain |
| `lombok` | compileOnly + annotationProcessor | both |
| `spring-boot-starter-test` | testImplementation | both |

## Key Conventions

- **Lombok** for boilerplate reduction (`@Getter`, `@Setter`, `@Builder`, `@RequiredArgsConstructor`, etc.)
- **Java Records** for DTOs (`CreateUserRequest`, `UpdateUserRequest` in `UserController.java`)
- **Constructor injection** via Lombok's `@RequiredArgsConstructor`
- **Spring Data JPA** derived query methods and `@Query` for custom JPQL
- **Hibernate audit timestamps** via `@CreationTimestamp` / `@UpdateTimestamp`
- **RESTful design** with proper HTTP methods and status codes (200, 201, 204, 404)
- DTOs are defined as inner records within the controller class

## API Endpoints

Base path: `/api/users`

| Method | Path | Description |
|---|---|---|
| GET | `/api/users` | List all users |
| GET | `/api/users/{id}` | Get user by ID |
| POST | `/api/users` | Create user |
| PUT | `/api/users/{id}` | Update user |
| DELETE | `/api/users/{id}` | Delete user |
| GET | `/api/users/search?name={name}` | Search users by name |

## Database

- **PostgreSQL** at `localhost:5432/testdb` (credentials: `postgres`/`postgres`)
- Schema managed by Hibernate `ddl-auto: update` (auto-creates/updates tables)
- SQL logging enabled with formatted output

## When Adding New Code

- Place entities and repositories in `com.sk.domain` (domain module)
- Place controllers, services, and DTOs in `com.sk.api` (api module)
- The `ApiApplication` class already scans `com.sk.domain` for entities and repositories via `@EntityScan` and `@EnableJpaRepositories`
- If adding a new module, register it in `settings.gradle.kts` and configure its `build.gradle.kts` with the Spring dependency management plugin
