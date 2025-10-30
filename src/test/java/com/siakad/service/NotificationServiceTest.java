package com.siakad.service;

import com.siakad.repository.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class NotificationServiceTest {

    private EnrollmentService service;

    @BeforeEach
    void setup() {
        // Membuat NotificationService dummy tanpa lambda
        NotificationService notificationStub = new NotificationService() {
            @Override
            public void sendEmail(String email, String subject, String message) {
                // Tidak melakukan apa pun (stub)
            }

            @Override
            public void sendSMS(String phone, String message) {
                // Tidak melakukan apa pun (stub)
            }
        };

        service = new EnrollmentService(
                new StudentRepositoryStub(),
                new CourseRepositoryStub(),
                notificationStub,  // gunakan stub di sini
                new GradeCalculator()
        );
    }

    @Test
    void testValidateCreditLimit_WithinLimit() {
        assertTrue(service.validateCreditLimit("230109031", 18));
    }

    @Test
    void testValidateCreditLimit_ExceedsLimit() {
        assertFalse(service.validateCreditLimit("230109031", 30));
    }
}