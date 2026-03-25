# 🚀 Job Tracker API

A backend REST API built using Spring Boot to manage and track job applications efficiently.

## ✨ Features

* Add new job applications
* View all job entries
* Update job details
* Delete job records

## 🛠️ Tech Stack

* Java 21
* Spring Boot
* Spring Data JPA
* H2 Database
* Maven

## 🧱 Architecture

* Controller → Handles API requests
* Repository → Handles database operations
* Model → Represents data structure

## 🔗 API Endpoints

| Method | Endpoint   | Description  |
| ------ | ---------- | ------------ |
| POST   | /jobs      | Add job      |
| GET    | /jobs      | Get all jobs |
| PUT    | /jobs/{id} | Update job   |
| DELETE | /jobs/{id} | Delete job   |

## ▶️ Run Locally

```bash
mvnw.cmd spring-boot:run
```

## 📌 Sample Request

```json
{
  "companyName": "Infosys",
  "role": "Software Engineer",
  "status": "Applied",
  "location": "Bangalore"
}
```

## 🚀 Future Improvements

* Add authentication (JWT)
* Connect MySQL database
* Add frontend UI

## 👩‍💻 Author

Infant Lidwina
