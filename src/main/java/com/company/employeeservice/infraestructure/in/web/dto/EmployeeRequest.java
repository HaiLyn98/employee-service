package com.company.employeeservice.infraestructure.in.web.dto;


import com.company.employeeservice.application.constants.EmployeeConstants;
import com.company.employeeservice.domain.model.Gender;
import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeRequest{

    @NotBlank(message = "The firstName is required")
    @Size(max = 80, message = "The firstName cannot exceed 80 characters")
    private String firstName;

    @Size(max = 80, message = "The middleName cannot exceed 80 characters")
    private String middleName;

    @NotBlank(message = "The paternalLastName is required")
    @Size(max = 80, message = "The paternalLastName cannot exceed 80 characters")
    private String paternalLastName;

    @Size(max = 80, message = "The maternalLastName cannot exceed 80 characters")
    private String maternalLastName;

    @NotNull(message = "The age is required")
    @Min(value = 18, message = "The minimum age is 18")
    @Max(value = 100, message = "The maximum age is 90")
    private Integer age;

    @NotNull(message = "The gender is mandatory")
    private Gender gender;

    @NotNull(message = "The birthDate is required")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = EmployeeConstants.DATE_FORMAT_DD_MM_YYYY)
    private LocalDate birthDate;

    @NotBlank(message = "The jobTitle is required")
    @Size(max = 120, message = "The jobTitle cannot exceed 120 characters")
    private String jobTitle;

    private Boolean active;

}