package question2_student_api.question2_student_api;

import org.springframework.web.bind.annotation.*;
import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/students")
public class StudentController {
    
    // In-memory storage for students
    private static List<Student> students = new ArrayList<>();
    private static Long nextId = 1L;

    // Initialize with sample students
    static {
        students.add(new Student(nextId++, "Alice", "Johnson", "alice@example.com", "Computer Science", 3.8));
        students.add(new Student(nextId++, "Bob", "Smith", "bob@example.com", "Computer Science", 3.6));
        students.add(new Student(nextId++, "Charlie", "Brown", "charlie@example.com", "Mathematics", 3.5));
        students.add(new Student(nextId++, "Diana", "Miller", "diana@example.com", "Physics", 3.4));
        students.add(new Student(nextId++, "Eve", "Wilson", "eve@example.com", "Computer Science", 3.9));
    }

    // GET /api/students - Get all students
    @GetMapping
    public List<Student> getAllStudents() {
        return new ArrayList<>(students);
    }

    // GET /api/students/{studentId} - Get student by ID
    @GetMapping("/{studentId}")
    public Student getStudentById(@PathVariable Long studentId) {
        return students.stream()
                .filter(s -> s.getStudentId().equals(studentId))
                .findFirst()
                .orElse(null);
    }

    // GET /api/students/major/{major} - Get all students by major
    @GetMapping("/major/{major}")
    public List<Student> getStudentsByMajor(@PathVariable String major) {
        return students.stream()
                .filter(s -> s.getMajor().equalsIgnoreCase(major))
                .collect(Collectors.toList());
    }

    // GET /api/students/filter?gpa={minGpa} - Filter students with GPA >= minimum
    @GetMapping("/filter")
    public List<Student> filterStudentsByGpa(@RequestParam Double gpa) {
        return students.stream()
                .filter(s -> s.getGpa() >= gpa)
                .collect(Collectors.toList());
    }

    // POST /api/students - Register a new student
    @PostMapping
    public Student registerStudent(@RequestBody Student student) {
        student.setStudentId(nextId++);
        students.add(student);
        return student;
    }

    // PUT /api/students/{studentId} - Update student information
    @PutMapping("/{studentId}")
    public Student updateStudent(@PathVariable Long studentId, @RequestBody Student updatedStudent) {
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getStudentId().equals(studentId)) {
                updatedStudent.setStudentId(studentId);
                students.set(i, updatedStudent);
                return updatedStudent;
            }
        }
        return null;
    }
}
