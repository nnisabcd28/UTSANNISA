package com.praktikum.whitebox.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.*;

class ModelTest {



    @Test
    @DisplayName("Course addPrerequisite should initialize list when prerequisites is null")
    void course_AddPrerequisite_ShouldInitializeListWhenNull() {
        Course course = new Course();

        // Force prerequisites to be null
        course.setPrerequisites(null);

        // This should initialize the prerequisites list
        course.addPrerequisite("CS100");

        assertNotNull(course.getPrerequisites());
        assertEquals(1, course.getPrerequisites().size());
        assertTrue(course.getPrerequisites().contains("CS100"));
    }

    @Test
    @DisplayName("Course should handle empty prerequisites list")
    void course_ShouldHandleEmptyPrerequisites() {
        Course course = new Course();
        course.setPrerequisites(Collections.emptyList());

        assertNotNull(course.getPrerequisites());
        assertTrue(course.getPrerequisites().isEmpty());

        // Should still be able to add to empty list
        course.addPrerequisite("CS100");
        assertEquals(1, course.getPrerequisites().size());
    }

    @Test
    @DisplayName("Course should handle multiple addPrerequisite calls")
    void course_ShouldHandleMultipleAddPrerequisite() {
        Course course = new Course();

        course.addPrerequisite("CS100");
        course.addPrerequisite("MATH101");
        course.addPrerequisite("PHY101");

        assertEquals(3, course.getPrerequisites().size());
        assertTrue(course.getPrerequisites().containsAll(Arrays.asList("CS100", "MATH101", "PHY101")));
    }

    @Test
    @DisplayName("Course should handle duplicate prerequisites")
    void course_ShouldHandleDuplicatePrerequisites() {
        Course course = new Course();

        course.addPrerequisite("CS100");
        course.addPrerequisite("CS100"); // Duplicate

        assertEquals(2, course.getPrerequisites().size()); // Both should be added
    }

    @Test
    @DisplayName("Course constructor should initialize empty prerequisites list")
    void course_Constructor_ShouldInitializeEmptyPrerequisites() {
        Course course = new Course("CS101", "Programming", 3, 30, 15, "Dr. Smith");

        assertNotNull(course.getPrerequisites());
        assertTrue(course.getPrerequisites().isEmpty());
    }

    @Test
    @DisplayName("Course default constructor should initialize empty prerequisites list")
    void course_DefaultConstructor_ShouldInitializeEmptyPrerequisites() {
        Course course = new Course();

        assertNotNull(course.getPrerequisites());
        assertTrue(course.getPrerequisites().isEmpty());
    }

    @Test
    @DisplayName("Course should handle setting null prerequisites and then adding")
    void course_ShouldHandleNullPrerequisitesThenAdd() {
        Course course = new Course();

        // Set to null
        course.setPrerequisites(null);
        assertNotNull(course.getPrerequisites()); // Should be initialized to empty list

        // Add after setting to null
        course.addPrerequisite("CS100");
        assertEquals(1, course.getPrerequisites().size());
    }

    @Test
    @DisplayName("Course should handle large number of prerequisites")
    void course_ShouldHandleManyPrerequisites() {
        Course course = new Course();

        for (int i = 1; i <= 10; i++) {
            course.addPrerequisite("PREREQ" + i);
        }

        assertEquals(10, course.getPrerequisites().size());
        assertTrue(course.getPrerequisites().contains("PREREQ5"));
    }

    @Test
    @DisplayName("Course should handle special characters in prerequisite codes")
    void course_ShouldHandleSpecialCharactersInPrerequisites() {
        Course course = new Course();

        course.addPrerequisite("CS-101");
        course.addPrerequisite("MATH 201");
        course.addPrerequisite("PHY@301");

        assertEquals(3, course.getPrerequisites().size());
        assertTrue(course.getPrerequisites().contains("CS-101"));
        assertTrue(course.getPrerequisites().contains("MATH 201"));
        assertTrue(course.getPrerequisites().contains("PHY@301"));
    }
}