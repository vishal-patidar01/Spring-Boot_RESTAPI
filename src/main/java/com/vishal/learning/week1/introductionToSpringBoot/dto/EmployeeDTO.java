package com.vishal.learning.week1.introductionToSpringBoot.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeDTO {

    private Long id;

    @NotBlank(message = "Required field in Employee not blank")
    @Size(min = 3, max = 7, message = "Number of character in name should be in range : [3,7]")
    private String name;

    @NotBlank(message = "Email of the employee cannot be blank")
    @Email(message = "Email should ba valid email")
    private String email;

    @NotNull(message = "Age the employee cannot be null")
    @Max(value = 80, message = "Age of the employee can not be greater than 80")
    @Min(value = 18, message = "Age of the employee can not be less than 18")
    private Integer age;

    @NotBlank(message = "Role of the employee cannot be blank")
    @Pattern(regexp = "^(ADMIN|USER)$", message = "Role the employee can be ADMIN or USER")
    private String role;

    @NotNull(message = "Salary of employee should be not null")
    @Positive(message = "Salary of employee should be positive")
    @Digits(integer = 6, fraction = 2, message = "The salary can be in the form XXXXX.YY")
    private Double salary;

    @PastOrPresent(message = "DateOfJoining field of employee cannot be in the future")
    private LocalDate dateOfJoining;
    @JsonProperty("isActive")
    private Boolean isActive;

}
