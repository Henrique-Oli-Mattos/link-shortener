# Link Shortener - Backend (MVP)

> ⚠️ This project is just an **MVP** to test the use of **MongoDB** for the first time, learning how to work with **NoSQL databases**.

---

## 💻 Technologies Used

- Java 17
- Spring Boot
- MongoDB
- Mongo Express (for web-based database visualization)
- Docker & Docker Compose

---

## 🚀 Running with Docker (Recommended)

For first-time users, you can run the entire application and MongoDB using Docker:

1. Make sure you have **Docker** and installed.
2. In the project directory, run:

```bash
    docker-compose up --build -d
```
This will:

Build the backend image (Spring Boot)

Start the MongoDB container

Start Mongo Express (web interface to view database data)

After it starts, you can access:

Backend API: http://localhost:8080

Mongo Express: http://localhost:8081 (username: root, password: example)

---

## 🚀 Running Locally

If you want to run the backend locally on your machine, follow these steps:

Make sure you have Gradle and Java 17 installed.

Start only Mongo Express with Docker Compose to have the database running:

docker-compose up mongo-express -d


This ensures that MongoDB is already running in a container and your application can connect to it locally.

Run the backend locally:

./gradlew bootRun


The Spring Boot application will run at: http://localhost:8080

The backend is configured to connect to MongoDB running via Docker using localhost (for local development).

---
## ⚡ Available Endpoints

- POST /v1/encurtador/create – Creates a shortened link from an original URL.
- GET /v1/encurtador/{id} – Redirects to the original link based on the shortenLink.
---

## 🔧 Notes
- This project is just an MVP and does not include authentication or advanced security.

- All data is stored in MongoDB, a NoSQL database, which allows flexible document storage.

- For quick testing, you can use Mongo Express to view and manually insert data.
- To check if the Java application is working you can send a request to endpoint "/v1/statuscheck"

- You also can use index.html file for a better experience.