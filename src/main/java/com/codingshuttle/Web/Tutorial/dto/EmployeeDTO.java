package com.codingshuttle.Web.Tutorial.dto;

import com.codingshuttle.Web.Tutorial.annotations.EmployeeRoleValidation;
import com.codingshuttle.Web.Tutorial.annotations.PrimeNumber;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.Valid;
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
//   @NotNull
//   @NotEmpty(message = "Required fiield can not be empty")
    @NotBlank(message = "Name of Employee cannot be blank")
    @Size(min = 3, max = 20, message = "Name Char in 3-20 range")
    private String name;

    @Email(message = "Email should be a valid email")
    @NotBlank(message = "Email of Employee cannot be blank")
    private String email;

    @NotNull(message = "Age of Employee cannot be Null")
    @Min(value = 20, message = "Age cannot be smaller than 20")
    @Max(value = 80,message = "Age cannot be greater than 80")
    @PrimeNumber
    private Integer age;

//    @Pattern(regexp = "^(ADMIN|USER)$", message = " ")
    @EmployeeRoleValidation
    @NotBlank(message = "Role of Employee cannot be blank")
    private String role;


    @NotNull(message = "Salary of Employee should not be Null")
    @Positive(message = "Salary of Employee should be positive")
    @Digits(integer = 6, fraction = 2, message = "The salary can be in the form XXXX.YY")
    @DecimalMax(value = "100000.99")
    @DecimalMin(value = "100.50")
    private Double salary;

    @PastOrPresent(message = "DateOfJoining field in Employee cannot be in the future")
    private LocalDate dateOfJoining;

    @AssertTrue(message = "Employee should be active")
    @JsonProperty("isActive")
    private Boolean isActive;


}
