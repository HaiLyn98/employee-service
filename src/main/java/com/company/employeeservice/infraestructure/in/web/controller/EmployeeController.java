package com.company.employeeservice.infraestructure.in.web.controller;


import com.company.employeeservice.application.mapper.EmployeeDtoMapper;
import com.company.employeeservice.domain.model.Employee;
import com.company.employeeservice.domain.port.in.CreateEmployeesUseCase;
import com.company.employeeservice.domain.port.in.DeleteEmployeeUseCase;
import com.company.employeeservice.domain.port.in.GetEmployeesUseCase;
import com.company.employeeservice.domain.port.in.UpdateEmployeeUseCase;
import com.company.employeeservice.infraestructure.in.web.dto.EmployeeUpdateRequest;
import com.company.employeeservice.infraestructure.in.web.dto.EmployeeResponse;
import com.company.employeeservice.infraestructure.in.web.dto.EmployeeRequest;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import jakarta.validation.constraints.Positive;
import org.springframework.web.bind.annotation.*;
import java.util.List;


@RestController
@RequestMapping("/employees")
@Validated
public class EmployeeController{
    private final CreateEmployeesUseCase createEmployeeUseCase;
    private final GetEmployeesUseCase getEmployeeUseCase;
    private final UpdateEmployeeUseCase updateEmployeeUseCase;
    private final DeleteEmployeeUseCase deleteEmployeeUseCase;
    private final EmployeeDtoMapper mapper;

    public EmployeeController(
            CreateEmployeesUseCase createEmployeeUseCase,
            GetEmployeesUseCase getEmployeeUseCase,
            UpdateEmployeeUseCase updateEmployeeUseCase,
            DeleteEmployeeUseCase deleteEmployeeUseCase,
            EmployeeDtoMapper mapper
    ) {
        this.createEmployeeUseCase = createEmployeeUseCase;
        this.getEmployeeUseCase = getEmployeeUseCase;
        this.updateEmployeeUseCase = updateEmployeeUseCase;
        this.deleteEmployeeUseCase = deleteEmployeeUseCase;
        this.mapper = mapper;
    }

    @GetMapping
    @Operation
    public ResponseEntity<List<EmployeeResponse>> getAllEmployees(){
        List<EmployeeResponse> response = getEmployeeUseCase.findAll().stream()
                .map(mapper::toResponse)
                .toList();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener detalle de empleado por ID")
    public ResponseEntity<EmployeeResponse> getEmployeeById(
            @PathVariable @Positive(message = "El ID debe ser positivo") Long id
    ) {
        Employee employee = getEmployeeUseCase.findById(id);
        return ResponseEntity.ok(mapper.toResponse(employee));
    }

    @PostMapping
    @Operation(summary = "Crear uno o varios empleados (enviar arreglo JSON)")
    public ResponseEntity<List<EmployeeResponse>> createEmployees(
            @RequestBody @NotEmpty(message = "La lista de empleados no puede estar vacia")
            List<@Valid EmployeeRequest> requests
    ) {
        List<Employee> domainEmployees = requests.stream()
                .map(mapper::toDomain)
                .toList();
        List<EmployeeResponse> created = createEmployeeUseCase.createEmployees(domainEmployees).stream()
                .map(mapper::toResponse)
                .toList();
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar parcial o totalmente un empleado por ID")
    public ResponseEntity<EmployeeResponse> updateEmployee(
            @PathVariable @Positive(message = "El ID debe ser positivo") Long id,
            @RequestBody @Valid EmployeeUpdateRequest request
    ) {
        Employee updated = updateEmployeeUseCase.updateEmployee(id, mapper.toDomain(request));
        return ResponseEntity.ok(mapper.toResponse(updated));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar un empleado por ID")
    public ResponseEntity<Void> deleteEmployee(
            @PathVariable @Positive(message = "El ID debe ser positivo") Long id
    ) {
        deleteEmployeeUseCase.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/search")
    @Operation(summary = "Buscar empleados por nombre (busqueda parcial)")
    public ResponseEntity<List<EmployeeResponse>> searchEmployeesByName(
            @RequestParam("name") String name
    ) {
        List<EmployeeResponse> results = getEmployeeUseCase.searchByName(name).stream()
                .map(mapper::toResponse)
                .toList();
        return ResponseEntity.ok(results);
    }
}