package com.school.admission.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Entity
@Table(name = "admissions")
@Data
public class Admission {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String studentName;
    private String email;
    private String phone;
    private LocalDate applicationDate;
    private String className;
    private String status; // PENDING, APPROVED, REJECTED
    private LocalDate admissionDate;
}
