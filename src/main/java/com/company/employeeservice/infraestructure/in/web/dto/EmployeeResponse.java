package com.company.employeeservice.infraestructure.in.web.dto;

import com.company.employeeservice.application.constants.EmployeeConstants;
import com.company.employeeservice.domain.model.Gender;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeResponse{

   @Positive(message = "El id debe ser mayor que cero")
   private Long id;
   private String firstName;
   private String middleName;
   private String paternalLastName;
   private String maternalLastName;
   private Integer age;
   private Gender gender;

   @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = EmployeeConstants.DATE_FORMAT_DD_MM_YYYY)
   private LocalDate birthDate;

   private String jobTitle;
   private Instant createAt;
   private Boolean active;

}
