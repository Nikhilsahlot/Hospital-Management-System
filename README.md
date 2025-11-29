# Hospital Management System - Spring Boot REST API

A comprehensive Hospital Management System built with Spring Boot, Spring Data JPA, and Spring Security. This system manages patients, doctors, appointments, and departments with role-based authentication.

## Features

- **User Management**: Admin, Doctor, and Patient roles
- **Authentication**: HTTP Basic Authentication with role-based access control
- **Patient Management**: Patient registration and profile management
- **Doctor Management**: Doctor onboarding and profile management
- **Appointment System**: Create and manage appointments between patients and doctors
- **Department Management**: Organize doctors into hospital departments
- **Database**: H2 in-memory database with JPA/Hibernate

## Technologies Used

- Spring Boot 3.x
- Spring Data JPA
- Spring Security
- H2 Database
- Maven
- Lombok
- ModelMapper

## Getting Started

### Prerequisites

- Java 17 or higher
- Maven 3.6+
- Git

### Installation

1. **Clone the repository**
   ```bash
   git clone https://github.com/Nikhilsahlot/Hospital-Management-System.git
   cd Hospital-Management-System
   ```

2. **Build the project**
   ```bash
   mvn clean install
   ```

3. **Run the application**
   ```bash
   mvn spring-boot:run
   ```

4. **Access the application**
   - API Base URL: `http://localhost:8080/api/v1`
   - H2 Console: `http://localhost:8080/api/v1/h2-console`
     - JDBC URL: `jdbc:h2:mem:hmsdb`
     - Username: `sa`
     - Password: (leave empty)

## Default Admin User

When the application starts, a default admin user is automatically created:
- **Username**: `admin`
- **Password**: `admin123`
- **Role**: `ADMIN`

## API Testing Guide

Use Postman or any REST client to test the APIs. All requests require HTTP Basic Authentication.

### Step 1: Sign Up Users

#### 1.1 Sign up as Patient
**POST** `http://localhost:8080/api/v1/auth/signup`

**Headers:**
```
Content-Type: application/json
```

**Body:**
```json
{
    "username": "patient1",
    "password": "patient123",
    "roles": ["PATIENT"]
}
```

#### 1.2 Sign up as Doctor
**POST** `http://localhost:8080/api/v1/auth/signup`

**Headers:**
```
Content-Type: application/json
```

**Body:**
```json
{
    "username": "doctor1",
    "password": "doctor123",
    "roles": ["DOCTOR"]
}
```

### Step 2: Create Patient Profile

**POST** `http://localhost:8080/api/v1/patients/profile`

**Headers:**
```
Authorization: Basic cGF0aWVudDE6cGF0aWVudDEyMw== (patient1:patient123)
Content-Type: application/json
```

**Body:**
```json
{
    "name": "John Doe",
    "birthDate": "1990-01-15",
    "email": "patient1@example.com",
    "gender": "Male"
}
```

### Step 3: Onboard Doctor (Admin Only)

**POST** `http://localhost:8080/api/v1/admin/onBoardNewDoctor`

**Headers:**
```
Authorization: Basic YWRtaW46YWRtaW4xMjM= (admin:admin123)
Content-Type: application/json
```

**Body:**
```json
{
    "userId": 3,
    "name": "Dr. Johnson",
    "specialization": "Neurology",
    "experience": 8,
    "email": "doctor1@hospital.com"
}
```

*Note: userId should be the ID from APP_USER table (doctor1 will be ID=3)*

### Step 4: Create Appointment

**POST** `http://localhost:8080/api/v1/appointments/createAppointment`

**Headers:**
```
Authorization: Basic cGF0aWVudDE6cGF0aWVudDEyMw== (patient1:patient123)
Content-Type: application/json
```

**Body:**
```json
{
    "doctorId": 1,
    "appointmentDate": "2024-12-01",
    "appointmentTime": "10:00:00",
    "reason": "Consultation"
}
```

