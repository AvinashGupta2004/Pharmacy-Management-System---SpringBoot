package com.avinash.pharmacy.DTO.response;

import com.avinash.pharmacy.utils.Status;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PurchaseOrderResponseDTO {

    private Long id;
    private Long supplierId;
    private String supplier_name;
    private LocalDate order_date;
    private LocalDate expected_delivery_date;
    private Status status;
    private Double totalAmount;
    private String notes;

    @Builder.Default
    private List<PurchaseOrderItemResponseDTO> items = new ArrayList<>();
    private LocalDateTime createdAt;
}
