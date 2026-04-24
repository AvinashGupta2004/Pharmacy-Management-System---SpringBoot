package com.avinash.pharmacy.DTO.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SupplierResponseDTO {

    private Long id;
    private String name;
    private String company_name;
    private String contact_person;
    private String phone_number;
    private String email;
    private String address;
    private String gst_number;
    private LocalDateTime createdAt;

}
