package com.company.employeeservice.domain.model;

import jakarta.validation.constraints.Positive;

import java.time.Instant;
import java.time.LocalDate;
import java.util.Objects;

public class Employee{
    //@Positive(message = "El id debe ser mayor que cero")
    private Long id;
    private String firstName;
    private String middleName;
    private String paternalLastName;
    private String maternalLastName;
    private Integer age;
    private Gender gender;
    private LocalDate birthDate;
    private String jobTitle;
    private Instant createAt;
    private Boolean active;


    public Employee(
            Long id,
            String firstName,
            String middleName,
            String paternalLastName,
            String maternalLastName,
            Integer age,
            Gender gender,
            LocalDate birthDate,
            String jobTitle,
            Instant createAt,
            Boolean active
    ) {
        this.id = id;
        this.firstName = firstName;
        this.middleName = middleName;
        this.paternalLastName = paternalLastName;
        this.maternalLastName = maternalLastName;
        this.age = age;
        this.gender = gender;
        this.birthDate = birthDate;
        this.jobTitle = jobTitle;
        this.createAt = createAt;
        this.active = active;
    }

public Employee(){

}

public void initializeNewEmployee(Instant creationTimestamp){
        this.createAt = creationTimestamp;
        if(this.active == null){
            this.active = Boolean.TRUE;
        }
}

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getMiddleName() {
        return middleName;
    }

    public void setMiddleName(String middleName) {
        this.middleName = middleName;
    }

    public String getPaternalLastName() {
        return paternalLastName;
    }

    public void setPaternalLastName(String paternalLastName) {
        this.paternalLastName = paternalLastName;
    }

    public String getMaternalLastName() {
        return maternalLastName;
    }

    public void setMaternalLastName(String maternalLastName) {
        this.maternalLastName = maternalLastName;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public Gender getGender() {
        return gender;
    }

    public void setGender(Gender gender) {
        this.gender = gender;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
    }

    public String getJobTitle() {
        return jobTitle;
    }

    public void setJobTitle(String jobTitle) {
        this.jobTitle = jobTitle;
    }

    public Instant getCreateAt() {
        return createAt;
    }

    public void setCreateAt(Instant createAt) {
        this.createAt = createAt;
    }

    public Boolean getActive() {
        return active;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }

    @Override
    public boolean equals(Object o){
        if(this == o) return true;
        if(!(o instanceof Employee employee)) return false;
        return Objects.equals(id,employee.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}