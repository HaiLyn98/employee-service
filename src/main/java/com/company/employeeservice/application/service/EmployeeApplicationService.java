package com.company.employeeservice.application.service;


import com.company.employeeservice.application.constants.EmployeeConstants;
import com.company.employeeservice.domain.exception.EmployeeNotFoundException;
import com.company.employeeservice.domain.exception.InvalidEmployeeDataException;
import com.company.employeeservice.domain.model.Employee;
import com.company.employeeservice.domain.port.in.CreateEmployeesUseCase;
import com.company.employeeservice.domain.port.in.DeleteEmployeeUseCase;
import com.company.employeeservice.domain.port.in.GetEmployeesUseCase;
import com.company.employeeservice.domain.port.in.UpdateEmployeeUseCase;
import com.company.employeeservice.domain.port.out.EmployeeRepositoryPort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Clock;
import java.time.Instant;
import java.time.LocalDate;
import java.time.Period;
import java.util.List;
import java.util.Objects;

@Service
@Transactional
public class EmployeeApplicationService implements
        CreateEmployeesUseCase,
        GetEmployeesUseCase,
        UpdateEmployeeUseCase,
        DeleteEmployeeUseCase {

    private final EmployeeRepositoryPort repositoryPort;
    private final Clock clock;

    public EmployeeApplicationService(EmployeeRepositoryPort repositoryPort, Clock clock) {
        this.repositoryPort = repositoryPort;
        this.clock = clock;
    }

    @Override
    public List<Employee> createEmployees(List<Employee> employees) {
        if (employees == null || employees.isEmpty()) {
            throw new InvalidEmployeeDataException("You must provide at least one employee to register");
        }
        Instant now = Instant.now(clock);
        List<Employee> prepared = employees.stream()
                .peek(emp -> {
                    validateAgeAndBirthDate(emp.getAge(), emp.getBirthDate());
                    emp.initializeNewEmployee(now);
                })
                .toList();
        return repositoryPort.saveAll(prepared);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Employee> findAll() {
        return repositoryPort.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Employee findById(Long id) {
        return repositoryPort.findById(id)
                .orElseThrow(() -> new EmployeeNotFoundException(id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<Employee> searchByName(String name) {
        if (name == null || name.isBlank()) {
            throw new InvalidEmployeeDataException("The parameter 'name' cannot be empty");
        }
        return repositoryPort.searchByPartialName(name.trim());
    }

    @Override
    public Employee updateEmployee(Long id, Employee update) {
        Employee existing = repositoryPort.findById(id)
                .orElseThrow(() -> new EmployeeNotFoundException(id));

        if (update.getFirstName() != null) {
            existing.setFirstName(update.getFirstName());
        }
        if (update.getMiddleName() != null) {
            existing.setMiddleName(update.getMiddleName());
        }
        if (update.getPaternalLastName() != null) {
            existing.setPaternalLastName(update.getPaternalLastName());
        }
        if (update.getMaternalLastName() != null) {
            existing.setMaternalLastName(update.getMaternalLastName());
        }
        if (update.getGender() != null) {
            existing.setGender(update.getGender());
        }
        if (update.getJobTitle() != null) {
            existing.setJobTitle(update.getJobTitle());
        }
        if (update.getActive() != null) {
            existing.setActive(update.getActive());
        }

        LocalDate targetBirthDate = update.getBirthDate() != null
                ? update.getBirthDate()
                : existing.getBirthDate();
        Integer targetAge = update.getAge() != null
                ? update.getAge()
                : existing.getAge();

        validateAgeAndBirthDate(targetAge, targetBirthDate);
        existing.setBirthDate(targetBirthDate);
        existing.setAge(targetAge);

        return repositoryPort.save(existing);
    }

    @Override
    public void deleteById(Long id) {
        if (!repositoryPort.existsById(id)) {
            throw new EmployeeNotFoundException(id);
        }
        repositoryPort.deleteById(id);
    }

    private void validateAgeAndBirthDate(Integer age, LocalDate birthDate) {
        if (age == null || birthDate == null) {
            throw new InvalidEmployeeDataException("Age and birthDate are necessary");
        }
        LocalDate today = LocalDate.now(clock);
        if (birthDate.isAfter(today)) {
            throw new InvalidEmployeeDataException("The date of birth cannot be future");
        }
        if (age < EmployeeConstants.MIN_EMPLOYEE_AGE || age > EmployeeConstants.MAX_EMPLOYEE_AGE) {
            throw new InvalidEmployeeDataException(
                    "The age must be between " + EmployeeConstants.MIN_EMPLOYEE_AGE +
                            " y " + EmployeeConstants.MAX_EMPLOYEE_AGE + " years"
            );
        }
        int calculatedAge = Period.between(birthDate, today).getYears();
        if (!Objects.equals(calculatedAge, age)) {
            throw new InvalidEmployeeDataException(
                    "The age (" + age + ") doesn´t match the birthDate (" + calculatedAge + " years)"
            );
        }
    }

}