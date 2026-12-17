package com.company.employeeservice.infraestructure.out.persistence;


import com.company.employeeservice.domain.model.Employee;
import com.company.employeeservice.domain.port.out.EmployeeRepositoryPort;
import com.company.employeeservice.infraestructure.out.persistence.entity.EmployeeJpaEntity;
import com.company.employeeservice.infraestructure.out.persistence.mapper.EmployeePersistenceMapper;
import com.company.employeeservice.infraestructure.out.persistence.repository.SpringDataEmployeeRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class EmployeeJpaAdapter implements EmployeeRepositoryPort{

    private final SpringDataEmployeeRepository jpaRepository;
    private final EmployeePersistenceMapper mapper;

    public EmployeeJpaAdapter(
            SpringDataEmployeeRepository jpaRepository,
            EmployeePersistenceMapper mapper
    ) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }


    @Override
    public List<Employee> saveAll(List<Employee> employees) {
        List<EmployeeJpaEntity> entities = employees.stream()
                .map(mapper::toJpaEntity)
                .toList();
        return jpaRepository.saveAll(entities).stream()
                .map(mapper::toDomain)
                .toList();
    }

    @Override
    public Employee save(Employee employee) {
        EmployeeJpaEntity saved = jpaRepository.save(mapper.toJpaEntity(employee));
        return mapper.toDomain(saved);
    }

    @Override
    public List<Employee> findAll() {
        return jpaRepository.findAll().stream()
                .map(mapper::toDomain)
                .toList();
    }

    @Override
    public Optional<Employee> findById(Long id) {
        return jpaRepository.findById(id).map(mapper::toDomain);
    }

    @Override
    public List<Employee> searchByPartialName(String name) {
        return jpaRepository.searchByPartialName(name).stream()
                .map(mapper::toDomain)
                .toList();
    }

    @Override
    public boolean existsById(Long id) {
        return jpaRepository.existsById(id);
    }

    @Override
    public void deleteById(Long id) {
        jpaRepository.deleteById(id);
    }


}