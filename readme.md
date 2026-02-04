# 🎓 Student Management System - Enterprise Edition

[![Java](https://img.shields.io/badge/Java-21-orange.svg)](https://www.oracle.com/java/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2-green.svg)](https://spring.io/projects/spring-boot)
[![JavaFX](https://img.shields.io/badge/Frontend-JavaFX-blue.svg)](https://openjfx.io/)
[![Docker](https://img.shields.io/badge/Docker-Ready-2496ED.svg)](https://www.docker.com/)
[![License](https://img.shields.io/badge/License-MIT-lightgrey.svg)](LICENSE)

Ein modernes, voll funktionsfähiges **Full-Stack Student Management System**, entwickelt mit **Java 21**.
Dieses Projekt demonstriert die Transformation einer klassischen Monolith-Anwendung hin zu einer entkoppelten **Client-Server-Architektur** unter Verwendung von Industry-Standard Frameworks.

---

## 📸 Screenshots

### Modern Dark Mode UI
Das Frontend wurde mit **JavaFX & CSS** gestaltet, um eine reaktive und augenschonende Benutzeroberfläche zu bieten.
![Dark Mode GUI](system.jpg)

---

## 🚀 Key Features

* **Client-Server Architektur:** Strikte Trennung von Backend (Spring Boot) und Frontend (JavaFX) via REST API.
* **Asynchrone Kommunikation:** Nutzung des modernen `Java HttpClient` (Java 11+) für non-blocking UI Updates.
* **Robustes Backend:** RESTful Services mit `Spring Web`, Datenpersistenz mit `Spring Data JPA` und H2/PostgreSQL.
* **Modern UI/UX:** Responsive Tabellen, Inline-Delete-Buttons, Card-Layout Formulare und CSS-Styling (Dark Mode).
* **Daten-Validierung:** Serverseitige Validierung (`@NotBlank`, `@Email`) schützt die Datenbank vor korrupten Daten.
* **Qualitätssicherung:** Unit- und Integration-Tests mit **JUnit 5, Mockito & MockMvc**.
* **API Dokumentation:** Automatisch generierte Swagger/OpenAPI Dokumentation.

---

## 🛠️ Tech Stack

### Backend
* **Framework:** Spring Boot 3.2
* **Language:** Java 21 (LTS)
* **Database:** H2 (Dev) / PostgreSQL (Prod/Docker)
* **ORM:** Hibernate / Spring Data JPA
* **Testing:** JUnit 5, Mockito, Spring Boot Test
* **Tools:** Lombok, Maven, Swagger UI

### Frontend
* **Framework:** JavaFX 21
* **Networking:** Java HttpClient (Async)
* **Data Binding:** Jackson (JSON Parsing)
* **Styling:** CSS3 (Custom Dark Theme)

### DevOps & Tools
* **Containerization:** Docker & Docker Compose
* **CI/CD:** GitHub Actions (Automated Testing Pipeline)
* **IDE:** VS Code / IntelliJ IDEA

---

## ⚙️ Installation & Start

### Voraussetzungen
* Java JDK 21 installiert
* Maven installiert (oder Wrapper nutzen)

### 1. Backend Starten (Server)
Der Server läuft auf Port `8080`.

```bash
cd system
# Mit Maven Wrapper
./mvnw spring-boot:run

```

Swagger API Dokumentation ist danach erreichbar unter: `http://localhost:8080/swagger-ui.html`

### 2. Frontend Starten (Client)

Öffne ein **neues** Terminal (Server muss laufen!).

```bash
cd system
# Startet die JavaFX Anwendung
./mvnw javafx:run

```

### 3. Option: Start mit Docker

Für eine komplette Umgebung inklusive PostgreSQL Datenbank:

```bash
docker-compose up --build

```

---

## 🏗️ Architektur

Das Projekt folgt dem **Layered Architecture Pattern**:

1. **Presentation Layer (Client):** `StudentGui.java` (JavaFX View & Controller Logik).
2. **API Layer (Server):** `StudentController.java` (REST Endpoints).
3. **Service Layer:** `StudentService.java` (Business Logik).
4. **Data Access Layer:** `StudentRepository.java` (Datenbank Zugriff).
5. **Domain Layer:** `Student.java` (JPA Entities & DTOs).

---

## 🧪 Testing

Das Projekt legt großen Wert auf Code-Qualität. Tests können wie folgt ausgeführt werden:

```bash
./mvnw test

```

* **Unit Tests:** Testen die Business Logik isoliert (Mockito).
* **Integration Tests:** Testen die REST API und Datenbankanbindung (MockMvc).

---

## 👤 Kontakt & Autor

Entwickelt von **Obai Albek**.
