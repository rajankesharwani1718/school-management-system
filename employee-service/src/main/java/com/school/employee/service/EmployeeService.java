package com.school.employee.service;

import com.school.employee.entity.Employee;
import com.school.employee.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeService {
    private final EmployeeRepository repository;
    
    public List<Employee> getAll() {
        return repository.findAll();
    }
    
    public Employee getById(Long id) {
        return repository.findById(id).orElseThrow();
    }
    
    public Employee create(Employee employee) {
        return repository.save(employee);
    }
    
    public Employee update(Long id, Employee employee) {
        Employee existing = getById(id);
        existing.setFirstName(employee.getFirstName());
        existing.setLastName(employee.getLastName());
        existing.setEmail(employee.getEmail());
        existing.setPhone(employee.getPhone());
        existing.setDesignation(employee.getDesignation());
        existing.setDepartment(employee.getDepartment());
        existing.setSalary(employee.getSalary());
        return repository.save(existing);
    }
    
    public void delete(Long id) {
        repository.deleteById(id);
    }
}
