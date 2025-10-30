package com.siakad.service;

import com.siakad.repository.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

import static org.junit.jupiter.api.Assertions.*;

class EnrollmentServiceTest_Stub {

    private EnrollmentService service;

    @BeforeEach
    void setup() {
        NotificationService notificationStub = createNotificationServiceStub();

        service = new EnrollmentService(
                new StudentRepositoryStub(),
                new CourseRepositoryStub(),
                notificationStub,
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

    /**
     * Create a dynamic stub for NotificationService that handles any method.
     * Works even if NotificationService has multiple abstract methods.
     */
    private NotificationService createNotificationServiceStub() {
        InvocationHandler handler = new InvocationHandler() {
            @Override
            public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
                Class<?> returnType = method.getReturnType();

                // if method returns void, do nothing
                if (returnType.equals(void.class)) {
                    return null;
                }

                // handle primitive return types with default values
                if (returnType.equals(boolean.class)) {
                    return false;
                }
                if (returnType.equals(byte.class)) {
                    return (byte) 0;
                }
                if (returnType.equals(short.class)) {
                    return (short) 0;
                }
                if (returnType.equals(int.class)) {
                    return 0;
                }
                if (returnType.equals(long.class)) {
                    return 0L;
                }
                if (returnType.equals(float.class)) {
                    return 0f;
                }
                if (returnType.equals(double.class)) {
                    return 0d;
                }
                if (returnType.equals(char.class)) {
                    return '\0';
                }

                // default for reference types
                return null;
            }
        };

        return (NotificationService) Proxy.newProxyInstance(
                NotificationService.class.getClassLoader(),
                new Class[]{NotificationService.class},
                handler
        );
    }
}