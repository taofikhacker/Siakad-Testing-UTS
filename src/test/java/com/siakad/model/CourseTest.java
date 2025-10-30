package com.siakad.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.List;

class CourseTest {

    @Test
    void testAddPrerequisite() {
        Course course = new Course();
        course.addPrerequisite("IF101");
        assertTrue(course.getPrerequisites().contains("IF101"));
    }

    @Test
    void testSettersAndGetters() {
        Course course = new Course();
        course.setCourseCode("IF202");
        course.setCourseName("Algoritma");
        course.setCredits(3);
        course.setCapacity(30);
        course.setEnrolledCount(25);
        course.setLecturer("Budi");

        assertEquals("IF202", course.getCourseCode());
        assertEquals("Algoritma", course.getCourseName());
        assertEquals(3, course.getCredits());
        assertEquals(30, course.getCapacity());
        assertEquals(25, course.getEnrolledCount());
        assertEquals("Budi", course.getLecturer());
    }

    @Test
    void testConstructorWithParameters() {
        Course course = new Course("IF303", "Kriptografi", 3, 20, 10, "Ibnu");
        assertEquals("IF303", course.getCourseCode());
        assertEquals("Kriptografi", course.getCourseName());
        assertEquals(3, course.getCredits());
        assertEquals(20, course.getCapacity());
        assertEquals(10, course.getEnrolledCount());
        assertEquals("Ibnu", course.getLecturer());
    }
}