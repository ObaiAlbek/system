package com.student.system.exception;

public class StudentNotFoundException extends RuntimeException {
    public StudentNotFoundException(Long id) {
        super("Student mit der ID " + id + " wurde nicht gefunden.");
    }
}