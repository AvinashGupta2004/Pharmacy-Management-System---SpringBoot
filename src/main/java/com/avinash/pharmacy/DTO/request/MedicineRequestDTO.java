package com.avinash.pharmacy.DTO.request;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MedicineRequestDTO {

    @NotBlank(message = "Name is required!")
    @Size(min = 3, max = 100)
    private String name;

    private String generic_name = "";

    private String company = "";

    @NotNull(message = "Quantity is required!")
    @Min(value = 0, message = "Quantity should be greater than or equal to 0.")
    private Integer quantity;

    @NotNull(message = "Price is required!")
    @Positive(message = "Price must be positive!")
    private Double price;

    @NotNull(message = "Expiry date is required!")
    @Future(message = "Expiry date must be in future!")
    private LocalDate expiryDate;

    private String batchNumber;

    private Long preferredSupplierId;
}
