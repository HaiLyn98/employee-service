package com.company.employeeservice.infraestructure.out.persistence.mapper;



import com.company.employeeservice.domain.model.Employee;
import com.company.employeeservice.infraestructure.out.persistence.entity.EmployeeJpaEntity;
import org.springframework.stereotype.Component;

@Component
public class EmployeePersistenceMapper {

    public EmployeeJpaEntity toJpaEntity(Employee domain) {
        return EmployeeJpaEntity.builder()
                .id(domain.getId())
                .firstName(domain.getFirstName())
                .middleName(domain.getMiddleName())
                .paternalLastName(domain.getPaternalLastName())
                .maternalLastName(domain.getMaternalLastName())
                .age(domain.getAge())
                .gender(domain.getGender())
                .birthDate(domain.getBirthDate())
                .jobTitle(domain.getJobTitle())
                .createAt(domain.getCreateAt())
                .active(domain.getActive())
                .build();
    }

    public Employee toDomain(EmployeeJpaEntity entity) {
        return new Employee(
                entity.getId(),
                entity.getFirstName(),
                entity.getMiddleName(),
                entity.getPaternalLastName(),
                entity.getMaternalLastName(),
                entity.getAge(),
                entity.getGender(),
                entity.getBirthDate(),
                entity.getJobTitle(),
                entity.getCreateAt(),
                entity.getActive()
        );
    }
}