package com.avinash.pharmacy.controllers;

import com.avinash.pharmacy.DTO.request.SaleRequestDTO;
import com.avinash.pharmacy.DTO.response.SaleResponseDTO;
import com.avinash.pharmacy.models.Sale;
import com.avinash.pharmacy.security.EmployeeDetails;
import com.avinash.pharmacy.services.SaleService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Objects;

@RestController
@RequestMapping("/sales")
@Validated
@RequiredArgsConstructor
public class SalesController {

    private final SaleService saleService;

    @PreAuthorize("hasRole('STAFF')")
    @PostMapping
    public ResponseEntity<?> createSaleBill(@Valid @RequestBody SaleRequestDTO saleRequestDTO){
        EmployeeDetails details = (EmployeeDetails) Objects.requireNonNull(SecurityContextHolder.getContext().getAuthentication()).getPrincipal();
        SaleResponseDTO response = this.saleService.completeSale(
                saleRequestDTO,
                Objects.requireNonNull(details).getEmployeeId()
        );
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(response);
    }
}
