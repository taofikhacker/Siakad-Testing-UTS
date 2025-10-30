package com.siakad.service;

import com.siakad.model.CourseGrade;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class GradeCalculatorTest {

    private final GradeCalculator calc = new GradeCalculator();

    // ============================
    // TEST calculateGPA()
    // ============================

    @Test
    void testCalculateGPA_Normal() {
        List<CourseGrade> grades = List.of(
                new CourseGrade("IF101", 3, 4.0),
                new CourseGrade("IF102", 2, 3.0)
        );
        assertEquals(3.6, calc.calculateGPA(grades));
    }

    @Test
    void testCalculateGPA_InvalidGradeTooHigh() {
        List<CourseGrade> grades = List.of(new CourseGrade("IF101", 3, 5.0));
        assertThrows(IllegalArgumentException.class, () -> calc.calculateGPA(grades));
    }

    @Test
    void testCalculateGPA_InvalidGradeNegative() {
        List<CourseGrade> grades = List.of(new CourseGrade("IF101", 3, -1.0));
        assertThrows(IllegalArgumentException.class, () -> calc.calculateGPA(grades));
    }

    @Test
    void testCalculateGPA_EmptyList() {
        assertEquals(0.0, calc.calculateGPA(List.of()));
    }

    @Test
    void testCalculateGPA_NullList() {
        assertEquals(0.0, calc.calculateGPA(null));
    }

    @Test
    void testCalculateGPA_ZeroCredits() {
        List<CourseGrade> grades = List.of(new CourseGrade("IF101", 0, 4.0));
        assertEquals(0.0, calc.calculateGPA(grades));
    }

    // ============================
    // TEST determineAcademicStatus()
    // ============================

    @Test
    void testDetermineAcademicStatus_Semester12() {
        assertEquals("ACTIVE", calc.determineAcademicStatus(2.1, 1));
        assertEquals("PROBATION", calc.determineAcademicStatus(1.5, 2));
    }

    @Test
    void testDetermineAcademicStatus_Semester34() {
        assertEquals("ACTIVE", calc.determineAcademicStatus(2.3, 3));
        assertEquals("PROBATION", calc.determineAcademicStatus(2.1, 4));
        assertEquals("SUSPENDED", calc.determineAcademicStatus(1.5, 4));
    }

    @Test
    void testDetermineAcademicStatus_Semester5Plus() {
        assertEquals("ACTIVE", calc.determineAcademicStatus(3.0, 5));
        assertEquals("PROBATION", calc.determineAcademicStatus(2.3, 6));
        assertEquals("SUSPENDED", calc.determineAcademicStatus(1.5, 8));
    }

    @Test
    void testDetermineAcademicStatus_InvalidGpaOrSemester() {
        assertThrows(IllegalArgumentException.class, () -> calc.determineAcademicStatus(-0.5, 1));
        assertThrows(IllegalArgumentException.class, () -> calc.determineAcademicStatus(4.5, 2));
        assertThrows(IllegalArgumentException.class, () -> calc.determineAcademicStatus(3.0, 0));
    }

    // ============================
    // TEST calculateMaxCredits()
    // ============================

    @Test
    void testCalculateMaxCredits_AllRanges() {
        assertEquals(24, calc.calculateMaxCredits(3.5)); // >= 3.0
        assertEquals(21, calc.calculateMaxCredits(2.8)); // >= 2.5
        assertEquals(18, calc.calculateMaxCredits(2.2)); // >= 2.0
        assertEquals(15, calc.calculateMaxCredits(1.9)); // < 2.0
    }

    @Test
    void testCalculateMaxCredits_InvalidGpa() {
        assertThrows(IllegalArgumentException.class, () -> calc.calculateMaxCredits(-1.0));
        assertThrows(IllegalArgumentException.class, () -> calc.calculateMaxCredits(4.5));
    }
}
