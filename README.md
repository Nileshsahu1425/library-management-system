# Library Management System 📚⚡

[![Live Demo](https://img.shields.io/badge/Live%20Demo-Render-46E3B7.svg?logo=render&logoColor=white)](https://library-management-system-rfeo.onrender.com/)
[![Java](https://img.shields.io/badge/Java-17%2B-ED8B00.svg?logo=openjdk&logoColor=white)](https://www.oracle.com/java/)
[![MySQL](https://img.shields.io/badge/MySQL-8.0-4479A1.svg?logo=mysql&logoColor=white)](https://www.mysql.com/)
[![Node.js](https://img.shields.io/badge/Node.js-18%2B-339933.svg?logo=node.js&logoColor=white)](https://nodejs.org/)
[![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg)](https://opensource.org/licenses/MIT)

A full-stack application to automate book cataloging, student record management, and issue/return tracking.

🔗 **Live Demo**: [https://library-management-system-rfeo.onrender.com/](https://library-management-system-rfeo.onrender.com/)

---

## 📌 Project Overview

- **Automated Book Cataloging**: Add, search, filter by category, and update inventory availability with automated validation.
- **Student Record Management**: Maintain persistent student directories with unique member IDs, department tagging, and active loan metrics.
- **Issue & Return Tracking**: Process book issues with custom due dates, calculate active loans, and monitor overdue status.
- **Secure CRUD & Relational Integrity**: Backed by a MySQL relational database with foreign key constraints and transactional checks.
- **Modular OOP Architecture**: Built with modular Java code and clean design patterns.

---

## 🏗️ System Architecture

```mermaid
flowchart TD
    Client[Web Dashboard UI / Frontend] -->|REST API Requests| Controller[API Controller Layer]
    Controller --> Service[Library Service Business Logic]
    Service --> DAO[Data Access Object Pattern DAO]
    DAO --> DB[(MySQL Relational Database)]
```

---

## 🗄️ Relational Database Schema (ERD)

```mermaid
erDiagram
    BOOKS ||--o{ ISSUE_RECORDS : "loaned in"
    MEMBERS ||--o{ ISSUE_RECORDS : "issued to"

    BOOKS {
        string id PK
        string title
        string author
        string category
        int copies
        int available
    }

    MEMBERS {
        string id PK
        string name
        string department
    }

    ISSUE_RECORDS {
        string id PK
        string book_id FK
        string member_id FK
        date issue_date
        date due_date
        date return_date
        boolean returned
    }
```

---

## 🔌 REST API Specification

| Method | Endpoint | Description |
| :--- | :--- | :--- |
| `GET` | `/api/library` | Returns complete snapshot of books, members, and issue records |
| `POST` | `/api/books` | Adds a new book to the catalog |
| `DELETE` | `/api/books/:id` | Removes a book from inventory |
| `POST` | `/api/members` | Registers a new student / library member |
| `PATCH` | `/api/members/:id` | Updates existing member details |
| `POST` | `/api/issues` | Issues a book to a registered member |
| `PATCH` | `/api/issues/:id/return` | Deposits/returns an issued book, restoring inventory |

---

## 🚀 Setup & Execution Guide

### Option A: Run Full-Stack Web App (Node.js)
```bash
git clone https://github.com/Nileshdsahu2362/library-management-system.git
cd library-management-system

npm install
npm start
# Opens at http://localhost:3000
```

### Option B: Run Java & MySQL Backend
```bash
# 1. Import MySQL Schema
mysql -u root -p < database/schema.sql

# 2. Compile Java sources
javac -d bin src/main/java/com/library/model/*.java src/main/java/com/library/dao/*.java src/main/java/com/library/service/*.java src/main/java/com/library/Main.java

# 3. Execute Application
java -cp bin com.library.Main
```
