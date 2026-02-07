# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project Overview

This is a Gradle-based Java project with group `com.sk`. The main source code is located under `src/main/java/com/sk/` and follows standard Maven/Gradle project structure.

## Build System

This project uses Gradle 8.10+ with Kotlin DSL for build configuration.

### Common Commands

**Build the project:**
```bash
./gradlew build
```

**Run tests:**
```bash
./gradlew test
```

**Clean build artifacts:**
```bash
./gradlew clean
```

**Compile main source:**
```bash
./gradlew compileJava
```

**Run the application:**
```bash
./gradlew run
```
Or compile and run directly:
```bash
./gradlew build && java -cp build/classes/java/main com.sk.Main
```

**View all available tasks:**
```bash
./gradlew tasks
```

## Testing

The project uses JUnit Jupiter (JUnit 5) for testing. Test files should be placed in `src/test/java/` following the same package structure as the main code.

**Run a single test class:**
```bash
./gradlew test --tests "com.sk.YourTestClass"
```

**Run tests with more verbose output:**
```bash
./gradlew test --info
```

## Code Structure

- `src/main/java/com/sk/` - Main application source code
- `src/test/java/` - Test source code (if present)
- `build.gradle.kts` - Build configuration
- `settings.gradle.kts` - Project settings

The main entry point is `com.sk.Main.main()`.
