package org.jpa.jparelationships.respositories;

import org.hibernate.Hibernate;
import org.jpa.jparelationships.models.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    //this by default uses left join
    List<Student> findAllByCoursesId(long courseId);

    // This will generate the correct INNER JOIN

    // This will generate the correct INNER JOIN and filter the records in join itself
/*    Hibernate:
    select distinct s1_0.id,s1_0.email, s1_0.name
            from student s1_0
    join student_course_enrollment c1_0
    on s1_0.id=c1_0.student_id
    where  c1_0.course_id=?*/
    @Query("""
        SELECT DISTINCT s 
        FROM Student s 
        INNER JOIN s.courses c 
        WHERE c.id = :courseId
        """)
    List<Student> findStudentsByCourseId(@Param("courseId") Long courseId);

    // This will generate the correct INNER JOIN and filter the records in join itself
/*    Hibernate:
    select distinct s1_0.id,s1_0.email, s1_0.name
            from student s1_0
    join student_course_enrollment c1_0
    on s1_0.id=c1_0.student_id and c1_0.course_id=?*/
    @Query("""
        SELECT DISTINCT s 
        FROM Student s 
        INNER JOIN s.courses c 
         On c.id = :courseId
        """)
    List<Student> findStudentsByCoursesId(@Param("courseId") Long courseId);

}
