package com.company.employeeservice.infraestructure.out.persistence.entity;


import com.company.employeeservice.domain.model.Gender;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;
import java.time.LocalDate;

@Entity
@Table(name = "employees")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeJpaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "firstName", nullable = false, length = 80)
    private String firstName;

    @Column(name = "middleName", length = 80)
    private String middleName;

    @Column(name = "paternalLastName", nullable = false, length = 80)
    private String paternalLastName;

    @Column(name = "maternalLastName", length = 80)
    private String maternalLastName;

    @Column(name = "age", nullable = false)
    private Integer age;

    @Enumerated(EnumType.STRING)
    @Column(name = "gender", nullable = false, length = 20)
    private Gender gender;

    @Column(name = "birthDate", nullable = false)
    private LocalDate birthDate;

    @Column(name = "jobTitle", nullable = false, length = 120)
    private String jobTitle;

    @Column(name = "createAt", nullable = false, updatable = false)
    private Instant createAt;

    @Column(name = "active", nullable = false)
    private Boolean active;
}