package com.siakad.repository;

import com.siakad.model.Course;
import java.util.ArrayList;
import java.util.List;

public class CourseRepositoryStub implements CourseRepository {
    @Override
    public Course findByCourseCode(String courseCode) {
        return new Course(courseCode, "Pemrograman", 3, 30, 25, "Budi");
    }

    @Override
    public void update(Course course) {
        // tidak perlu implementasi
    }

    @Override
    public boolean isPrerequisiteMet(String studentId, String courseCode) {
        return true;
    }
}