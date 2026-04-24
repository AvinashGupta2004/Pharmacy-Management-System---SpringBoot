package com.avinash.pharmacy.DTO.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SupplierRequestDTO {

    @NotBlank
    private String name;
    private String company_name;
    private String contact_person;
    @Pattern(regexp = "^\\+?[1-9]\\d{1,14}$", message = "Invalid Phone")
    private String phone_number;

    @Email
    private String email;
    private String address;

    private String gst_number;

}
