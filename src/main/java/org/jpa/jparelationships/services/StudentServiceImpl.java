package org.jpa.jparelationships.services;

import org.jpa.jparelationships.models.Student;
import org.jpa.jparelationships.respositories.CourseRepository;
import org.jpa.jparelationships.respositories.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {


    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;

    @Autowired
    public StudentServiceImpl(StudentRepository studentRepository, CourseRepository courseRepository) {
        this.courseRepository=courseRepository;
        this.studentRepository=studentRepository;
    }

    @Override
    public List<Student> findAllStudents(long courseId) {
        return this.studentRepository.findStudentsByCoursesId(courseId);
     }
}
