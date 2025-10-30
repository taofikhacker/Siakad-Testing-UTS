package com.siakad.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class StudentTest {

    @Test
    void testConstructorAndGetters() {
        Student s = new Student("230109031", "Taofik", "taofik@pmc.ac.id", "Informatika", 3, 3.75, "ACTIVE");
        assertEquals("230109031", s.getStudentId());
        assertEquals("Taofik", s.getName());
        assertEquals("taofik@pmc.ac.id", s.getEmail());
        assertEquals("Informatika", s.getMajor());
        assertEquals(3, s.getSemester());
        assertEquals(3.75, s.getGpa());
        assertEquals("ACTIVE", s.getAcademicStatus());
    }

    @Test
    void testSetters() {
        Student s = new Student();
        s.setName("Budi");
        s.setGpa(2.8);
        s.setAcademicStatus("PROBATION");
        assertEquals("Budi", s.getName());
        assertEquals(2.8, s.getGpa());
        assertEquals("PROBATION", s.getAcademicStatus());
    }
}