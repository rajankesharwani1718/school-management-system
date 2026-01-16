package com.school.student.service;

import com.school.student.entity.Student;
import com.school.student.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentService {
    
    private final StudentRepository studentRepository;
    private final KafkaTemplate<String, Object> kafkaTemplate;
    
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }
    
    public Student getStudentById(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));
    }
    
    public Student createStudent(Student student) {
        Student saved = studentRepository.save(student);
        kafkaTemplate.send("student-events", "Student created: " + saved.getId());
        return saved;
    }
    
    public Student updateStudent(Long id, Student student) {
        Student existing = getStudentById(id);
        existing.setFirstName(student.getFirstName());
        existing.setLastName(student.getLastName());
        existing.setEmail(student.getEmail());
        existing.setPhone(student.getPhone());
        existing.setAddress(student.getAddress());
        existing.setClassName(student.getClassName());
        existing.setSection(student.getSection());
        return studentRepository.save(existing);
    }
    
    public void deleteStudent(Long id) {
        studentRepository.deleteById(id);
        kafkaTemplate.send("student-events", "Student deleted: " + id);
    }
}
