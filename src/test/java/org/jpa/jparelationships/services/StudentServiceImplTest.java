package org.jpa.jparelationships.services;

import org.jpa.jparelationships.models.Course;
import org.jpa.jparelationships.models.Student;
import org.jpa.jparelationships.respositories.CourseRepository;
import org.jpa.jparelationships.respositories.StudentRepository;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class StudentServiceImplTest {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private StudentService studentService;

    private Course testCourse;
    private Student testStudent1;
    private Student testStudent2;

    @BeforeEach
    void setUp() {
        // Clean up any existing data
        studentRepository.deleteAll();
        courseRepository.deleteAll();

        // Create a test course
        testCourse = new Course();
        testCourse.setName("Java Programming");
        testCourse = courseRepository.save(testCourse);

        // Create first test student
        testStudent1 = new Student();
        testStudent1.setName("John Doe");
        testStudent1.setEmail("john@example.com");
        testStudent1.setCourses(new ArrayList<>());
        testStudent1.getCourses().add(testCourse);
        testStudent1 = studentRepository.save(testStudent1);

        // Create second test student
        testStudent2 = new Student();
        testStudent2.setName("Jane Smith");
        testStudent2.setEmail("jane@example.com");
        testStudent2.setCourses(new ArrayList<>());
        testStudent2.getCourses().add(testCourse);
        testStudent2 = studentRepository.save(testStudent2);
    }

    @AfterEach
    void tearDown() {
        // Clean up test data
        studentRepository.deleteAll();
        courseRepository.deleteAll();
    }

    @Test
    void findAllStudents_ShouldReturnStudentsForGivenCourseId() {
        // Act
        List<Student> foundStudents = studentService.findAllStudents(testCourse.getId());

        // Assert
        assertNotNull(foundStudents, "Found students list should not be null");
        assertEquals(2, foundStudents.size(), "Should find exactly 2 students");

        // Verify student details
        boolean hasJohn = foundStudents.stream()
                .anyMatch(s -> "John Doe".equals(s.getName()) && "john@example.com".equals(s.getEmail()));
        boolean hasJane = foundStudents.stream()
                .anyMatch(s -> "Jane Smith".equals(s.getName()) && "jane@example.com".equals(s.getEmail()));

        assertTrue(hasJohn, "Should find John Doe");
        assertTrue(hasJane, "Should find Jane Smith");
    }

    @Test
    void findAllStudents_ShouldReturnEmptyListForNonExistentCourse() {
        // Act
        List<Student> foundStudents = studentService.findAllStudents(999L);

        // Assert
        assertNotNull(foundStudents, "Found students list should not be null");
        assertTrue(foundStudents.isEmpty(), "Should return empty list for non-existent course");
    }
}
