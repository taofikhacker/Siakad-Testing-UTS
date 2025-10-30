package com.siakad.service;

import com.siakad.exception.*;
import com.siakad.model.Course;
import com.siakad.model.Enrollment;
import com.siakad.model.Student;
import com.siakad.repository.CourseRepository;
import com.siakad.repository.StudentRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

/**
 * ✅ Unit Test untuk EnrollmentService
 * Nama  : Taofik
 * NPM   : 230109031
 * Deskripsi: Menguji seluruh alur utama EnrollmentService tanpa mock atau stub.
 * Pom.xml disesuaikan untuk mendukung JaCoCo 90%+ coverage.
 */
class EnrollmentServiceTest {

    private EnrollmentService service;
    private StudentRepository studentRepo;
    private CourseRepository courseRepo;
    private NotificationService notificationService;
    private GradeCalculator gradeCalculator;
    private Map<String, Course> courseStorage;

    @BeforeEach
    void setup() {
        // Simpan course di memory agar bisa diubah/diperluas
        courseStorage = new HashMap<>();

        // Tambahkan beberapa course default
        courseStorage.put("IF101", new Course("IF101", "Pemrograman", 3, 30, 10, "Budi"));
        courseStorage.put("IF102", new Course("IF102", "Algoritma", 3, 10, 10, "Wahyu"));
        courseStorage.put("IF103", new Course("IF103", "Jaringan", 3, 20, 15, "Yusuf"));

        // Repository mahasiswa
        studentRepo = new StudentRepository() {
            @Override
            public Student findById(String studentId) {
                return switch (studentId) {
                    case "230109031" -> new Student("230109031", "taofik", "taofik@pmc.ac.id",
                            "Informatika", 3, 3.5, "ACTIVE");
                    case "S2" -> new Student("S2", "Budi", "budi@pmc.ac.id",
                            "Teknik Informatika", 3, 2.1, "SUSPENDED");
                    default -> null;
                };
            }

            @Override
            public void update(Student student) {
                // Tidak perlu implementasi untuk test
            }

            @Override
            public java.util.List<Course> getCompletedCourses(String studentId) {
                return java.util.List.of();
            }
        };

        // Repository mata kuliah
        courseRepo = new CourseRepository() {
            @Override
            public Course findByCourseCode(String courseCode) {
                return courseStorage.get(courseCode);
            }

            @Override
            public void update(Course course) {
                courseStorage.put(course.getCourseCode(), course);
            }

            @Override
            public boolean isPrerequisiteMet(String studentId, String courseCode) {
                // hanya IF101 yang memenuhi prasyarat
                return courseCode.equals("IF101");
            }
        };

        // Notification service dummy
        notificationService = new NotificationService() {
            @Override
            public void sendEmail(String email, String subject, String message) {
                System.out.println("📩 Email sent to " + email + ": " + subject);
            }

            @Override
            public void sendSMS(String phone, String message) {
                // no-op
            }
        };

        gradeCalculator = new GradeCalculator();

        service = new EnrollmentService(studentRepo, courseRepo, notificationService, gradeCalculator);
    }

    // ======================
    // ✅ TEST ENROLL COURSE
    // ======================

    @Test
    void testEnrollCourse_Success() {
        Enrollment enrollment = service.enrollCourse("230109031", "IF101");
        assertNotNull(enrollment);
        assertEquals("APPROVED", enrollment.getStatus());
        assertTrue(enrollment.getEnrollmentId().startsWith("ENR-"));
    }

    @Test
    void testEnrollCourse_StudentNotFound() {
        assertThrows(StudentNotFoundException.class, () -> service.enrollCourse("S999", "IF101"));
    }

    @Test
    void testEnrollCourse_StudentSuspended() {
        assertThrows(EnrollmentException.class, () -> service.enrollCourse("S2", "IF101"));
    }

    @Test
    void testEnrollCourse_CourseNotFound() {
        assertThrows(CourseNotFoundException.class, () -> service.enrollCourse("230109031", "IF404"));
    }

    @Test
    void testEnrollCourse_CourseFull() {
        assertThrows(CourseFullException.class, () -> service.enrollCourse("230109031", "IF102"));
    }

    @Test
    void testEnrollCourse_PrerequisiteNotMet() {
        // IF103 ada, tapi tidak memenuhi prasyarat
        assertThrows(PrerequisiteNotMetException.class, () -> service.enrollCourse("230109031", "IF103"));
    }

    // ==========================
    // ✅ TEST VALIDASI SKS
    // ==========================

    @Test
    void testValidateCreditLimit_TrueAndFalse() {
        assertTrue(service.validateCreditLimit("230109031", 18));
        assertFalse(service.validateCreditLimit("230109031", 30));
    }

    @Test
    void testValidateCreditLimit_StudentNotFound() {
        assertThrows(StudentNotFoundException.class, () -> service.validateCreditLimit("S999", 20));
    }

    // ==========================
    // ✅ TEST DROP COURSE
    // ==========================

    @Test
    void testDropCourse_Success() {
        assertDoesNotThrow(() -> service.dropCourse("230109031", "IF101"));
    }

    @Test
    void testDropCourse_StudentNotFound() {
        assertThrows(StudentNotFoundException.class, () -> service.dropCourse("S999", "IF101"));
    }

    @Test
    void testDropCourse_CourseNotFound() {
        assertThrows(CourseNotFoundException.class, () -> service.dropCourse("230109031", "IF404"));
    }
}
