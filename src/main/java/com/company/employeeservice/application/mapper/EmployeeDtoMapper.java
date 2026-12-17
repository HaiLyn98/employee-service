package com.company.employeeservice.application.mapper;



import com.company.employeeservice.domain.model.Employee;
import com.company.employeeservice.infraestructure.in.web.dto.EmployeeRequest;
import com.company.employeeservice.infraestructure.in.web.dto.EmployeeResponse;
import com.company.employeeservice.infraestructure.in.web.dto.EmployeeUpdateRequest;
import org.springframework.stereotype.Component;

@Component
public class EmployeeDtoMapper{

    public Employee toDomain(EmployeeRequest request) {
        Employee employee = new Employee();
        employee.setFirstName(request.getFirstName().trim());
        employee.setMiddleName(request.getMiddleName() != null ? request.getMiddleName().trim() : null);
        employee.setPaternalLastName(request.getPaternalLastName().trim());
        employee.setMaternalLastName(request.getMaternalLastName() != null ? request.getMaternalLastName().trim() : null);
        employee.setAge(request.getAge());
        employee.setGender(request.getGender());
        employee.setBirthDate(request.getBirthDate());
        employee.setJobTitle(request.getJobTitle().trim());
        employee.setActive(request.getActive());
        return employee;
    }

    public Employee toDomain(EmployeeUpdateRequest request) {
        Employee employee = new Employee();
        employee.setFirstName(request.getFirstName() != null ? request.getFirstName().trim() : null);
        employee.setMiddleName(request.getMiddleName() != null ? request.getMiddleName().trim() : null);
        employee.setPaternalLastName(request.getPaternalLastName() != null ? request.getPaternalLastName().trim() : null);
        employee.setMaternalLastName(request.getMaternalLastName() != null ? request.getMaternalLastName().trim() : null);
        employee.setAge(request.getAge());
        employee.setGender(request.getGender());
        employee.setBirthDate(request.getBirthDate());
        employee.setJobTitle(request.getJobTitle() != null ? request.getJobTitle().trim() : null);
        employee.setActive(request.getActive());
        return employee;
    }

    public EmployeeResponse toResponse(Employee employee) {
        return EmployeeResponse.builder()
                .id(employee.getId())
                .firstName(employee.getFirstName())
                .middleName(employee.getPaternalLastName())
                .paternalLastName(employee.getPaternalLastName())
                .maternalLastName(employee.getMaternalLastName())
                .age(employee.getAge())
                .gender(employee.getGender())
                .birthDate(employee.getBirthDate())
                .jobTitle(employee.getJobTitle())
                .createAt(employee.getCreateAt())
                .active(employee.getActive())
                .build();
    }



}