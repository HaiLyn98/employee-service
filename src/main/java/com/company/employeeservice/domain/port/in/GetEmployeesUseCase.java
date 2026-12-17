package com.company.employeeservice.domain.port.in;

import com.company.employeeservice.domain.model.Employee;

import java.util.List;

public interface GetEmployeesUseCase{
    List<Employee> findAll();
    Employee findById(Long id);
    List<Employee> searchByName(String name);
}