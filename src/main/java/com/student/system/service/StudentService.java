package com.student.system.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.student.system.exception.StudentNotFoundException;
import com.student.system.model.Student;
import com.student.system.repository.StudentRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor // Erzeugt Konstruktor für das Repository (Best Practice!)
public class StudentService {

    private final StudentRepository repository;

    public List<Student> getAllStudents() {
        return repository.findAll();
    }

    public Student saveStudent(Student student) {
        return repository.save(student);
    }

    public Student getStudentById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException(id));
    }

    public void deleteStudent(Long id) {
        if (!repository.existsById(id)) {
            throw new StudentNotFoundException(id);
        }
        repository.deleteById(id);
    }

   public Student updateStudent(Long id, Student studentDetails) {
        return repository.findById(id)
                .map(student -> {
                    student.setFirstName(studentDetails.getFirstName());
                    student.setSurname(studentDetails.getSurname());
                    student.setEmail(studentDetails.getEmail());
                    student.setAddress(studentDetails.getAddress());
                    student.setGender(studentDetails.getGender());
                    student.setMaths(studentDetails.isMaths());
                    student.setGames(studentDetails.isGames());
                    student.setDataScience(studentDetails.isDataScience());
                    return repository.save(student);
                })
                .orElseThrow(() -> new StudentNotFoundException(id));
    }
}