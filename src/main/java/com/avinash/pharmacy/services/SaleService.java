package com.avinash.pharmacy.services;

import com.avinash.pharmacy.DTO.request.SaleItemRequestDTO;
import com.avinash.pharmacy.DTO.request.SaleRequestDTO;
import com.avinash.pharmacy.DTO.response.SaleItemResponseDTO;
import com.avinash.pharmacy.DTO.response.SaleResponseDTO;
import com.avinash.pharmacy.exceptions.InsufficientStockException;
import com.avinash.pharmacy.exceptions.UserNotFoundException;
import com.avinash.pharmacy.models.*;
import com.avinash.pharmacy.repositories.MedicineRepository;
import com.avinash.pharmacy.repositories.SaleRepository;
import com.avinash.pharmacy.repositories.EmployeeRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SaleService {

    private final MedicineRepository medicineRepository;
    private final EmployeeRepository userRepository;
    private final SaleRepository saleRepository;
    private final MedicineService medicineService;

    @Transactional
    public SaleResponseDTO completeSale(SaleRequestDTO dto, Long soldByUserId){
        Employee soldBy = this.userRepository.findById(soldByUserId)
                .orElseThrow(() -> {
                    return new UserNotFoundException("User details not found!");
                });
        Sale sale = Sale.builder()
                .patientName(dto.getPatient_name())
                .patientAge(dto.getPatient_age())
                .doctorName(dto.getDoctor_name())
                .saleDate(LocalDateTime.now())
                .soldBy(soldBy)
                .build();

        double total = 0;
        for (SaleItemRequestDTO itemRequestDTO: dto.getItems()){
            Medicine medicine = this.medicineService.getMedicineById(itemRequestDTO.getMedicineId());
            if (medicine.getQuantity() < itemRequestDTO.getQuantity()){
                throw new InsufficientStockException("Insufficient stock for medicine: "+ medicine.getName() +
                        ". Available: " + medicine.getQuantity() + ", Required: " + itemRequestDTO.getQuantity());
            }
            SaleItem item = new SaleItem();
            item.setMedicine(medicine);
            item.setSale(sale);
            item.setQuantity(itemRequestDTO.getQuantity());
            item.setUnitPrice(medicine.getPrice());
            item.setTotalPrice(item.getQuantity() * item.getUnitPrice());
            total += item.getTotalPrice();
            this.medicineService.reduceStock(medicine.getId(), itemRequestDTO.getQuantity());
            sale.getItems().add(item);
        }
        sale.setTotalAmount(total);
        Sale saved = this.saleRepository.save(sale);
        return mapToSaleResponseDTO(saved);
    }

    public List<Sale> getAllSales(){
        return this.saleRepository.findAll();
    }

    private SaleResponseDTO mapToSaleResponseDTO(Sale entity){
        SaleResponseDTO saleResponseDTO = SaleResponseDTO.builder()
                .id(entity.getId())
                .saleDate(entity.getSaleDate())
                .soldByUsername(entity.getSoldBy().getEmployeeName().toUpperCase().trim())
                .patientName(entity.getPatientName())
                .patientAge(entity.getPatientAge())
                .totalAmount(entity.getTotalAmount())
                .doctorName(entity.getDoctorName())
                .build();

        for (SaleItem item: entity.getItems()){
            SaleItemResponseDTO itemResponseDTO = SaleItemResponseDTO.builder()
                    .id(item.getId())
                    .medicineId(item.getMedicine().getId())
                    .medicine_name(item.getMedicine().getName())
                    .quantity(item.getQuantity())
                    .unit_price(item.getUnitPrice())
                    .total_price(item.getTotalPrice())
                    .build();
            saleResponseDTO.addSaleItem(itemResponseDTO);
        }
        return saleResponseDTO;
    }
}
