package com.avinash.pharmacy.DTO.request;

import com.avinash.pharmacy.utils.Role;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Data;
import org.springframework.validation.annotation.Validated;

import java.security.InvalidParameterException;

@Validated
@Data
public class EmployeeLoginRequestDTO {

    @NotBlank(message = "Employee ID field cannot be left Empty!")
    @Pattern(regexp = "^IIPL-.*$", message = "Employee Id should have 'IIPL-' as prefix")
    private String employeeId;

    @NotBlank(message = "Password field cannot be left Empty!")
    private String password;

    public Long getEmployeeId(){
        return Long.parseLong(employeeId.toUpperCase().trim().substring(5));
    }
}
