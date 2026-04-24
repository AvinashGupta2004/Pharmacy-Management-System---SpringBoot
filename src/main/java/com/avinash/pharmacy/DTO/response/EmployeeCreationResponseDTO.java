package com.avinash.pharmacy.DTO.response;

import com.avinash.pharmacy.utils.Role;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.validation.annotation.Validated;

@Validated
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmployeeCreationResponseDTO {

    private String employeeId;
    private String employeeName;
    private Role employeeRole = Role.STAFF;
}
