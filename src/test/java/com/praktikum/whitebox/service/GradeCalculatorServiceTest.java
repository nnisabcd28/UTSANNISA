package com.praktikum.whitebox.service;

import com.praktikum.whitebox.model.CourseGrade;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class GradeCalculatorTest {

    private GradeCalculatorService gradeCalculator;

    @BeforeEach
    void setUp() {
        gradeCalculator = new GradeCalculatorService();
    }

    @Test
    @DisplayName("Calculate GPA with empty list should return 0.0")
    void calculateGPA_WithEmptyList_ShouldReturnZero() {
        List<CourseGrade> emptyList = Collections.emptyList();
        double result = gradeCalculator.calculateGPA(emptyList);
        assertEquals(0.0, result);
    }

    @Test
    @DisplayName("Calculate GPA with null list should return 0.0")
    void calculateGPA_WithNullList_ShouldReturnZero() {
        double result = gradeCalculator.calculateGPA(null);
        assertEquals(0.0, result);
    }

    @Test
    @DisplayName("Calculate GPA with single course should return correct value")
    void calculateGPA_WithSingleCourse_ShouldReturnCorrectValue() {
        List<CourseGrade> grades = Arrays.asList(
                new CourseGrade("CS101", 3, 4.0)
        );
        double result = gradeCalculator.calculateGPA(grades);
        assertEquals(4.0, result);
    }

    @Test
    @DisplayName("Calculate GPA with multiple courses should return correct value")
    void calculateGPA_WithMultipleCourses_ShouldReturnCorrectValue() {
        List<CourseGrade> grades = Arrays.asList(
                new CourseGrade("CS101", 3, 4.0),
                new CourseGrade("CS102", 4, 3.0)
        );
        double result = gradeCalculator.calculateGPA(grades);
        assertEquals(3.43, result, 0.01);
    }

    @Test
    @DisplayName("Calculate GPA with zero credits should return 0.0")
    void calculateGPA_WithZeroCredits_ShouldReturnZero() {
        List<CourseGrade> grades = Arrays.asList(
                new CourseGrade("CS101", 0, 4.0),
                new CourseGrade("CS102", 0, 3.0)
        );
        double result = gradeCalculator.calculateGPA(grades);
        assertEquals(0.0, result);
    }

    @Test
    @DisplayName("Calculate GPA with invalid grade point should throw exception")
    void calculateGPA_WithInvalidGradePoint_ShouldThrowException() {
        List<CourseGrade> grades = Arrays.asList(
                new CourseGrade("CS101", 3, 5.0)
        );
        assertThrows(IllegalArgumentException.class, () -> {
            gradeCalculator.calculateGPA(grades);
        });
    }

    @Test
    @DisplayName("Calculate GPA with negative grade point should throw exception")
    void calculateGPA_WithNegativeGradePoint_ShouldThrowException() {
        List<CourseGrade> grades = Arrays.asList(
                new CourseGrade("CS101", 3, -1.0)
        );
        assertThrows(IllegalArgumentException.class, () -> {
            gradeCalculator.calculateGPA(grades);
        });
    }

    @Test
    @DisplayName("Determine academic status for semester 1 with high GPA should return ACTIVE")
    void determineAcademicStatus_ForSemester1WithHighGPA_ShouldReturnActive() {
        String result = gradeCalculator.determineAcademicStatus(3.5, 1);
        assertEquals("ACTIVE", result);
    }

    @Test
    @DisplayName("Determine academic status for semester 1 with low GPA should return PROBATION")
    void determineAcademicStatus_ForSemester1WithLowGPA_ShouldReturnProbation() {
        String result = gradeCalculator.determineAcademicStatus(1.9, 1);
        assertEquals("PROBATION", result);
    }

    @Test
    @DisplayName("Determine academic status for semester 3 with high GPA should return ACTIVE")
    void determineAcademicStatus_ForSemester3WithHighGPA_ShouldReturnActive() {
        String result = gradeCalculator.determineAcademicStatus(2.25, 3);
        assertEquals("ACTIVE", result);
    }

    @Test
    @DisplayName("Determine academic status for semester 3 with medium GPA should return PROBATION")
    void determineAcademicStatus_ForSemester3WithMediumGPA_ShouldReturnProbation() {
        String result = gradeCalculator.determineAcademicStatus(2.24, 3);
        assertEquals("PROBATION", result);
    }

    @Test
    @DisplayName("Determine academic status for semester 3 with low GPA should return SUSPENDED")
    void determineAcademicStatus_ForSemester3WithLowGPA_ShouldReturnSuspended() {
        String result = gradeCalculator.determineAcademicStatus(1.9, 3);
        assertEquals("SUSPENDED", result);
    }

    @Test
    @DisplayName("Determine academic status for semester 5 with high GPA should return ACTIVE")
    void determineAcademicStatus_ForSemester5WithHighGPA_ShouldReturnActive() {
        String result = gradeCalculator.determineAcademicStatus(2.5, 5);
        assertEquals("ACTIVE", result);
    }

    @Test
    @DisplayName("Determine academic status for semester 5 with medium GPA should return PROBATION")
    void determineAcademicStatus_ForSemester5WithMediumGPA_ShouldReturnProbation() {
        String result = gradeCalculator.determineAcademicStatus(2.49, 5);
        assertEquals("PROBATION", result);
    }

    @Test
    @DisplayName("Determine academic status for semester 5 with low GPA should return SUSPENDED")
    void determineAcademicStatus_ForSemester5WithLowGPA_ShouldReturnSuspended() {
        String result = gradeCalculator.determineAcademicStatus(1.9, 5);
        assertEquals("SUSPENDED", result);
    }

    @Test
    @DisplayName("Determine academic status with invalid GPA should throw exception")
    void determineAcademicStatus_WithInvalidGPA_ShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> {
            gradeCalculator.determineAcademicStatus(-1.0, 3);
        });
    }

    @Test
    @DisplayName("Determine academic status with invalid semester should throw exception")
    void determineAcademicStatus_WithInvalidSemester_ShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> {
            gradeCalculator.determineAcademicStatus(3.0, 0);
        });
    }

    @Test
    @DisplayName("Calculate max credits with high GPA should return 24")
    void calculateMaxCredits_WithHighGPA_ShouldReturn24() {
        int result = gradeCalculator.calculateMaxCredits(3.5);
        assertEquals(24, result);
    }

    @Test
    @DisplayName("Calculate max credits with medium GPA should return 21")
    void calculateMaxCredits_WithMediumGPA_ShouldReturn21() {
        int result = gradeCalculator.calculateMaxCredits(2.7);
        assertEquals(21, result);
    }

    @Test
    @DisplayName("Calculate max credits with low GPA should return 18")
    void calculateMaxCredits_WithLowGPA_ShouldReturn18() {
        int result = gradeCalculator.calculateMaxCredits(2.0);
        assertEquals(18, result);
    }

    @Test
    @DisplayName("Calculate max credits with very low GPA should return 15")
    void calculateMaxCredits_WithVeryLowGPA_ShouldReturn15() {
        int result = gradeCalculator.calculateMaxCredits(1.5);
        assertEquals(15, result);
    }

    @Test
    @DisplayName("Calculate max credits with invalid GPA should throw exception")
    void calculateMaxCredits_WithInvalidGPA_ShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> {
            gradeCalculator.calculateMaxCredits(-0.1);
        });
    }



    @Test
    @DisplayName("Calculate GPA with mixed zero and non-zero credits should work")
    void calculateGPA_WithMixedCredits_ShouldWork() {
        List<CourseGrade> grades = Arrays.asList(
                new CourseGrade("CS101", 0, 4.0),
                new CourseGrade("CS102", 3, 3.0)
        );
        double result = gradeCalculator.calculateGPA(grades);
        assertEquals(3.0, result);
    }

    @Test
    @DisplayName("Calculate GPA with decimal result should round correctly")
    void calculateGPA_WithDecimalResult_ShouldRoundCorrectly() {
        List<CourseGrade> grades = Arrays.asList(
                new CourseGrade("CS101", 3, 3.33),
                new CourseGrade("CS102", 3, 3.67)
        );
        double result = gradeCalculator.calculateGPA(grades);
        assertEquals(3.5, result);
    }

    @Test
    @DisplayName("Determine academic status with boundary values should work")
    void determineAcademicStatus_WithBoundaryValues_ShouldWork() {
        assertEquals("ACTIVE", gradeCalculator.determineAcademicStatus(2.0, 2));
        assertEquals("PROBATION", gradeCalculator.determineAcademicStatus(1.99, 2));
        assertEquals("ACTIVE", gradeCalculator.determineAcademicStatus(2.25, 4));
        assertEquals("PROBATION", gradeCalculator.determineAcademicStatus(2.24, 4));
        assertEquals("ACTIVE", gradeCalculator.determineAcademicStatus(2.5, 6));
        assertEquals("PROBATION", gradeCalculator.determineAcademicStatus(2.49, 6));
    }

    @Test
    @DisplayName("Calculate max credits with boundary GPA values should work")
    void calculateMaxCredits_WithBoundaryGPA_ShouldWork() {
        assertEquals(24, gradeCalculator.calculateMaxCredits(3.0));
        assertEquals(21, gradeCalculator.calculateMaxCredits(2.99));
        assertEquals(21, gradeCalculator.calculateMaxCredits(2.5));
        assertEquals(18, gradeCalculator.calculateMaxCredits(2.49));
        assertEquals(18, gradeCalculator.calculateMaxCredits(2.0));
        assertEquals(15, gradeCalculator.calculateMaxCredits(1.99));
    }
}