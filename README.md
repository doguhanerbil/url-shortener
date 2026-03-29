# URL Shortener 🚀

A full-stack URL shortener application built with Spring Boot, PostgreSQL, Next.js, and Docker.

This project allows users to shorten long URLs, redirect using short links, and track click counts in real time through a simple and clean UI.

---

## Features

- Shorten long URLs
- Redirect short links to original URLs
- Track click counts
- Real-time stats update on the frontend
- Layered backend architecture
- Dockerized local setup
- Environment-based frontend configuration

---

## Tech Stack

### Backend
- Java 21
- Spring Boot
- Spring Data JPA
- PostgreSQL

### Frontend
- Next.js
- TypeScript
- Tailwind CSS
- shadcn/ui

### DevOps
- Docker
- Docker Compose

---

## Project Structure

    backend/
    frontend/
    docker-compose.yml
    README.md

---

## API Endpoints

### Create Short URL
POST /api/shorten

Request:

    {
      "originalUrl": "https://example.com"
    }

Response:

    {
      "shortCode": "abc12345",
      "shortUrl": "http://localhost:8080/api/abc12345",
      "clickCount": 0
    }

---

### Redirect to Original URL
GET /api/{shortCode}

Redirects the user to the original URL and increments click count.

---

### Get URL Stats
GET /api/stats/{shortCode}

Response:

    {
      "shortCode": "abc12345",
      "originalUrl": "https://example.com",
      "clickCount": 5
    }

---

## Environment Variables

### Frontend

Create:

    frontend/.env.local

Add:

    NEXT_PUBLIC_API_URL=http://localhost:8080

You can also use:

    frontend/.env.example

---

## Run Locally

    docker compose up --build

### Access

- Frontend: http://localhost:3000
- Backend: http://localhost:8080

---

## Database

PostgreSQL runs inside Docker.

- Internal container port: 5432
- Host machine port: 5433

If you want to connect from IntelliJ or another database client:

- Host: localhost
- Port: 5433
- Database: urlshortener
- Username: postgres
- Password: postgres

---

## Architecture

This project follows a layered backend structure:

- Controller
- Service
- Repository

This keeps responsibilities separated and makes the codebase easier to maintain and extend.

---

## Key Learnings

This project demonstrates:

- REST API design with Spring Boot
- DTO usage and request/response mapping
- Redirect handling and click tracking
- Fullstack integration between backend and frontend
- Docker-based local development
- Environment variable usage in Next.js

---

## Future Improvements

- Custom short aliases
- JWT authentication
- Redis caching
- Rate limiting
- Analytics dashboard
- Production deployment

---


## Author

Ahmet Doguhan Erbil