package com.avinash.pharmacy.DTO.request;

import com.avinash.pharmacy.utils.Role;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.springframework.validation.annotation.Validated;

@Validated
@Data
public class EmployeeCreationRequestDTO {

    @NotBlank(message = "Employee ID field cannot be left Empty!")
    private String employeeId;

    @NotBlank(message = "Employee Name field cannot be left Empty!")
    private String employeeName;

    @NotBlank(message = "Password field cannot be left Empty!")
    private String password;

    @NotNull(message = "Employee Role is required!")
    private Role employeeRole = Role.STAFF;

    public Long getEmployeeId(){
        return Long.parseLong(employeeId.toUpperCase().trim().substring(5));
    }
}
