package com.company.employeeservice.infraestructure.out.persistence.repository;


import com.company.employeeservice.infraestructure.out.persistence.entity.EmployeeJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;


public interface SpringDataEmployeeRepository extends JpaRepository<EmployeeJpaEntity, Long> {

    @Query("""
            SELECT e FROM EmployeeJpaEntity e
            WHERE LOWER(e.firstName) LIKE LOWER(CONCAT('%', :name, '%'))
               OR LOWER(COALESCE(e.middleName, '')) LIKE LOWER(CONCAT('%', :name, '%'))
               OR LOWER(e.paternalLastName) LIKE LOWER(CONCAT('%', :name, '%'))
               OR LOWER(COALESCE(e.maternalLastName, '')) LIKE LOWER(CONCAT('%', :name, '%'))
            """)
    List<EmployeeJpaEntity> searchByPartialName(@Param("name") String name);

}