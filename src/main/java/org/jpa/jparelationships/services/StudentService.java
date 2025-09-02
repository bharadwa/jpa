package org.jpa.jparelationships.services;

import org.jpa.jparelationships.models.Student;

import java.util.List;

public interface StudentService {
    List<Student> findAllStudents(long courseId);
}
