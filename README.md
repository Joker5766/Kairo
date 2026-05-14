# Kairo

Kairo is a collaborative DSA accountability platform designed to help friends and peer groups stay consistent with Data Structures & Algorithms practice together.

The platform focuses on tracking problem-solving activity, maintaining consistency, and encouraging collaborative growth through shared progress visibility.

---

# Features

## Current MVP
- Create DSA problem entries
- View tracked problems
- REST API architecture using Spring Boot
- Modular backend structure

## Planned Features
- Group-based accountability
- Daily consistency tracking
- Progress dashboards
- Streak system
- Leaderboards
- User authentication
- Problem statistics and analytics

---

# Tech Stack

## Frontend
- React
- Vite
- Tailwind CSS
- React Router

## Backend
- Java 17
- Spring Boot 3.5.14
- Spring Data JPA

## Database
- H2 Database (development)
- PostgreSQL/MySQL (planned)

---

# System Architecture

The backend follows a layered architecture pattern:

```text id="g2x8qp"
Client
↓
HTTP Request
↓
Controller Layer
↓
Service Layer
↓
Repository Layer
↓
Database
