@echo off
REM Student API Testing Script
REM This script demonstrates the REST API endpoints

echo ============================================
echo Student Registration API - Test Script
echo ============================================
echo.

echo 1. Get all students
curl http://localhost:8080/api/students
echo.
echo.

echo 2. Get student by ID (1)
curl http://localhost:8080/api/students/1
echo.
echo.

echo 3. Filter students by Computer Science major
curl "http://localhost:8080/api/students/major/Computer Science"
echo.
echo.

echo 4. Filter students with GPA greater than or equal to 3.5
curl "http://localhost:8080/api/students/filter?gpa=3.5"
echo.
echo.

echo 5. Register a new student
curl -X POST http://localhost:8080/api/students ^
  -H "Content-Type: application/json" ^
  -d "{\"firstName\":\"Frank\",\"lastName\":\"Davis\",\"email\":\"frank@example.com\",\"major\":\"Engineering\",\"gpa\":3.7}"
echo.
echo.

echo 6. Update student with ID 1
curl -X PUT http://localhost:8080/api/students/1 ^
  -H "Content-Type: application/json" ^
  -d "{\"firstName\":\"Alice\",\"lastName\":\"Johnson\",\"email\":\"alice.updated@example.com\",\"major\":\"Computer Science\",\"gpa\":3.95}"
echo.
echo.

echo All tests completed!
pause
