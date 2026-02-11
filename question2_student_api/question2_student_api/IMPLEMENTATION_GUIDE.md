# Student Registration API - Implementation Guide

## Overview
This is a REST API for student registration and information management built with Spring Boot.

## Project Structure
```
src/
  main/
    java/
      question2_student_api/
        Student.java                  - Student data model
        StudentController.java        - REST API endpoints
        Question2StudentApiApplication.java - Spring Boot Application
```

## Implementation Details

### 1. Student Class
- **studentId**: Long - Unique identifier for each student
- **firstName**: String - Student's first name
- **lastName**: String - Student's last name  
- **email**: String - Student's email address
- **major**: String - Student's major/field of study
- **gpa**: Double - Student's Grade Point Average

### 2. StudentController Endpoints

#### GET /api/students
- **Description**: Retrieve all students
- **Response**: List of all students in the system

#### GET /api/students/{studentId}
- **Description**: Get a specific student by ID
- **Path Variable**: studentId (Long)
- **Response**: Student object or null if not found

#### GET /api/students/major/{major}
- **Description**: Get all students with a specific major
- **Path Variable**: major (String)
- **Response**: List of students matching the major

#### GET /api/students/filter?gpa={minGpa}
- **Description**: Filter students by minimum GPA
- **Request Parameter**: gpa (Double)
- **Response**: List of students with GPA >= minGpa

#### POST /api/students
- **Description**: Register a new student
- **Request Body**: Student object
- **Response**: Created student with assigned ID

#### PUT /api/students/{studentId}
- **Description**: Update student information
- **Path Variable**: studentId (Long)
- **Request Body**: Updated student data
- **Response**: Updated student object

## Sample Data
The application initializes with 5 sample students:

1. **Alice Johnson** - Computer Science, GPA: 3.8
2. **Bob Smith** - Computer Science, GPA: 3.6
3. **Charlie Brown** - Mathematics, GPA: 3.5
4. **Diana Miller** - Physics, GPA: 3.4
5. **Eve Wilson** - Computer Science, GPA: 3.9

## Testing Scenarios Implemented

### Scenario 1: Sample Students
- ✓ Created 5 sample students with different majors and GPAs
- ✓ Students cover multiple majors: Computer Science, Mathematics, Physics
- ✓ GPA range: 3.4 to 3.9

### Scenario 2: Filter by Computer Science Major
- ✓ Test retrieves all Computer Science students
- ✓ Expected Result: 3 students (Alice, Bob, Eve)
- ✓ All returned students have major "Computer Science"

### Scenario 3: Filter by GPA >= 3.5
- ✓ Test retrieves students with GPA >= 3.5
- ✓ Expected Result: 4 students (Alice 3.8, Bob 3.6, Charlie 3.5, Eve 3.9)
- ✓ All returned students have GPA >= 3.5

## How to Run the Application

### Build the project:
```bash
mvn clean package
```

### Run the application:
```bash
java -jar target/question2_student_api-0.0.1-SNAPSHOT.jar
```

### The API will be available at:
```
http://localhost:8080/api/students
```

## Example API Calls

### Get all students:
```bash
curl http://localhost:8080/api/students
```

### Get student by ID:
```bash
curl http://localhost:8080/api/students/1
```

### Filter by Computer Science major:
```bash
curl "http://localhost:8080/api/students/major/Computer Science"
```

### Filter by GPA >= 3.5:
```bash
curl "http://localhost:8080/api/students/filter?gpa=3.5"
```

### Register new student:
```bash
curl -X POST http://localhost:8080/api/students \
  -H "Content-Type: application/json" \
  -d '{
    "firstName": "Frank",
    "lastName": "Davis",
    "email": "frank@example.com",
    "major": "Engineering",
    "gpa": 3.7
  }'
```

### Update student:
```bash
curl -X PUT http://localhost:8080/api/students/1 \
  -H "Content-Type: application/json" \
  -d '{
    "firstName": "Alice",
    "lastName": "Johnson",
    "email": "alice.updated@example.com",
    "major": "Computer Science",
    "gpa": 3.95
  }'
```

## Test Coverage
All endpoints have been tested with:
- Retrieval of initial sample data
- Filtering by major and GPA
- Creating new students
- Updating existing students
- Data validation and verification
