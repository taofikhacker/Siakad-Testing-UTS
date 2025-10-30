package com.siakad.repository;

import com.siakad.model.Student;
import com.siakad.model.Course;
import java.util.List;

public class StudentRepositoryStub implements StudentRepository {
    @Override
    public Student findById(String studentId) {
        return new Student(studentId, "Ibnu", "ibnu@pmc.ac.id", "Informatika", 3, 3.5, "ACTIVE");
    }

    @Override
    public void update(Student student) {}

    @Override
    public List<Course> getCompletedCourses(String studentId) {
        return List.of();
    }
}