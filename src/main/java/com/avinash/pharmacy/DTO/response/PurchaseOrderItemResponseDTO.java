package com.avinash.pharmacy.DTO.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PurchaseOrderItemResponseDTO {

    private Long id;
    private Long medicineId;
    private String medicine_name;
    private Integer quantity;
    private Double unit_price;
    private Double total_price;
}
