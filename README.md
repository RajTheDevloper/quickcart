# QuickCart

An order and commerce backend project built across a structured 13-station engineering roadmap—starting from an empty Eclipse workspace and progressing toward a monitored, containerized, AI-assisted service.

## Tech Stack

* **Language & Framework:** Java, Spring Boot
* **Database:** PostgreSQL (via Spring Data JPA / Hibernate)
* **IDE & Tooling:** Eclipse (with Spring Tools), Maven (`pom.xml`), pgAdmin, Postman, Git
* **Planned / Roadmap Layers:** Spring Security & JWT, Angular (or React), Testing, Microservices, Docker & CI/CD, Spring AI

## Architecture Overview

Requests flow through layered application components and back out along the same path:

* **Client / Frontend:** Angular (or React) / API clients (`HTTP + JWT`)
* **Controller Layer:** Handles incoming HTTP requests and maps `JSON` to `DTOs`
* **Service Layer:** Enforces business rules and `@Transactional` boundaries
* **Repository Layer:** Uses Spring Data JPA / Hibernate to read and write SQL rows in PostgreSQL
* **Response Path:** SQL row -> Entity -> DTO -> JSON -> Client

## 13-Station Roadmap

Each station follows a consistent learning loop: **Concept -> Internals -> Build in QuickCart -> Break it and debug -> Notes (`.md`) -> Interview drill**.

| Station | Area | Focus | Status | Notes |
| :--- | :--- | :--- | :--- | :--- |
| **00** | Foundation | Setup and project map (JDK, JVM/JRE/JDK, Maven/`pom.xml`, PostgreSQL on port `5432`, first app run) | In progress | `notes/00-setup.md` |
| **01** | Foundation | Java refresher that Spring needs | Upcoming | — |
| **02** | Spring Core | Inside Spring: IoC and dependency injection | Upcoming | — |
| **03** | Spring Web | First REST API | Upcoming | — |
| **04** | Data | Spring Data JPA with PostgreSQL | Upcoming | — |
| **05** | Spring Web | Clean layers: DTOs, validation, errors | Upcoming | — |
| **06** | Security | Spring Security and JWT | Upcoming | — |
| **07** | Frontend | Frontend for backend developers (Angular or React) | Upcoming | — |
| **08** | Quality | Testing | Upcoming | — |
| **09** | Scale | Microservices | Upcoming | — |
| **10** | DevOps | Docker and CI/CD | Upcoming | — |
| **11** | AI | Spring AI features | Upcoming | — |
| **12** | Ship | Production readiness and interview pack | Upcoming | — |

## Getting Started (Station 00)

1. Install **JDK** (21 or 17), **Eclipse with Spring Tools**, **PostgreSQL**, **pgAdmin**, **Postman**, and **Git**.
2. Generate the QuickCart project using **Spring Initializr** and import it into Eclipse.
3. Create a `quickcart` database in PostgreSQL (default port `5432`) and configure the JDBC connection URL and credentials.
4. Run the application and verify the database connection and startup logs (`Started Application`).

## Notes 

* Station notes live under `notes/` (starting with `notes/00-setup.md`), covering what the concept is, how it works internally, QuickCart code, and key interview questions.
