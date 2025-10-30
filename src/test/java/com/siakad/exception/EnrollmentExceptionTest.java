package com.siakad.exception;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class  EnrollmentExceptionTest {

    @Test
    void testMessageConstructor() {
        EnrollmentException ex = new EnrollmentException("Test Message");
        assertEquals("Test Message", ex.getMessage());
    }

    @Test
    void testMessageAndCauseConstructor() {
        Throwable cause = new Throwable("Root Cause");
        EnrollmentException ex = new EnrollmentException("With Cause", cause);
        assertEquals("With Cause", ex.getMessage());
        assertEquals("Root Cause", ex.getCause().getMessage());
    }
}