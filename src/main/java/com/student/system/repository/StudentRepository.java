package com.student.system.repository;

import com.student.system.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
    // Hier können wir später custom queries schreiben, z.B.:
    // List<Student> findBySurname(String surname);
}