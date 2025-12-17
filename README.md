# Client Migration Tool

This project is a simplified internal tool that demonstrates how clients can be migrated from a legacy system to a new system.  
It consists of a **Spring Boot backend** and a **Vue 3 + Vuetify frontend**.

The goal of the project is to showcase clean code, clear structure, and a simple end-to-end migration flow.

---

## Project Structure
├── backend → Spring Boot REST API
├── frontend → Vue 3 + Vuetify web interface
└── README.md


---

## Backend – Spring Boot

### Description
The backend exposes a simple REST API that:
- Returns legacy clients
- Migrates a client by ID
- Returns migrated clients

All data is stored **in memory** (no database).

### API Endpoints

| Method | Endpoint | Description |
|------|---------|-------------|
| GET | `/api/legacy/clients` | List legacy clients |
| POST | `/api/migrate/{id}` | Migrate a client |
| GET | `/api/new/clients` | List migrated clients |

### Migration Behavior
When a client is migrated:
- The client is marked as `migrated = true`
- The client is added to the new clients list
- A message is logged in the console:

- Errors are returned if the client does not exist or is already migrated

### How to Run Backend

Requirements:
- Java 17
- Maven

Commands:
```bash
cd backend
mvn spring-boot:run

Backend runs on: -> http://localhost:8080


Frontend – Vue 3 + Vuetify
Description

The frontend provides:

A table of legacy clients

A “Migrate” button per client

A list of migrated clients

Snackbar feedback for success and errors

The frontend communicates with the backend via REST APIs.

How to Run Frontend

Requirements:

-> Node.js 18+

-> npm

Commands:

cd frontend
npm install
npm run dev

Frontend runs on: -> http://localhost:5173


