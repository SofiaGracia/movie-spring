# 🎬 Movie API — Spring Boot RESTful Service

![Java 17](https://img.shields.io/badge/Java-17-%23ED8B00?logo=openjdk)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-2.4.2-%236DB33F?logo=spring)
![MySQL](https://img.shields.io/badge/MySQL-8.4-%234479A1?logo=mysql)
![Docker](https://img.shields.io/badge/Docker-Compose-%232496ED?logo=docker)
![Maven](https://img.shields.io/badge/Maven-3.8-%23C71A36?logo=apache-maven)
![Lombok](https://img.shields.io/badge/Lombok-1.18.46-%23BC4520)

A RESTful API built with **Spring Boot 2.4** as part of the **AD (Accés a Dades)** module in my **DAM (Multiplatform Application Development)** degree. It demonstrates a layered architecture with JPA/Hibernate, DTOs, and MySQL running on Docker.

---

## 📚 Table of Contents

- [Project Overview](#-project-overview)
- [Tech Stack](#-tech-stack)
- [Entity-Relationship Model](#-entity-relationship-model)
- [Architecture](#-architecture)
- [API Endpoints](#-api-endpoints)
- [Project Structure](#-project-structure)
- [Getting Started](#-getting-started)
- [Database Setup](#-database-setup)
- [Built With](#-built-with)
- [What I Learned](#-what-i-learned)

---

## 📖 Project Overview

This API manages a movie database with information about **actors**, **genres**, and **movies**. It exposes REST endpoints to query actors by city, age, genre, and more.

**Academic context:** Module *AD (Accés a Dades)* — focused on data persistence, JPA, and database access patterns in Java.

---

## 🛠 Tech Stack

| Category | Technology |
|---|---|
| **Language** | Java 17 |
| **Framework** | Spring Boot 2.4.2 |
| **ORM** | JPA / Hibernate (via `spring-boot-starter-data-jpa`) |
| **Database** | MySQL 8.4.3 (via Docker) |
| **Build Tool** | Maven (with wrapper) |
| **Boilerplate** | Project Lombok 1.18.46 |
| **Serialization** | Jackson (`@JsonManagedReference` / `@JsonBackReference`) |

---

## 🧱 Entity-Relationship Model

The database consists of **3 entities** connected through two relationship types:

```
┌───────────┐       ┌───────────┐       ┌───────────┐
│   Genre   │       │   Actor   │       │  Movies   │
├───────────┤       ├───────────┤       ├───────────┤
│ id (PK)   │◄──────┤ id (PK)   │       │ id (PK)   │
│ name      │  N:1  │ name      │       │ title     │
│ description│       │ surname   │       │ director  │
└───────────┘       │ age       │       │ duration  │
                    │ city      │       │ viewers   │
                    │ email     │       └─────┬─────┘
                    │ dni       │             │
                    │ genre (FK)│             │
                    └─────┬─────┘             │
                          │  N:M              │
                          └───────────────────┘
                          (join table: mymovies)
```

> *Placeholder: Insert your ER diagram screenshot here.*

### Entity Details

#### Actor
- `@ManyToOne` → **Genre** (each actor has one genre; a genre has many actors)
- `@ManyToMany` → **Movies** (via join table `mymovies`; actors star in multiple movies)

#### Genre
- `@OneToMany(mappedBy = "theGenre")` → **Actor** (lazy-loaded)

#### Movies
- `@ManyToMany(mappedBy = "theMovies")` → **Actor** (lazy-loaded, inverse side)

---

## 🏗 Architecture

The project follows a **layered architecture** pattern:

```
┌─────────────────────────────────────────────┐
│         ActorController (REST)              │
│  @RestController — handles HTTP requests    │
├─────────────────────────────────────────────┤
│         ActorServiceImpl (Service)          │
│  @Service — business logic, DTO conversion  │
├─────────────────────────────────────────────┤
│   ActorRepository / GenreRepository (DAO)   │
│  @Repository — JPA data access layer        │
├─────────────────────────────────────────────┤
│              MySQL Database                 │
│  Running on Docker (port 3308)              │
└─────────────────────────────────────────────┘
```

### DTO Pattern

To avoid exposing JPA entities directly and to prevent **infinite JSON recursion** on bidirectional relationships, the project uses **DTOs** (Data Transfer Objects):

- `ActorDTO` — mirrors `Actor` fields + a `GenreDTO` reference
- `GenreDTO` — mirrors `Genre` fields + a `List<ActorDTO>` reference

The recursion is handled via Jackson annotations:

```java
// ActorDTO.java
@JsonManagedReference
private GenreDTO theGenre;

// GenreDTO.java
@JsonBackReference
private List<ActorDTO> theActors;
```

> `@JsonManagedReference` serializes forward (Actor → Genre), while `@JsonBackReference` prevents the reverse serialization (Genre → Actor), breaking the circular loop.

---

## 🌐 API Endpoints

| Method | Endpoint | Parameters | Description |
|--------|----------|------------|-------------|
| `GET` | `/` | `?name=` | Greeting (e.g., `Hello Sofia from Spring !!!`) |
| `GET` | `/actors` | — | List all actors with their genre |
| `GET` | `/actor/city/{city}` | Path variable | Find actors by city |
| `GET` | `/actor/less/{age}` | Path variable | Find actors younger than given age |
| `GET` | `/genre/actor` | `?idActor=` | Get genre of a specific actor |

All data endpoints return **404 Not Found** when no results match.

### Error Handling

The controller includes an `@ExceptionHandler` for:
- `MethodArgumentTypeMismatchException` → 400 Bad Request
- `MissingServletRequestParameterException` → 400 Bad Request

---

## 📁 Project Structure

```
movie-spring/
├── docker-compose.yaml             # MySQL 8.4 container
├── MovieDB_Spring.sql              # Schema + seed data
└── project-movie-spring/           # Maven project root
    ├── pom.xml
    └── src/main/java/com/example/
        ├── Application.java
        ├── controller/
        │   └── ActorController.java
        ├── dto/
        │   ├── ActorDTO.java
        │   └── GenreDTO.java
        ├── model/
        │   ├── Actor.java
        │   ├── Genre.java
        │   └── Movies.java
        ├── repository/
        │   ├── ActorRepository.java
        │   └── GenreRepository.java
        └── service/
            ├── ActorService.java       (interface)
            └── ActorServiceImpl.java   (implementation)
```

---

## 🚀 Getting Started

### Prerequisites

- **Java 17** (JDK)
- **Docker** (for MySQL)
- **Maven** (or use the included `mvnw` wrapper)

### Step 1 — Start the Database

```bash
docker compose up -d
```

This spins up MySQL 8.4 on port `3308` with the schema and seed data loaded automatically.

### Step 2 — Run the Application

```bash
cd project-movie-spring
./mvnw spring-boot:run
```

The API will be available at `http://localhost:8090`.

### Step 3 — Test It

```bash
# List all actors
curl http://localhost:8090/actors

# Actors by city
curl http://localhost:8090/actor/city/Los%20Angeles

# Actors younger than 40
curl http://localhost:8090/actor/less/40

# Genre of actor with ID 2
curl http://localhost:8090/genre/actor?idActor=2

# Greeting
curl "http://localhost:8090/?name=Sofia"
```

---

## 🐳 Database Setup

The `docker-compose.yaml` configures:

```yaml
services:
  mysql:
    image: mysql:8.4.3
    container_name: mysqlSpring
    ports:
      - "3308:3306"          # host:container
    environment:
      MYSQL_ROOT_PASSWORD: root
    volumes:
      - mysql_data:/var/lib/mysql
      - ./MovieDB_Spring.sql:/docker-entrypoint-initdb.d/init.sql
```

The init script (`MovieDB_Spring.sql`) creates:
- **4 tables**: `genre`, `actor`, `movie`, `mymovies`
- **6 seed genres**: ACTION, DRAMA, COMEDY, HORROR, SCI_FI, ANIMATION
- **4 seed movies**: Inception, Interstellar, The Hangover, The Conjuring
- **5 seed actors**: DiCaprio, Stone, Hemsworth, Johansson, Holland
- **6 many-to-many relationships** linking actors to movies

Application properties point to `localhost:3308/MovieDB` with `ddl-auto=update` for schema synchronization.

---

## 📦 Built With

| Dependency | Purpose |
|---|---|
| `spring-boot-starter-data-jpa` | JPA / Hibernate ORM |
| `spring-boot-starter-web` | REST API & embedded Tomcat |
| `mysql-connector-java` | MySQL JDBC driver |
| `lombok` | `@Data`, `@ToString.Exclude`, etc. |
| `spring-boot-devtools` | Hot reload during development |
| `spring-boot-starter-test` | JUnit 5 + test utilities |

---

## 💡 What I Learned

Building this project taught me several key concepts:

1. **JPA Relationships** — Mapping `@ManyToOne`, `@OneToMany`, and `@ManyToMany` with `@JoinTable` and `@JoinColumn`
2. **DTO Pattern** — Why exposing entities directly in REST responses is risky, and how DTOs decouple the API from the persistence layer
3. **JSON Circular References** — Using `@JsonManagedReference` / `@JsonBackReference` to avoid infinite recursion in bidirectional relationships
4. **Layered Architecture** — Separating concerns into Controller → Service → Repository layers
5. **Docker for Development** — Running MySQL in a container with auto-seeding via init scripts
6. **JPQL Queries** — Writing custom queries with `@Query` and `@Param`
7. **Lombok** — Reducing boilerplate with `@Data` and understanding `@ToString.Exclude` for lazy-loaded collections
8. **REST Semantics** — Using `ResponseEntity` for proper HTTP status codes (200 OK, 404 NOT FOUND, 400 BAD REQUEST)

---

## ✍️ Author

Built as part of the **AD (Accés a Dades)** module — **DAM (Desenvolupament d'Aplicacions Multiplataforma)**.

*Add your name and academic year here.*
