# 🚀 AI-Powered DevOps Incident Tracker

A backend application built using **Spring Boot** for managing production incidents. The application provides REST APIs for incident management, search, filtering, pagination, dashboard analytics, and a rule-based AI Incident Analyzer.

---

## 📌 Features

- ✅ Create, Read, Update and Delete (CRUD) Incidents
- 🔍 Search Incidents by Service Name
- 🎯 Filter Incidents by Severity
- 📄 Pagination Support
- 📊 Dashboard Analytics
- 🤖 AI Incident Analyzer
- 📖 Swagger API Documentation
- ✅ Request Validation
- ⚠️ Global Exception Handling

---

## 🛠️ Tech Stack

- Java 17
- Spring Boot
- Spring Data JPA
- Hibernate
- H2 Database
- Maven
- Swagger (OpenAPI)
- Lombok
- Git

---

# 📂 Project Structure

```
src
 └── main
      ├── controller
      ├── service
      ├── repository
      ├── entity
      ├── dto
      ├── enums
      ├── exception
      ├── config
      └── resources
```

---

# 🏗️ Architecture

```
                Client (Postman / Swagger)

                          │
                          ▼

                  REST Controller Layer

                          │
                          ▼

                    Service Layer
          (Business Logic + AI Analysis)

                          │
                          ▼

                  Repository Layer

                          │
                          ▼

                     H2 Database
```

---

# 📌 REST API Endpoints

| Method | Endpoint | Description |
|---------|----------|-------------|
| POST | `/api/incidents` | Create Incident |
| GET | `/api/incidents` | Get All Incidents |
| GET | `/api/incidents/{id}` | Get Incident by ID |
| PUT | `/api/incidents/{id}` | Update Incident |
| DELETE | `/api/incidents/{id}` | Delete Incident |
| GET | `/api/incidents/search?serviceName=Payment` | Search by Service Name |
| GET | `/api/incidents/filter?severity=HIGH` | Filter by Severity |
| GET | `/api/incidents/page?page=0&size=5` | Pagination |
| GET | `/api/dashboard` | Dashboard Analytics |
| POST | `/api/incidents/analyze` | AI Incident Analyzer |

---

# 📖 Swagger UI

![Swagger UI](images/swagger-ui.png)

---

# 📷 Create Incident API

![Create Incident](images/incident.png)

---

# 🤖 AI Incident Analyzer

The analyzer predicts the incident category, severity, confidence score, and provides troubleshooting suggestions based on the incident description.

### Example Request

```json
{
  "description": "Payment API failed because database timeout occurred."
}
```

### Example Response

```json
{
  "category": "Database",
  "severity": "HIGH",
  "confidence": 95,
  "suggestion": "Check database connectivity and restart the connection pool."
}
```

### Screenshot

![AI Analysis](images/ai-analysis.png)

---

# 📊 Dashboard API

Returns a summary of incidents including:

- Total Incidents
- Open Incidents
- Resolved Incidents
- Critical Incidents

### Screenshot

![Dashboard](images/dashboard.png)

---

# ▶️ Running the Project

## Clone Repository

```bash
git clone https://github.com/lokhandesk7278/ai-powered-devops-incident-tracker.git
```

Move into the project directory

```bash
cd ai-powered-devops-incident-tracker
```

Run using Maven Wrapper

### Windows

```bash
mvnw.cmd spring-boot:run
```

### Linux / macOS

```bash
./mvnw spring-boot:run
```

Application starts at

```
http://localhost:8080
```

---

# 📖 API Documentation

Open Swagger UI

```
http://localhost:8080/swagger-ui/index.html
```

---

# 🚀 Future Improvements

- PostgreSQL Integration
- Docker Support
- JWT Authentication
- Gemini AI Integration
- Cloud Deployment
- Email Notifications
- Role-Based Access Control

---

# 👩‍💻 Author

**Shravani Lokhande**

GitHub: https://github.com/lokhandesk7278

LinkedIn: https://www.linkedin.com/in/shravani-lokhande-3a76b0247
