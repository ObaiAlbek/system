package com.student.system.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.student.system.model.Student;
import com.student.system.service.StudentService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/students")
@RequiredArgsConstructor
@CrossOrigin(origins = "*") // Wichtig für Frontend Zugriff später
@Tag(name = "Student Controller", description = "Verwaltung der Studenten")
public class StudentController {

    private final StudentService service;

    @GetMapping
    @Operation(summary = "Alle Studenten holen")
    public List<Student> getAll() {
        return service.getAllStudents();
    }

    @PostMapping
    @Operation(summary = "Neuen Studenten anlegen")
    public ResponseEntity<Student> create(@Valid @RequestBody Student student) {
        return ResponseEntity.ok(service.saveStudent(student));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Student per ID suchen")
    public ResponseEntity<Student> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getStudentById(id));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Student löschen")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.deleteStudent(id);
        return ResponseEntity.noContent().build();
    }
    // --- DAS HIER FEHLT FÜR DAS UPDATE ---
    @PutMapping("/{id}")
    @Operation(summary = "Student aktualisieren")
    public ResponseEntity<Student> update(@PathVariable Long id, @RequestBody Student student) {
        return ResponseEntity.ok(service.updateStudent(id, student));
    }
}