package com.siakad.exception;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class StudentNotFoundExceptionTest {

    @Test
    void testConstructorWithMessage() {
        StudentNotFoundException ex = new StudentNotFoundException("Mahasiswa tidak ditemukan");
        assertEquals("Mahasiswa tidak ditemukan", ex.getMessage());
        assertNull(ex.getCause());
    }

    @Test
    void testConstructorWithMessageAndCause() {
        Throwable cause = new RuntimeException("Database error");
        StudentNotFoundException ex = new StudentNotFoundException("Mahasiswa tidak ditemukan", cause);

        assertEquals("Mahasiswa tidak ditemukan", ex.getMessage());
        assertEquals(cause, ex.getCause());
    }
}