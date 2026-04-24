package com.avinash.pharmacy.DTO.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MedicineResponseDTO {

    private Long id;

    private String name;
    private String generic_name;
    private String company;
    private Integer quantity;
    private Double price;
    private LocalDate expiryDate;
    private String batch_number;
    private String preferred_supplier_name;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
