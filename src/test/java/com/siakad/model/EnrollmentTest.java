package com.siakad.model;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class EnrollmentTest {

    @Test
    void testEnrollment_DefaultConstructorAndSetters() {
        Enrollment enrollment = new Enrollment();
        LocalDateTime now = LocalDateTime.now();

        enrollment.setEnrollmentId("ENR-001");
        enrollment.setStudentId("230209010");
        enrollment.setCourseCode("IF101");
        enrollment.setEnrollmentDate(now);
        enrollment.setStatus("APPROVED");

        assertEquals("ENR-001", enrollment.getEnrollmentId());
        assertEquals("230209010", enrollment.getStudentId());
        assertEquals("IF101", enrollment.getCourseCode());
        assertEquals(now, enrollment.getEnrollmentDate());
        assertEquals("APPROVED", enrollment.getStatus());
    }

    @Test
    void testEnrollment_ParameterizedConstructor() {
        LocalDateTime date = LocalDateTime.of(2025, 10, 28, 10, 30);
        Enrollment enrollment = new Enrollment(
                "ENR-002",
                "230209011",
                "IF102",
                date,
                "PENDING"
        );

        assertEquals("ENR-002", enrollment.getEnrollmentId());
        assertEquals("230209011", enrollment.getStudentId());
        assertEquals("IF102", enrollment.getCourseCode());
        assertEquals(date, enrollment.getEnrollmentDate());
        assertEquals("PENDING", enrollment.getStatus());
    }

    @Test
    void testEnrollment_ChangeValuesAfterSet() {
        Enrollment enrollment = new Enrollment();
        LocalDateTime oldDate = LocalDateTime.of(2025, 1, 1, 0, 0);
        LocalDateTime newDate = LocalDateTime.of(2025, 12, 31, 23, 59);

        enrollment.setEnrollmentId("ENR-100");
        enrollment.setStudentId("S001");
        enrollment.setCourseCode("IF200");
        enrollment.setEnrollmentDate(oldDate);
        enrollment.setStatus("PENDING");

        // ubah nilainya
        enrollment.setEnrollmentId("ENR-999");
        enrollment.setStudentId("S009");
        enrollment.setCourseCode("IF201");
        enrollment.setEnrollmentDate(newDate);
        enrollment.setStatus("APPROVED");

        assertEquals("ENR-999", enrollment.getEnrollmentId());
        assertEquals("S009", enrollment.getStudentId());
        assertEquals("IF201", enrollment.getCourseCode());
        assertEquals(newDate, enrollment.getEnrollmentDate());
        assertEquals("APPROVED", enrollment.getStatus());
    }

    @Test
    void testEnrollment_NullSafety() {
        Enrollment enrollment = new Enrollment();

        enrollment.setEnrollmentId(null);
        enrollment.setStudentId(null);
        enrollment.setCourseCode(null);
        enrollment.setEnrollmentDate(null);
        enrollment.setStatus(null);

        assertNull(enrollment.getEnrollmentId());
        assertNull(enrollment.getStudentId());
        assertNull(enrollment.getCourseCode());
        assertNull(enrollment.getEnrollmentDate());
        assertNull(enrollment.getStatus());
    }
}