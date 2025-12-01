package com.example.employee.service;

import com.example.employee.entity.Employee;
import com.example.employee.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    private final EmployeeRepository repo;

    public EmployeeService(EmployeeRepository repo) {
        this.repo = repo;
    }

    public Employee save(Employee emp) {
        return repo.save(emp);
    }

    public List<Employee> getAll() {
        return repo.findAll();
    }

    public Employee getById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public Employee update(Long id, Employee updated) {
        Employee emp = repo.findById(id).orElse(null);
        if (emp != null) {
            emp.setName(updated.getName());
            emp.setDepartment(updated.getDepartment());
            emp.setSalary(updated.getSalary());
            return repo.save(emp);
        }
        return null;
    }

    public String delete(Long id) {
        repo.deleteById(id);
        return "Employee deleted successfully!";
    }

    public List<Employee> findByName(String name) {
        return repo.findByName(name);
    }
}


