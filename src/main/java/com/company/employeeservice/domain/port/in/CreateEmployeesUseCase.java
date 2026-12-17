package com.company.employeeservice.domain.port.in;


import com.company.employeeservice.domain.model.Employee;

import java.util.List;

public interface CreateEmployeesUseCase{
    List<Employee> createEmployees(List<Employee> employees);
        }