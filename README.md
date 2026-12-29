# Lunas Gassi-Wetter

A full-stack web application for checking local dog-walking weather conditions and logging daily walks with Luna.

## Live Demo
- **App:** [gassi_wetter](https://gassi-wetter.onrender.com/) 

## Tech Stack
- **Backend:** Java, Spring Boot, Gradle, Spring Data JPA
- **Frontend:** React, TypeScript (German UI)
- **Database:** PostgreSQL (Docker Compose for local dev, Neon for production)
- **Weather API:** OpenWeatherMap (migrated from Open-Meteo)
- **Deployment:** Unified `Dockerfile` (Render + Neon)

## Key Features
- **Live Walking Weather Check:** Fetches current temperature, precipitation, and wind speed for Marl and automatically classifies walk conditions (e.g., *Gut*, *Vorsicht*).
- **Walk Log Tracker:** Records walk duration, automatically captured weather status, walker (`Jaehan`, `Philip`, `Beide`), and optional notes.
- **History Management:** Lists recent walks with timestamps and allows deleting entries.

## Project Structure
```text
gassi_wetter/
├── backend/                  # Spring Boot + Gradle API
│   ├── compose.yaml          # Local PostgreSQL setup
│   └── src/main/java/com/gassi/backend/
│       ├── config/           # CORS & app configuration
│       ├── walk/             # WalkLog entity, repository, service, controller
│       └── weather/          # WeatherService, WalkStatus, OpenWeatherMap & Open-Meteo clients
├── frontend/                 # React + TypeScript UI
└── Dockerfile                # Unified production build (Render + Neon)
```

## Getting Started (Local)

### 1. Start PostgreSQL
```bash
cd backend
docker compose up -d
```

### 2. Run Backend
```bash
cd backend
./gradlew bootRun
```
*(Make sure your OpenWeatherMap API key is configured in your environment variables / `application.properties`.)*

### 3. Run Frontend
```bash
cd frontend
npm install
npm run dev
```
