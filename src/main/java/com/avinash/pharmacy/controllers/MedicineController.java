package com.avinash.pharmacy.controllers;

import com.avinash.pharmacy.DTO.request.MedicineRequestDTO;
import com.avinash.pharmacy.DTO.response.MedicineResponseDTO;
import com.avinash.pharmacy.services.MedicineService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/medicines")
@Validated
@RequiredArgsConstructor
public class MedicineController {

    private final MedicineService medicineService;

    @PostMapping
    @PreAuthorize("hasAnyRole('INVENTORY_MANAGER', 'ADMIN')")
    public ResponseEntity<MedicineResponseDTO> addMedicine(@Valid @RequestBody MedicineRequestDTO dto){
        MedicineResponseDTO response = this.medicineService.addMedicine(dto);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF', 'INVENTORY_MANAGER')")
    public ResponseEntity<?> getMedicineById(@PathVariable Long id){
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(medicineService.getMedicineById(id));
    }

    @GetMapping("/search")
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF', 'INVENTORY_MANAGER')")
    public ResponseEntity<?> getMedicinesByName(
            @NotNull(message = "Medicine Name is required!")
            @RequestParam("medicine_name") String medicineName
    ){
        List<MedicineResponseDTO> medicines = this.medicineService.searchMedicinesByName(medicineName);
        if (!medicines.isEmpty()){
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(medicines);
        }
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(null);
    }
}
