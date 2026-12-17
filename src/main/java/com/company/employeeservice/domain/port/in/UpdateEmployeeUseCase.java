package com.company.employeeservice.domain.port.in;

import com.company.employeeservice.domain.model.Employee;

public interface UpdateEmployeeUseCase{
    Employee updateEmployee(Long id, Employee partialOrFullUpdate);
}