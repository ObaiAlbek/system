package com.student.system.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "students")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Vorname darf nicht leer sein")
    private String firstName;

    @NotBlank(message = "Nachname darf nicht leer sein")
    private String surname;

    private String address;
    private String gender;

    @Email(message = "Email muss gültig sein")
    private String email; // Habe ich ergänzt, macht es realistischer

    // Fächer (Vereinfacht als Boolean für den Anfang)
    private boolean maths;
    private boolean games;
    private boolean dataScience;
}