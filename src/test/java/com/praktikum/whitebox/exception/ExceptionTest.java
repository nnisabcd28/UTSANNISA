package com.praktikum.whitebox.exception;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ExceptionTest {

    @Test
    @DisplayName("CourseFullException should work with message and cause")
    void courseFullException_WithMessageAndCause_ShouldWork() {
        Throwable cause = new RuntimeException("Root cause");
        CourseFullException exception = new CourseFullException("Course is full", cause);

        assertEquals("Course is full", exception.getMessage());
        assertEquals(cause, exception.getCause());
    }

    @Test
    @DisplayName("CourseNotFoundException should work with message and cause")
    void courseNotFoundException_WithMessageAndCause_ShouldWork() {
        Throwable cause = new RuntimeException("Root cause");
        CourseNotFoundException exception = new CourseNotFoundException("Course not found", cause);

        assertEquals("Course not found", exception.getMessage());
        assertEquals(cause, exception.getCause());
    }

    @Test
    @DisplayName("EnrollmentException should work with message and cause")
    void enrollmentException_WithMessageAndCause_ShouldWork() {
        Throwable cause = new RuntimeException("Root cause");
        EnrollmentException exception = new EnrollmentException("Enrollment error", cause);

        assertEquals("Enrollment error", exception.getMessage());
        assertEquals(cause, exception.getCause());
    }

    @Test
    @DisplayName("PrerequisiteNotMetException should work with message and cause")
    void prerequisiteNotMetException_WithMessageAndCause_ShouldWork() {
        Throwable cause = new RuntimeException("Root cause");
        PrerequisiteNotMetException exception = new PrerequisiteNotMetException("Prerequisite not met", cause);

        assertEquals("Prerequisite not met", exception.getMessage());
        assertEquals(cause, exception.getCause());
    }

    @Test
    @DisplayName("StudentNotFoundException should work with message and cause")
    void studentNotFoundException_WithMessageAndCause_ShouldWork() {
        Throwable cause = new RuntimeException("Root cause");
        StudentNotFoundException exception = new StudentNotFoundException("Student not found", cause);

        assertEquals("Student not found", exception.getMessage());
        assertEquals(cause, exception.getCause());
    }

    // Test tambahan untuk constructor dengan message saja
    @Test
    @DisplayName("CourseFullException should work with message only")
    void courseFullException_WithMessageOnly_ShouldWork() {
        CourseFullException exception = new CourseFullException("Course is full");
        assertEquals("Course is full", exception.getMessage());
        assertNull(exception.getCause());
    }

    @Test
    @DisplayName("CourseNotFoundException should work with message only")
    void courseNotFoundException_WithMessageOnly_ShouldWork() {
        CourseNotFoundException exception = new CourseNotFoundException("Course not found");
        assertEquals("Course not found", exception.getMessage());
        assertNull(exception.getCause());
    }

    @Test
    @DisplayName("EnrollmentException should work with message only")
    void enrollmentException_WithMessageOnly_ShouldWork() {
        EnrollmentException exception = new EnrollmentException("Enrollment error");
        assertEquals("Enrollment error", exception.getMessage());
        assertNull(exception.getCause());
    }

    @Test
    @DisplayName("PrerequisiteNotMetException should work with message only")
    void prerequisiteNotMetException_WithMessageOnly_ShouldWork() {
        PrerequisiteNotMetException exception = new PrerequisiteNotMetException("Prerequisite not met");
        assertEquals("Prerequisite not met", exception.getMessage());
        assertNull(exception.getCause());
    }

    @Test
    @DisplayName("StudentNotFoundException should work with message only")
    void studentNotFoundException_WithMessageOnly_ShouldWork() {
        StudentNotFoundException exception = new StudentNotFoundException("Student not found");
        assertEquals("Student not found", exception.getMessage());
        assertNull(exception.getCause());
    }

    // Test untuk exception chaining
    @Test
    @DisplayName("Exception should support chaining")
    void exception_ShouldSupportChaining() {
        Throwable rootCause = new IllegalArgumentException("Invalid input");
        Throwable intermediate = new RuntimeException("Processing error", rootCause);
        CourseFullException exception = new CourseFullException("Course operation failed", intermediate);

        assertEquals("Course operation failed", exception.getMessage());
        assertEquals(intermediate, exception.getCause());
        assertEquals(rootCause, exception.getCause().getCause());
    }

    // Test untuk empty message
    @Test
    @DisplayName("Exception should handle empty message")
    void exception_WithEmptyMessage_ShouldWork() {
        CourseFullException exception = new CourseFullException("");
        assertEquals("", exception.getMessage());

        CourseNotFoundException exception2 = new CourseNotFoundException("");
        assertEquals("", exception2.getMessage());
    }

    // Test untuk null message
    @Test
    @DisplayName("Exception should handle null message")
    void exception_WithNullMessage_ShouldWork() {
        CourseFullException exception = new CourseFullException(null);
        assertNull(exception.getMessage());

        CourseFullException exception2 = new CourseFullException(null, null);
        assertNull(exception2.getMessage());
        assertNull(exception2.getCause());
    }

    // Test untuk null cause
    @Test
    @DisplayName("Exception should handle null cause")
    void exception_WithNullCause_ShouldWork() {
        CourseFullException exception = new CourseFullException("Error", null);
        assertEquals("Error", exception.getMessage());
        assertNull(exception.getCause());
    }
}