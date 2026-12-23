# ShelfMate: Library Management System

A robust, feature-rich Java-based Library Management System featuring JDBC and MySQL database persistence, containerized local development via Docker, and full command-line management for books, member tracking, and issue/return cycles.

![Java](https://img.shields.io/badge/Java-26-orange.svg)
![MySQL](https://img.shields.io/badge/MySQL-8.0-blue.svg)
![Maven](https://img.shields.io/badge/Maven-Build-C71A36.svg)
![Docker](https://img.shields.io/badge/Docker-Compose-2496ED.svg)

---

## Features

- **Book Inventory Management**: Add new books, view the complete inventory, or filter for currently available books.
- **Circulation Management**: Seamlessly issue books to members and handle returns with automated availability updates.
- **Database Persistence**: Robust relational persistence powered by MySQL and JDBC.
- **Flexible Deployment**: Run natively via traditional scripts or containerize instantly using Docker Compose.

---

## Project Structure

```text
librarysystem/
├── src/                      # Source Java files (Main, Book, Services)
├── pom.xml                   # Maven project configuration
├── docker-compose.yml        # Docker setup for local MySQL database
├── init-db.sql               # Database initialization scripts
├── build.bat / build.sh      # Native build & execution scripts
└── README.md                 # Project documentation
```

---

## Prerequisites

- **Java JDK** (version 17 or higher, configured for JDK 26 compatibility)
- **Apache Maven** (optional, for dependency/build management)
- **Docker & Docker Compose** (recommended for running MySQL effortlessly)
- **MySQL Server** (if running standalone without Docker)

---

## Quick Start Guide

### Option A: Using Docker Compose (Recommended)

1. **Start MySQL Database**:
   ```bash
   docker-compose up -d
   ```
   *(This spins up MySQL 8.0 on port `3306` with database `shelfmate`, user `shelfmate_user`, and password `shelfmate_pass`)*

2. **Compile and Run**:
   You can compile and run using Maven or native scripts. Using Maven:
   ```bash
   mvn clean compile exec:java
   ```
   Or using the provided batch script (Windows):
   ```cmd
   build.bat
   ```

---

### Option B: Standalone Setup

#### 1. Database Setup
Create the MySQL database and tables manually:
```sql
CREATE DATABASE shelfmate;
```

#### 2. Configure Connection Details
Update your connection parameters in `src/Main.java`:
```java
private static final String URL = "jdbc:mysql://localhost:3306/shelfmate";
private static final String USER = "root";
private static final String PASSWORD = "your_password";
```

#### 3. Build & Run
Using Maven:
```bash
mvn clean compile
mvn exec:java -Dexec.mainClass="Main"
```

---

## Interactive Menu Options

Upon launching **ShelfMate**, you are presented with an intuitive command-line interface:

1. **Add Book**: Register a new book into the system library catalog.
2. **Show All Books**: Display all books recorded in the database.
3. **Show Available Books**: Filter and list only books available for borrowing.
4. **Issue Book**: Assign a book to a member, updating its availability status.
5. **Return Book**: Process a returned book back into active inventory.
6. **Exit**: Gracefully close the application.

---

## Contributing

Contributions, issues, and feature requests are welcome! Feel free to check out the [issues page](../../issues).

---
Testing performed with Claude Code assistance.
