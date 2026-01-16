package com.school.exam.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Entity
@Table(name = "exams")
@Data
public class Exam {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String examName;
    private String subject;
    private String className;
    private LocalDate examDate;
    private Integer totalMarks;
    private Integer duration;
}
