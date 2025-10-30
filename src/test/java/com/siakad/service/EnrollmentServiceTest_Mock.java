package com.siakad.service;

import com.siakad.exception.*;
import com.siakad.model.*;
import com.siakad.repository.*;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.extension.ExtendWith;

@ExtendWith(MockitoExtension.class)
class EnrollmentServiceTest_Mock {

    @Mock private StudentRepository studentRepository;
    @Mock private CourseRepository courseRepository;
    @Mock private NotificationService notificationService;
    @Mock private GradeCalculator gradeCalculator;
    @InjectMocks private EnrollmentService service;

    @Test
    void testEnrollCourse_Success() {
        Student student = new Student("230109031", "taofik", "taofik@pmc.ac.id", "TI", 3, 3.5, "ACTIVE");
        Course course = new Course("IF101", "Pemrograman", 3, 30, 25, "Budi");

        when(studentRepository.findById("230109031")).thenReturn(student);
        when(courseRepository.findByCourseCode("IF101")).thenReturn(course);
        when(courseRepository.isPrerequisiteMet("230109031", "IF101")).thenReturn(true);

        assertDoesNotThrow(() -> service.enrollCourse("230109031", "IF101"));
        verify(notificationService).sendEmail(eq("taofik@pmc.ac.id"), any(), contains("Pemrograman"));
    }

    @Test
    void testEnrollCourse_StudentNotFound() {
        when(studentRepository.findById("X")).thenReturn(null);
        assertThrows(StudentNotFoundException.class, () -> service.enrollCourse("X", "IF101"));
    }

    @Test
    void testEnrollCourse_CourseFull() {
        Student student = new Student("230109031", "taofik", "taofik@pmc.ac.id", "TI", 3, 3.5, "ACTIVE");
        Course course = new Course("IF101", "Pemrograman", 3, 30, 30, "Budi");

        when(studentRepository.findById("230109031")).thenReturn(student);
        when(courseRepository.findByCourseCode("IF101")).thenReturn(course);

        assertThrows(CourseFullException.class, () -> service.enrollCourse("230109031", "IF101"));
    }
}