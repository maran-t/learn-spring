# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Commands

Use the Maven wrapper (`./mvnw` on Unix, `mvnw.cmd` on Windows).

- Build: `./mvnw clean package`
- Run the app: `./mvnw spring-boot:run` (serves on `http://localhost:8080`)
- Run all tests: `./mvnw test`
- Run a single test class: `./mvnw test -Dtest=LearnSpringApplicationTests`
- Run a single test method: `./mvnw test -Dtest=LearnSpringApplicationTests#contextLoads`

## Runtime endpoints

- REST API: `/api/*`
- Swagger UI (springdoc-openapi): `/swagger-ui.html`
- H2 console: `/h2-console` (JDBC URL `jdbc:h2:file:./data/learndb`, user `sa`, no password)

## Architecture

A learning-oriented Spring Boot 4 REST service (Java 21) backed by JPA over an H2 database. Standard controller → repository → entity layering; there is no service layer yet, so controllers call repositories directly.

Key things that span multiple files:

- **Component-scan root vs. groupId mismatch.** The Maven `groupId` is `org.learn`, but the `@SpringBootApplication` class is `org.basic.spring.LearnSpringApplication`. Spring component scanning is rooted at the main class's package, so **all controllers, entities, and repositories must live under `org.basic.spring.*`** to be discovered. New code placed under `org.learn.*` will be silently ignored.

- **Persistent H2, not in-memory.** Despite the comment in `application.properties`, the datasource uses `jdbc:h2:file:./data/learndb;AUTO_SERVER=TRUE`, so data survives restarts and is written to `./data/`. Schema is auto-managed via `spring.jpa.hibernate.ddl-auto=update` (no migrations).

- **Lombok + MapStruct annotation processing.** Entities use Lombok (`@Getter/@Setter/@NoArgsConstructor/@AllArgsConstructor`) and controllers use `@RequiredArgsConstructor` for constructor injection. The `maven-compiler-plugin` configures an explicit `annotationProcessorPaths` chain — Lombok, `lombok-mapstruct-binding`, then `mapstruct-processor` — and order matters. MapStruct is wired in but no mappers exist yet; add mapper interfaces under `org.basic.spring.*` for them to be generated and picked up.

## Dependency notes

This project tracks **Spring Boot 4.0.x SNAPSHOT** and pulls from the `repo.spring.io/snapshot` repository (configured in `pom.xml`). Starter artifact names follow the newer Boot 4 naming (e.g. `spring-boot-starter-webmvc`, `spring-boot-h2console`) rather than the Boot 3 names.
