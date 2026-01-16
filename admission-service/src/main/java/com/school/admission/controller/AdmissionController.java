package com.school.admission.controller;

import com.school.admission.entity.Admission;
import com.school.admission.repository.AdmissionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/admissions")
@RequiredArgsConstructor
public class AdmissionController {
    private final AdmissionRepository repository;
    
    @GetMapping
    public ResponseEntity<List<Admission>> getAll() {
        return ResponseEntity.ok(repository.findAll());
    }
    
    @PostMapping
    public ResponseEntity<Admission> create(@RequestBody Admission admission) {
        return ResponseEntity.ok(repository.save(admission));
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Admission> update(@PathVariable Long id, @RequestBody Admission admission) {
        admission.setId(id);
        return ResponseEntity.ok(repository.save(admission));
    }
}
