package com.avinash.pharmacy.controllers;

import com.avinash.pharmacy.DTO.request.EmployeeCreationRequestDTO;
import com.avinash.pharmacy.DTO.response.EmployeeCreationResponseDTO;
import com.avinash.pharmacy.models.Employee;
import com.avinash.pharmacy.services.EmployeeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/employees")
@Validated
public class EmployeeController {

    private final EmployeeService employeeService;

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> createEmployee(@Valid @RequestBody EmployeeCreationRequestDTO dto){
        EmployeeCreationResponseDTO response = this.employeeService.insertEmployee(dto);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }
}
