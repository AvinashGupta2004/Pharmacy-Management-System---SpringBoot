package com.avinash.pharmacy.DTO.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SaleItemRequestDTO {

    @NotNull(message = "Medicine Id is required in Sale item medicine!")
    private Long medicineId;

    @Min( value = 1 )
    private Integer quantity;
}
