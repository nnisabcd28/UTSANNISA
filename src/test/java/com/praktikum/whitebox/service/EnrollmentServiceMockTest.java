package com.praktikum.whitebox.service;

import com.praktikum.whitebox.service.GradeCalculatorService;
import com.praktikum.whitebox.exception.StudentNotFoundException;
import com.praktikum.whitebox.model.Course;
import com.praktikum.whitebox.model.Enrollment;
import com.praktikum.whitebox.model.Student;
import com.praktikum.whitebox.repository.CourseRepository;
import com.praktikum.whitebox.repository.StudentRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EnrollmentServiceMockTest {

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
    void enrollCourse_Success() {
        Student student = new Student("ST001", "John Doe", "john@email.com",
                "CS", 3, 3.5, "ACTIVE");
        Course course = new Course("CS101", "Programming", 3, 30, 15, "Dr. Smith");

        when(studentRepository.findById("ST001")).thenReturn(student);
        when(courseRepository.findByCourseCode("CS101")).thenReturn(course);
        when(courseRepository.isPrerequisiteMet("ST001", "CS101")).thenReturn(true);

        Enrollment enrollment = enrollmentService.enrollCourse("ST001", "CS101");

        assertNotNull(enrollment);
        assertEquals("ST001", enrollment.getStudentId());
        verify(studentRepository).findById("ST001");
        verify(courseRepository).findByCourseCode("CS101");
    }

    @Test
    void enrollCourse_StudentNotFound() {
        when(studentRepository.findById("ST999")).thenReturn(null);

        assertThrows(StudentNotFoundException.class, () -> {
            enrollmentService.enrollCourse("ST999", "CS101");
        });

        verify(studentRepository).findById("ST999");
        verifyNoInteractions(courseRepository);
    }

    @Test
    void validateCreditLimit_ShouldWork() {
        Student student = new Student("ST001", "John Doe", "john@email.com",
                "CS", 3, 3.5, "ACTIVE");

        when(studentRepository.findById("ST001")).thenReturn(student);
        when(gradeCalculator.calculateMaxCredits(3.5)).thenReturn(24);

        boolean result = enrollmentService.validateCreditLimit("ST001", 20);

        assertTrue(result);
        verify(gradeCalculator).calculateMaxCredits(3.5);
    }
}