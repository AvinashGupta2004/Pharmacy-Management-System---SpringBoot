package com.avinash.pharmacy.DTO.response;

import com.avinash.pharmacy.DTO.request.SaleItemRequestDTO;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SaleResponseDTO {

    private Long id;
    private LocalDateTime saleDate;
    private String patientName;
    private Integer patientAge;
    private String doctorName;
    private Double totalAmount;
    private String soldByUsername;

    @Builder.Default
    private List<SaleItemResponseDTO> items = new ArrayList<>();

    public void addSaleItem(SaleItemResponseDTO itemResponseDTO){
        this.items.add(itemResponseDTO);
    }
}
