# AGENTS.md

This file provides local instructions for assistants working in this repository.

## Scope

- Apply these rules only inside this repo.
- If a request conflicts with higher-level system or developer rules, follow the higher-level rules.

## Project stack

- Language: Java
- Build: Gradle (use the Gradle wrapper: `gradlew` / `gradlew.bat`)
- Testing: JUnit 5
- Automation: Serenity BDD Screenplay + Selenium

## Conventions

- Keep production code in `src/main/java` and tests in `src/test/java`.
- Screenplay packages (suggested):
    - `userinterfaces` for Targets/Page Objects
    - `tasks` for Tasks
    - `questions` for Questions
    - `interactions` for low-level UI actions
    - `tests` for JUnit test classes
- Prefer short, descriptive class names and stable locators.

## Dependency and config rules

- Update `build.gradle` for dependencies and plugins; do not add extra build files unless asked.
- Keep dependency versions centralized (e.g., in `ext { ... }`) when possible.
- Use `src/test/resources/serenity.conf` for WebDriver configuration.

## Working style

- Explain steps clearly and briefly; assume the user is working in an IDE.
- When changing files, mention exact file paths.
- Ask before making sweeping refactors or deleting files.

## Tests and reports

- Use `./gradlew test aggregate` (Windows: `gradlew.bat`) to run tests and build Serenity reports.