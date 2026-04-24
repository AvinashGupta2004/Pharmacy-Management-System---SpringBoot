package com.avinash.pharmacy.DTO.response;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.validation.annotation.Validated;

@Data
@AllArgsConstructor
public class EmployeeLoginResponseDTO {

    private String token;
    private String tokenType;
    private Long expiration;
}
