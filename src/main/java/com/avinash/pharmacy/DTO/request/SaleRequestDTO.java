package com.avinash.pharmacy.DTO.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SaleRequestDTO {

    @NotBlank(message = "Patient name cannot be left Empty!")
    private String patient_name;

    @Min(value = 0, message = "Patient age should be greater than or equal to 0")
    @NotNull(message = "Patient age is required!")
    private Integer patient_age;

    private String doctor_name;

    @NotEmpty
    @Builder.Default
    private List<SaleItemRequestDTO> items = new ArrayList<>();

}
