package com.agietsoft.demo.student;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

// This interface accesses the database
// T type of Object (Student)
// ID Long the (ID)
@Repository
public interface StudentRepository
        extends JpaRepository<Student, Long> {

//    Optional<Student> findStudentByEmail(String email); SELECT * FROM student WHERE email = ? or
    @Query("SELECT s FROM Student s WHERE s.email = ?1")
    Optional<Student> findStudentByEmail(String email);
}
