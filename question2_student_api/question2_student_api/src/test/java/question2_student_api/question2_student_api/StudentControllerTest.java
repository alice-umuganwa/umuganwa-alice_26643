package question2_student_api.question2_student_api;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.List;

public class StudentControllerTest {

    private StudentController studentController = new StudentController();

    @Test
    public void testGetAllStudents() {
        // Test: Get all students
        List<Student> students = studentController.getAllStudents();
        assertNotNull(students, "Students list should not be null");
        assertTrue(students.size() >= 5, "Should have at least 5 students");
    }

    @Test
    public void testGetStudentById() {
        // Test: Get student by ID
        Student student = studentController.getStudentById(1L);
        assertNotNull(student, "Student should not be null");
        assertEquals(1L, student.getStudentId(), "Student ID should be 1");
        assertEquals("Alice", student.getFirstName(), "First name should be Alice");
    }

    @Test
    public void testGetStudentsByComputerScienceMajor() {
        // Test: Filter students by Computer Science major
        List<Student> csStudents = studentController.getStudentsByMajor("Computer Science");
        assertNotNull(csStudents, "CS students list should not be null");
        assertTrue(csStudents.size() >= 3, "Should have at least 3 Computer Science students");
        
        // Verify all returned students are Computer Science majors
        for (Student student : csStudents) {
            assertEquals("Computer Science", student.getMajor(), "All returned students should be CS majors");
        }
    }

    @Test
    public void testFilterStudentsByGpa() {
        // Test: Filter students with GPA >= 3.5
        List<Student> highGpaStudents = studentController.filterStudentsByGpa(3.5);
        assertNotNull(highGpaStudents, "High GPA students list should not be null");
        assertTrue(highGpaStudents.size() >= 4, "Should have at least 4 students with GPA >= 3.5");
        
        // Verify all returned students have GPA >= 3.5
        for (Student student : highGpaStudents) {
            assertTrue(student.getGpa() >= 3.5, "All returned students should have GPA >= 3.5");
        }
    }

    @Test
    public void testRegisterNewStudent() {
        // Test: Register a new student
        int initialCount = studentController.getAllStudents().size();
        
        Student newStudent = new Student(null, "Frank", "Davis", "frank@example.com", "Engineering", 3.7);
        Student registered = studentController.registerStudent(newStudent);
        
        assertNotNull(registered, "Registered student should not be null");
        assertNotNull(registered.getStudentId(), "Student ID should be assigned");
        assertEquals("Frank", registered.getFirstName(), "First name should be Frank");
        assertEquals("Engineering", registered.getMajor(), "Major should be Engineering");
        assertEquals(3.7, registered.getGpa(), "GPA should be 3.7");
        
        int finalCount = studentController.getAllStudents().size();
        assertEquals(initialCount + 1, finalCount, "Student count should increase by 1");
    }

    @Test
    public void testUpdateStudent() {
        // Test: Update student information
        Student updatedStudent = new Student(1L, "Alice", "Johnson", "alice.new@example.com", "Computer Science", 3.95);
        Student result = studentController.updateStudent(1L, updatedStudent);
        
        assertNotNull(result, "Updated student should not be null");
        assertEquals(1L, result.getStudentId(), "Student ID should remain 1");
        assertEquals("alice.new@example.com", result.getEmail(), "Email should be updated");
        assertEquals(3.95, result.getGpa(), "GPA should be updated to 3.95");
    }

    @Test
    public void testSampleData() {
        // Test: At least 5 sample students with different majors and GPAs
        List<Student> allStudents = studentController.getAllStudents();
        
        assertEquals(5, allStudents.size(), "Should have exactly 5 initial students");
        assertEquals("Alice", allStudents.get(0).getFirstName());
        assertEquals("Bob", allStudents.get(1).getFirstName());
        assertEquals("Charlie", allStudents.get(2).getFirstName());
        assertEquals("Diana", allStudents.get(3).getFirstName());
        assertEquals("Eve", allStudents.get(4).getFirstName());
    }

    @Test
    public void testVariousMajorsAndGpas() {
        // Test: Students have different majors and GPAs
        List<Student> allStudents = studentController.getAllStudents();
        
        // Check for different majors
        boolean hasCS = allStudents.stream().anyMatch(s -> "Computer Science".equals(s.getMajor()));
        boolean hasMath = allStudents.stream().anyMatch(s -> "Mathematics".equals(s.getMajor()));
        boolean hasPhysics = allStudents.stream().anyMatch(s -> "Physics".equals(s.getMajor()));
        
        assertTrue(hasCS, "Should have Computer Science major");
        assertTrue(hasMath, "Should have Mathematics major");
        assertTrue(hasPhysics, "Should have Physics major");
        
        // Check for variety in GPAs
        assertEquals(3.8, allStudents.get(0).getGpa());
        assertEquals(3.6, allStudents.get(1).getGpa());
        assertEquals(3.5, allStudents.get(2).getGpa());
        assertEquals(3.4, allStudents.get(3).getGpa());
        assertEquals(3.9, allStudents.get(4).getGpa());
    }
}
