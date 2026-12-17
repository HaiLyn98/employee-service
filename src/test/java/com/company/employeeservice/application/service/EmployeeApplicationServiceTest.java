package com.company.employeeservice.application.service;
import com.company.employeeservice.domain.exception.EmployeeNotFoundException;
import com.company.employeeservice.domain.exception.InvalidEmployeeDataException;
import com.company.employeeservice.domain.model.Employee;
import com.company.employeeservice.domain.model.Gender;
import com.company.employeeservice.domain.port.out.EmployeeRepositoryPort;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Clock;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;


@ExtendWith(MockitoExtension.class)
public class EmployeeApplicationServiceTest{
    @Mock
    private EmployeeRepositoryPort repositoryPort;

    private Clock fixedClock;
    private EmployeeApplicationService service;

    @BeforeEach
    void setUp(){
        fixedClock = Clock.fixed(Instant.parse("2026-12-04T12:00:00Z"), ZoneOffset.UTC);
        service = new EmployeeApplicationService(repositoryPort, fixedClock);
    }

    @Test
    void createEmployees_shouldAssignTimestampAndDefaultActive(){
        Employee emp = new Employee(
                null, "Evelyn", "Victoria", "Juarez", "Ramirez",
                33, Gender.FEMENINO, LocalDate.of(1993,03,05),
                "Fullstack Engineer", null, null
        );
        when(repositoryPort.saveAll(anyList())).thenAnswer(inv -> {
            List<Employee> list = inv.getArgument(0);
            list.get(0).setId(1L);
            return list;
        });

        List<Employee> result = service.createEmployees(List.of(emp));

        assertEquals(1, result.size());
        assertEquals(1L, result.get(0).getId());
        assertNotNull(result.get(0).getCreateAt());
        assertTrue(result.get(0).getActive());
        verify(repositoryPort).saveAll(anyList());
    }

    @Test
    void createEmployees_shouldThrowWhenAgeDoesNotMatchBirthDate() {
        Employee invalid = new Employee(
                null, "Carlos", null, "Ruiz", null, 25, Gender.MASCULINO, LocalDate.of(1990,1,1),
                "DevOps", null, true
        );
        assertThrows(InvalidEmployeeDataException.class, () -> service.createEmployees(List.of(invalid)));
    }

    @Test
    void findById_shouldThrowWhenNotFound(){
        when(repositoryPort.findById(99L)).thenReturn(Optional.empty());
        assertThrows(EmployeeNotFoundException.class, () -> service.findById(99L));
    }

}