*Note: doctorId should be the ID from DOCTOR table (will be ID=1)*

### Step 5: View Appointments

#### 5.1 View Doctor's Appointments
**GET** `http://localhost:8080/api/v1/doctors/appointments`

**Headers:**
```
Authorization: Basic ZG9jdG9yMTpkb2N0b3IxMjM= (doctor1:doctor123)
```

#### 5.2 View All Appointments (Admin Only)
**GET** `http://localhost:8080/api/v1/appointments`

**Headers:**
```
Authorization: Basic YWRtaW46YWRtaW4xMjM= (admin:admin123)
```

### Step 6: Department Management (Admin Only)

#### 6.1 Create Department
**POST** `http://localhost:8080/api/v1/admin/departments`

**Headers:**
```
Authorization: Basic YWRtaW46YWRtaW4xMjM= (admin:admin123)
Content-Type: application/json
```

**Body:**
```json
{
    "name": "Neurology Department",
    "headDoctorId": 1
}
```

#### 6.2 Add Doctor to Department
**POST** `http://localhost:8080/api/v1/admin/departments/1/doctors/1`

**Headers:**
```
Authorization: Basic YWRtaW46YWRtaW4xMjM= (admin:admin123)
```

## Database Schema

After running the application, you can view the database tables in H2 Console:

### Key Tables:

**APP_USER**
```sql
SELECT * FROM APP_USER;
-- Contains user authentication data
```

**USER_ROLES**
```sql
SELECT * FROM USER_ROLES;
-- Maps users to their roles
```

**PATIENT**
```sql
SELECT * FROM PATIENT;
-- Patient profile information
```

**DOCTOR**
```sql
SELECT * FROM DOCTOR;
-- Doctor profile information
```

**APPOINTMENT**
```sql
SELECT * FROM APPOINTMENT;
-- Appointment records
```

**DEPARTMENT**
```sql
SELECT * FROM DEPARTMENT;
-- Hospital departments
```

**DEPARTMENT_DOCTORS**
```sql
SELECT * FROM DEPARTMENT_DOCTORS;
-- Many-to-many relationship between departments and doctors
```

## API Endpoints Summary

### Authentication
- `POST /api/v1/auth/signup` - User registration
- `POST /api/v1/auth/signin` - User login

### Patient Management
- `POST /api/v1/patients/profile` - Create patient profile
- `GET /api/v1/patients/profile` - Get patient profile

### Doctor Management
- `POST /api/v1/admin/onBoardNewDoctor` - Onboard new doctor (Admin)
- `GET /api/v1/admin/doctors` - Get all doctors (Admin)
- `GET /api/v1/doctors/myProfile` - Get doctor profile
- `PUT /api/v1/doctors/updateMe` - Update doctor profile

### Appointment Management
- `POST /api/v1/appointments/createAppointment` - Create appointment (Patient)
- `GET /api/v1/appointments` - Get all appointments (Admin)
- `GET /api/v1/doctors/appointments` - Get doctor's appointments (Doctor)
- `DELETE /api/v1/appointments/{id}` - Cancel appointment (Patient)

### Department Management
- `POST /api/v1/admin/departments` - Create department (Admin)
- `POST /api/v1/admin/departments/{deptId}/doctors/{doctorId}` - Add doctor to department (Admin)

### Admin Management
- `GET /api/v1/admin/patients` - Get all patients
- `GET /api/v1/admin/users` - Get all users

## Security

- **Authentication**: HTTP Basic Authentication
- **Authorization**: Role-based access control (ADMIN, DOCTOR, PATIENT)
- **Password Encryption**: BCrypt

## Error Handling

The API returns appropriate HTTP status codes:
- `200` - Success
- `201` - Created
- `400` - Bad Request
- `401` - Unauthorized
- `403` - Forbidden
- `404` - Not Found
- `500` - Internal Server Error

## Contributing

1. Fork the repository
2. Create a feature branch
3. Commit your changes
4. Push to the branch
5. Create a Pull Request
