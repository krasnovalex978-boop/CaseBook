
# Case Book — Interactive Detective Investigation Web Application

**Case Book** is a full-stack web application built with **Java, Spring MVC, and PostgreSQL** that simulates a detective investigation board. Players examine case files, inspect physical evidence, review suspects, and solve multi-stage investigations while the backend tracks their progress, accuracy, and completion status in real time.

This project was designed and built from scratch to practice **enterprise Java backend architecture without Spring Boot auto-configuration**, focusing on clean layered design, relational database modeling, and HTTP semantics.

---

## Screenshots



| Investigation Board (Cases List) | Active Case & Evidence Inspection |
| :---: | :---: |
| ![Investigation Board](docs/screenshots/board.png) | ![Case Details](docs/screenshots/case-details.png) |

---

## Key Features

* **Case Management Dashboard:** Displays all investigations with live status tracking (`IN_PROGRESS` / `COMPLETED`) and aggregated mistake statistics.
* **Multi-Stage Gameplay:** Each case consists of sequential stages (`InvestigationStage`) with narrative context, questions, and multiple-choice answers (`AnswerOption`).
* **Interactive Evidence System:** Players can inspect individual pieces of evidence (`Evidence`), updating their state (`examined`) in PostgreSQL via `PATCH` requests.
* **Automated Progress & Status Engine:** Submitting a correct answer marks the stage as completed, checks remaining incomplete stages, and automatically closes the case (`COMPLETED`) once all stages are solved.
* **Attempt & Mistake Tracking:** Tracks incorrect attempts per stage and calculates total mistakes per investigation at the database level using SQL aggregation (`COALESCE(SUM(...), 0)`).
* **Custom Error Handling:** Handles missing cases or evidence gracefully via a dedicated `NotFoundException`.

---

## Architecture & Engineering Highlights

The application follows a strict **3-tier layered architecture** to keep business logic decoupled from HTTP handling and SQL queries:

```text
Browser (Thymeleaf + Ant Design / CSS / JS)
        │
        ▼
  Controller Layer   (InvestigationController — routing, PRG pattern, flash attributes)
        │
        ▼
   Service Layer     (InvestigationService — game rules, answer validation, progress orchestration)
        │
        ▼
     DAO Layer       (JdbcTemplate — parameterized SQL queries, row mapping)
        │
        ▼
    PostgreSQL       (Normalized relational schema)
```

### Technical Decisions
* **Manual Spring MVC Configuration (No Spring Boot):** Configured `DispatcherServlet`, view resolvers, static resource handlers, and `DataSource` explicitly in Java config (`WebConfig`) to gain a deep understanding of how Spring works under the hood.
* **Post-Redirect-Get (PRG) Pattern:** Form submissions (`POST` / `PATCH`) redirect back to the case view using `RedirectAttributes` flash attributes, preventing duplicate form submissions on page reload.
* **SQL Injection Prevention:** All database operations use parameterized queries via Spring `JdbcTemplate` (`PreparedStatement` under the hood).
* **Thin Controllers, Rich Services:** Multi-step state transitions (validating an answer → completing a stage → checking remaining stages → updating case status or incrementing mistakes) are encapsulated inside `InvestigationService`.

---

## Tech Stack

| Layer | Technologies |
| :--- | :--- |
| **Backend** | Java, Spring MVC, Spring JDBC (`JdbcTemplate`) |
| **Database** | PostgreSQL |
| **Frontend** | Thymeleaf, HTML5, CSS3, JavaScript, Ant Design |
| **Build & Deployment** | Apache Maven (`WAR`), Apache Tomcat |

---

## Database Schema

The PostgreSQL database is structured around five core entities:
* `investigation` — core case metadata (`id`, `title`, `description`, `cover_image`, `status`)
* `investigation_stage` — ordered investigation steps (`id`, `investigation_id`, `stage_number`, `title`, `story_text`, `question`, `completed`, `attempts`)
* `answer_option` — possible answers linked to each stage (`id`, `stage_id`, `text`, `is_correct`)
* `evidence` — inspectable clues (`id`, `investigation_id`, `title`, `description`, `found_location`, `examined`)
* `investigation_person` — suspects and characters associated with a case

---

## Getting Started

### Prerequisites
* JDK 17+
* Apache Maven
* PostgreSQL
* Apache Tomcat 10+

### Setup & Run
1. **Clone the repository:**
   ```bash
   git clone [https://github.com/krasnovalex978-boop/CaseBook.git](https://github.com/krasnovalex978-boop/CaseBook.git)
   cd CaseBook
   ```
2. **Configure PostgreSQL:**
   Create a local database and update your database connection properties (URL, username, password) in the project configuration file.
3. **Build the WAR archive:**
   ```bash
   mvn clean package -DskipTests
   ```
4. **Deploy to Tomcat:**
   Copy the generated `target/ROOT.war` into your Tomcat `webapps/` directory, start Tomcat, and open:
   ```text
   http://localhost:8080/investigations
   ```

---

## What I Learned & Future Improvements

Building Case Book reinforced practical skills in relational data modeling, Spring dependency injection, HTTP method semantics (`GET`, `POST`, `PATCH`), and debugging full-stack web flows.

**Planned next steps:**
* Migrating the persistence layer from `JdbcTemplate` to **Hibernate ORM / JPA**
* Adding case reset functionality ("Play Again")
* Implementing dynamic game endings based on total mistakes made across cases
