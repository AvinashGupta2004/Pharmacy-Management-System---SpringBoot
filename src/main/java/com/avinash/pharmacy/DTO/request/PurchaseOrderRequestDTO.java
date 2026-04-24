package com.avinash.pharmacy.DTO.request;

import com.avinash.pharmacy.models.PurchaseOrderItem;
import com.avinash.pharmacy.repositories.PurchaseOrderItemRepository;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PurchaseOrderRequestDTO {

    @NotNull(message = "Supplier ID required!")
    private Long supplierId;

    private LocalDate expectedDeliveryDate;

    private String notes;

    @NotEmpty(message = "At least one item required!")
    @Builder.Default
    private List<PurchaseOrderItemRequestDTO> items = new ArrayList<>();
}

