package com.praktikum.whitebox.service;

import com.praktikum.whitebox.exception.*;
import com.praktikum.whitebox.model.Course;
import com.praktikum.whitebox.model.Enrollment;
import com.praktikum.whitebox.model.Student;
import com.praktikum.whitebox.repository.CourseRepository;
import com.praktikum.whitebox.repository.StudentRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EnrollmentServiceAdditionalTest {

    @Mock
    private StudentRepository studentRepository;

    @Mock
    private CourseRepository courseRepository;

    @Mock
    private NotificationService notificationService;

    @Mock
    private GradeCalculatorService gradeCalculator;

    private EnrollmentService enrollmentService;

    @BeforeEach
    void setUp() {
        enrollmentService = new EnrollmentService(
                studentRepository, courseRepository, notificationService, gradeCalculator
        );
    }

    @Test
    @DisplayName("Enroll course with full capacity should throw CourseFullException")
    void enrollCourse_WithFullCapacity_ShouldThrowException() {
        Student student = new Student("ST001", "John Doe", "john@email.com",
                "Computer Science", 3, 3.5, "ACTIVE");
        Course course = new Course("CS101", "Programming", 3, 30, 30, "Dr. Smith"); // Full

        when(studentRepository.findById("ST001")).thenReturn(student);
        when(courseRepository.findByCourseCode("CS101")).thenReturn(course);

        assertThrows(CourseFullException.class, () -> {
            enrollmentService.enrollCourse("ST001", "CS101");
        });

        verify(courseRepository, never()).update(any());
        verify(notificationService, never()).sendEmail(anyString(), anyString(), anyString());
    }

    @Test
    @DisplayName("Enroll course with unmet prerequisites should throw PrerequisiteNotMetException")
    void enrollCourse_WithUnmetPrerequisites_ShouldThrowException() {
        Student student = new Student("ST001", "John Doe", "john@email.com",
                "Computer Science", 3, 3.5, "ACTIVE");
        Course course = new Course("CS201", "Advanced Programming", 3, 30, 10, "Dr. Johnson");

        when(studentRepository.findById("ST001")).thenReturn(student);
        when(courseRepository.findByCourseCode("CS201")).thenReturn(course);
        when(courseRepository.isPrerequisiteMet("ST001", "CS201")).thenReturn(false);

        assertThrows(PrerequisiteNotMetException.class, () -> {
            enrollmentService.enrollCourse("ST001", "CS201");
        });

        verify(courseRepository, never()).update(any());
        verify(notificationService, never()).sendEmail(anyString(), anyString(), anyString());
    }

    @Test
    @DisplayName("Enroll course with non-existent course should throw CourseNotFoundException")
    void enrollCourse_WithNonExistentCourse_ShouldThrowException() {
        Student student = new Student("ST001", "John Doe", "john@email.com",
                "Computer Science", 3, 3.5, "ACTIVE");

        when(studentRepository.findById("ST001")).thenReturn(student);
        when(courseRepository.findByCourseCode("CS999")).thenReturn(null);

        assertThrows(CourseNotFoundException.class, () -> {
            enrollmentService.enrollCourse("ST001", "CS999");
        });

        verify(courseRepository, never()).isPrerequisiteMet(anyString(), anyString());
        verify(courseRepository, never()).update(any());
        verify(notificationService, never()).sendEmail(anyString(), anyString(), anyString());
    }

    @Test
    @DisplayName("Validate credit limit exceeding max credits should return false")
    void validateCreditLimit_ExceedingMaxCredits_ShouldReturnFalse() {
        Student student = new Student("ST001", "John Doe", "john@email.com",
                "Computer Science", 3, 2.3, "ACTIVE"); // GPA 2.3 = max 18 credits

        when(studentRepository.findById("ST001")).thenReturn(student);
        when(gradeCalculator.calculateMaxCredits(2.3)).thenReturn(18);

        boolean result = enrollmentService.validateCreditLimit("ST001", 20); // Requesting 20 credits

        assertFalse(result);
        verify(gradeCalculator).calculateMaxCredits(2.3);
    }

    @Test
    @DisplayName("Validate credit limit with exact max credits should return true")
    void validateCreditLimit_WithExactMaxCredits_ShouldReturnTrue() {
        Student student = new Student("ST001", "John Doe", "john@email.com",
                "Computer Science", 3, 3.5, "ACTIVE"); // GPA 3.5 = max 24 credits

        when(studentRepository.findById("ST001")).thenReturn(student);
        when(gradeCalculator.calculateMaxCredits(3.5)).thenReturn(24);

        boolean result = enrollmentService.validateCreditLimit("ST001", 24); // Requesting exactly 24 credits

        assertTrue(result);
        verify(gradeCalculator).calculateMaxCredits(3.5);
    }

    @Test
    @DisplayName("Drop course should update enrollment count and send notification")
    void dropCourse_ShouldUpdateCountAndSendNotification() {
        Student student = new Student("ST001", "John Doe", "john@email.com",
                "Computer Science", 3, 3.5, "ACTIVE");
        Course course = new Course("CS101", "Programming", 3, 30, 20, "Dr. Smith");

        when(studentRepository.findById("ST001")).thenReturn(student);
        when(courseRepository.findByCourseCode("CS101")).thenReturn(course);

        enrollmentService.dropCourse("ST001", "CS101");

        verify(courseRepository).update(course);
        verify(notificationService).sendEmail("john@email.com",
                "Course Drop Confirmation",
                "You have dropped: Programming");
    }

    @Test
    @DisplayName("Drop course with non-existent student should throw StudentNotFoundException")
    void dropCourse_WithNonExistentStudent_ShouldThrowException() {
        when(studentRepository.findById("ST999")).thenReturn(null);

        assertThrows(StudentNotFoundException.class, () -> {
            enrollmentService.dropCourse("ST999", "CS101");
        });

        verify(courseRepository, never()).findByCourseCode(anyString());
        verify(courseRepository, never()).update(any());
        verify(notificationService, never()).sendEmail(anyString(), anyString(), anyString());
    }

    @Test
    @DisplayName("Drop course with non-existent course should throw CourseNotFoundException")
    void dropCourse_WithNonExistentCourse_ShouldThrowException() {
        Student student = new Student("ST001", "John Doe", "john@email.com",
                "Computer Science", 3, 3.5, "ACTIVE");

        when(studentRepository.findById("ST001")).thenReturn(student);
        when(courseRepository.findByCourseCode("CS999")).thenReturn(null);

        assertThrows(CourseNotFoundException.class, () -> {
            enrollmentService.dropCourse("ST001", "CS999");
        });

        verify(courseRepository, never()).update(any());
        verify(notificationService, never()).sendEmail(anyString(), anyString(), anyString());
    }
}