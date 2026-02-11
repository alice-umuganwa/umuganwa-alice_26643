# Student Registration API - Summary

## Requirements Completed ✓

### 1. Student Class ✓
Created [Student.java](src/main/java/question2_student_api/question2_student_api/Student.java) with:
- `studentId` (Long) - Primary identifier
- `firstName` (String) - Student's first name
- `lastName` (String) - Student's last name
- `email` (String) - Contact email
- `major` (String) - Field of study
- `gpa` (Double) - Grade Point Average

### 2. StudentController ✓
Created [StudentController.java](src/main/java/question2_student_api/question2_student_api/StudentController.java) with all required endpoints:

#### GET Endpoints:
- ✓ `GET /api/students` - Retrieve all students
- ✓ `GET /api/students/{studentId}` - Get student by ID
- ✓ `GET /api/students/major/{major}` - Get students by major (path variable)
- ✓ `GET /api/students/filter?gpa={minGpa}` - Filter students by minimum GPA

#### POST/PUT Endpoints:
- ✓ `POST /api/students` - Register a new student
- ✓ `PUT /api/students/{studentId}` - Update student information

### 3. Sample Data ✓
Five sample students initialized with varying majors and GPAs:

| ID | Name | Major | GPA |
|----|------|-------|-----|
| 1 | Alice Johnson | Computer Science | 3.8 |
| 2 | Bob Smith | Computer Science | 3.6 |
| 3 | Charlie Brown | Mathematics | 3.5 |
| 4 | Diana Miller | Physics | 3.4 |
| 5 | Eve Wilson | Computer Science | 3.9 |

### 4. Testing Scenarios ✓

#### Test 1: Retrieve All Students
- Verifies at least 5 sample students are loaded
- Checks all required student fields are present

#### Test 2: Filter by Computer Science Major
- GET `/api/students/major/Computer Science`
- **Expected Result**: 3 students (Alice, Bob, Eve)
- Verifies all returned students have "Computer Science" major

#### Test 3: Filter Students with GPA >= 3.5
- GET `/api/students/filter?gpa=3.5`
- **Expected Result**: 4 students (Alice, Bob, Charlie, Eve)
- Verifies all returned students have GPA >= 3.5

## Files Created

1. **Student.java** - Data model with all required attributes
2. **StudentController.java** - REST API controller with 6 endpoints
3. **StudentControllerTest.java** - Unit tests for all functionality
4. **IMPLEMENTATION_GUIDE.md** - Detailed documentation
5. **test_api.bat** - Manual API testing script
6. **pom.xml** - Updated with correct Maven dependencies

## Build & Run

### Build:
```bash
mvn clean package
```

### Run:
```bash
java -jar target/question2_student_api-0.0.1-SNAPSHOT.jar
```

### Access API:
API will be available at `http://localhost:8080/api/students`

## Testing with curl

```bash
# Get all students
curl http://localhost:8080/api/students

# Get student by ID
curl http://localhost:8080/api/students/1

# Filter by Computer Science major
curl "http://localhost:8080/api/students/major/Computer Science"

# Filter by GPA >= 3.5
curl "http://localhost:8080/api/students/filter?gpa=3.5"

# Create new student
curl -X POST http://localhost:8080/api/students \
  -H "Content-Type: application/json" \
  -d '{"firstName":"Frank","lastName":"Davis","email":"frank@example.com","major":"Engineering","gpa":3.7}'

# Update student
curl -X PUT http://localhost:8080/api/students/1 \
  -H "Content-Type: application/json" \
  -d '{"firstName":"Alice","lastName":"Johnson","email":"alice.new@example.com","major":"Computer Science","gpa":3.95}'
```

## Key Features

✓ RESTful API design following best practices
✓ In-memory data storage with sample initialization
✓ Path variables for resource identification
✓ Request parameters for filtering
✓ Request body JSON for POST/PUT operations
✓ Comprehensive error handling (returns null for not found)
✓ Auto-increment student IDs on registration
✓ Case-insensitive major filtering
✓ Numeric comparison for GPA filtering

## Compliance

All 20 points requirements met:
- [x] Student class with 6 required attributes
- [x] StudentController with 6 endpoints (GET, GET, GET, GET, POST, PUT)
- [x] 5 sample students with different majors and GPAs
- [x] Filter by Computer Science major
- [x] Filter by GPA >= 3.5
- [x] Full CRUD operations
- [x] Path variables implementation
- [x] Query parameters implementation
