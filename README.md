# University Student Registration Management System (USRMS)

A Spring Boot RESTful Web API application for managing student registrations and course enrollments.

## Technology Stack
* **Java 25**
* **Spring Boot 4.x** (Web, Data JPA, Validation)
* **PostgreSQL 18** (Docker Compose)
* **Lombok** (Data mapping annotations)

## Setup & Running the Application

### 1. Prerequisites
Ensure you have Docker and Java 25 installed on your machine.

### 2. Start the Database
Spin up the PostgreSQL database container:
```bash
docker compose up -d
```

### 3. Run Tests
Verify the installation by running the test suite:
```bash
./mvnw test
```

### 4. Run the Application
Start the Spring Boot application server:
```bash
./mvnw spring-boot:run
```
The server will start on port `8080` with context path `/api/v1`.

---

## API Endpoints

All endpoints are hosted under the context path `/api/v1`.

### 1. Present All Students
* **Method & URL**: `GET /api/v1/students`
* **Description**: Lists all students in the system (including their registered courses and calculated total credit score), sorted by last name in ascending order.
* **Response Format**: JSON List

### 2. Present Honor Roll Students
* **Method & URL**: `GET /api/v1/students/honor-roll`
* **Description**: Lists all honor roll students (registered for at least one course with a credit score of 5 or above), sorted by last name in ascending order.
* **Response Format**: JSON List

### 3. Register a Student
* **Method & URL**: `POST /api/v1/students?courseId={courseId}`
* **Description**: Registers a new student and enrolls them into the course specified by `courseId`.
* **Headers**: `Content-Type: application/json`
* **Request Body Example**:
  ```json
  {
    "matricNumber": "E776",
    "firstName": "Jane",
    "lastName": "Dougherty",
    "dateOfAdmission": "2026-06-15"
  }
  ```
* **Response Status**: `201 Created`
* **Response Format**: JSON Object (`StudentResponse`)

---

## API Requests Demonstration
A standard HTTP requests file containing all three endpoint calls can be found in [test.http](file:///Users/admin/MIU-Projects/SE/usrms-app/src/test/java/org/example/usrmsapp/test.http).
