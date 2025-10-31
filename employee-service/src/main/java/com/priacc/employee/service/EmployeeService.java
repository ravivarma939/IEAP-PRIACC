
package com.priacc.employee.service;

import com.priacc.employee.model.Employee;
import com.priacc.employee.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {
    private final EmployeeRepository repo;
    public EmployeeService(EmployeeRepository repo){ this.repo = repo; }

    public Employee save(Employee e){ return repo.save(e); }
    public Optional<Employee> findById(Long id){ return repo.findById(id); }
    public List<Employee> findAll(){ return repo.findAll(); }
}
