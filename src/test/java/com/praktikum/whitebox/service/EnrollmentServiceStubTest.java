package com.praktikum.whitebox.service;

import com.praktikum.whitebox.service.GradeCalculatorService;
import com.praktikum.whitebox.exception.EnrollmentException;
import com.praktikum.whitebox.model.Course;
import com.praktikum.whitebox.model.Enrollment;
import com.praktikum.whitebox.model.Student;
import com.praktikum.whitebox.repository.CourseRepository;
import com.praktikum.whitebox.repository.StudentRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EnrollmentServiceStubTest {

    private EnrollmentService enrollmentService;
    private StudentRepository studentRepository;
    private CourseRepository courseRepository;
    private NotificationService notificationService;
    private GradeCalculatorService gradeCalculator;

    // Stub implementations
    static class StudentRepositoryStub implements StudentRepository {
        private Student studentToReturn;

        public void setStudentToReturn(Student student) {
            this.studentToReturn = student;
        }

        @Override
        public Student findById(String studentId) {
            return studentToReturn;
        }

        @Override
        public void update(Student student) {
            // Do nothing for stub
        }

        @Override
        public java.util.List<Course> getCompletedCourses(String studentId) {
            return java.util.Collections.emptyList();
        }
    }

    static class CourseRepositoryStub implements CourseRepository {
        private Course courseToReturn;
        private boolean prerequisiteMet = true;

        public void setCourseToReturn(Course course) {
            this.courseToReturn = course;
        }

        public void setPrerequisiteMet(boolean met) {
            this.prerequisiteMet = met;
        }

        @Override
        public Course findByCourseCode(String courseCode) {
            return courseToReturn;
        }

        @Override
        public void update(Course course) {
            // Do nothing for stub
        }

        @Override
        public boolean isPrerequisiteMet(String studentId, String courseCode) {
            return prerequisiteMet;
        }
    }

    static class NotificationServiceStub implements NotificationService {
        @Override
        public void sendEmail(String email, String subject, String message) {
            // Do nothing for stub
        }

        @Override
        public void sendSMS(String phone, String message) {
            // Do nothing for stub
        }
    }

    @BeforeEach
    void setUp() {
        studentRepository = new StudentRepositoryStub();
        courseRepository = new CourseRepositoryStub();
        notificationService = new NotificationServiceStub();
        gradeCalculator = new GradeCalculatorService();

        enrollmentService = new EnrollmentService(
                studentRepository, courseRepository, notificationService, gradeCalculator
        );
    }

    @Test
    @DisplayName("Enroll course with valid student and course should succeed")
    void enrollCourse_WithValidData_ShouldReturnEnrollment() {
        // Arrange
        Student student = new Student("ST001", "John Doe", "john@email.com",
                "Computer Science", 3, 3.5, "ACTIVE");
        Course course = new Course("CS101", "Programming", 3, 30, 15, "Dr. Smith");

        ((StudentRepositoryStub) studentRepository).setStudentToReturn(student);
        ((CourseRepositoryStub) courseRepository).setCourseToReturn(course);

        // Act
        Enrollment enrollment = enrollmentService.enrollCourse("ST001", "CS101");

        // Assert
        assertNotNull(enrollment);
        assertEquals("ST001", enrollment.getStudentId());
        assertEquals("CS101", enrollment.getCourseCode());
        assertEquals("APPROVED", enrollment.getStatus());
        assertNotNull(enrollment.getEnrollmentDate());
    }

    @Test
    @DisplayName("Enroll course with suspended student should throw exception")
    void enrollCourse_WithSuspendedStudent_ShouldThrowException() {
        // Arrange
        Student student = new Student("ST002", "Jane Doe", "jane@email.com",
                "Computer Science", 4, 1.5, "SUSPENDED");
        Course course = new Course("CS101", "Programming", 3, 30, 15, "Dr. Smith");

        ((StudentRepositoryStub) studentRepository).setStudentToReturn(student);
        ((CourseRepositoryStub) courseRepository).setCourseToReturn(course);

        // Act & Assert
        assertThrows(EnrollmentException.class, () -> {
            enrollmentService.enrollCourse("ST002", "CS101");
        });
    }

    @Test
    @DisplayName("Validate credit limit within allowed range should return true")
    void validateCreditLimit_WithinAllowedRange_ShouldReturnTrue() {
        // Arrange
        Student student = new Student("ST005", "Charlie Wilson", "charlie@email.com",
                "Computer Science", 3, 3.5, "ACTIVE");

        ((StudentRepositoryStub) studentRepository).setStudentToReturn(student);

        // Act
        boolean result = enrollmentService.validateCreditLimit("ST005", 20);

        // Assert
        assertTrue(result);
    }
}