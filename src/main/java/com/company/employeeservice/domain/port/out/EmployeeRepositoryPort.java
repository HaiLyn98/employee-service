package com.company.employeeservice.domain.port.out;

import com.company.employeeservice.domain.model.Employee;

import java.util.List;
import java.util.Optional;

public interface EmployeeRepositoryPort {
    List<Employee> saveAll(List<Employee> employees);
    Employee save(Employee employee);
    List<Employee> findAll();
    Optional<Employee> findById(Long id);
    List<Employee> searchByPartialName(String name);
    boolean existsById(Long id);
    void deleteById(Long id);
}