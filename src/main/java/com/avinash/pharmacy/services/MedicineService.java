package com.avinash.pharmacy.services;

import com.avinash.pharmacy.DTO.request.MedicineRequestDTO;
import com.avinash.pharmacy.DTO.response.MedicineResponseDTO;
import com.avinash.pharmacy.exceptions.InsufficientStockException;
import com.avinash.pharmacy.exceptions.MedicineAlreadyExistsException;
import com.avinash.pharmacy.exceptions.MedicineNotFoundException;
import com.avinash.pharmacy.models.Medicine;
import com.avinash.pharmacy.models.Supplier;
import com.avinash.pharmacy.repositories.MedicineRepository;
import com.avinash.pharmacy.repositories.SupplierRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class MedicineService {

    private final MedicineRepository medicineRepository;
    private final SupplierRepository supplierRepository;

    private MedicineResponseDTO mapToResponseDTO(Medicine entity){
        String supplierName = "";

        if (entity.getPreferredSupplier() != null){
            supplierName = entity.getPreferredSupplier().getName();
        }
        return MedicineResponseDTO.builder()
                .id(entity.getId())
                .name(entity.getName())
                .batch_number(entity.getBatchNumber())
                .company(entity.getCompanyName())
                .price(entity.getPrice())
                .expiryDate(entity.getExpiryDate())
                .generic_name(entity.getGenericName())
                .quantity(entity.getQuantity())
                .preferred_supplier_name(supplierName.toUpperCase().trim())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }

    public MedicineResponseDTO addMedicine(MedicineRequestDTO dto) throws MedicineAlreadyExistsException{
        boolean exists = this.medicineRepository.existsMedicineByNameIgnoreCase(dto.getName());
        if (exists){
            throw new MedicineAlreadyExistsException("Same medicine found with given medicine name: " + dto.getName());
        }
        System.out.println(dto.toString());
        Medicine entity = Medicine.builder()
                .name(dto.getName().toUpperCase().trim())
                .genericName(Optional.ofNullable(dto.getGeneric_name())
                        .map(String::toUpperCase)
                        .map(String::trim)
                        .orElse(null)
                )
                .companyName(Optional.ofNullable(dto.getCompany())
                        .map(String::toUpperCase)
                        .map(String::trim)
                        .orElse(null))
                .quantity(dto.getQuantity())
                .price(dto.getPrice())
                .expiryDate(dto.getExpiryDate())
                .batchNumber(dto.getBatchNumber().toUpperCase().trim())
                .preferredSupplier(dto.getPreferredSupplierId() != null ?
                        this.supplierRepository.findById(dto.getPreferredSupplierId()).orElse(null) : null)
                .build();

        Medicine saved = this.medicineRepository.save(entity);
        return mapToResponseDTO(saved);
    }

    public Medicine updateMedicine(Medicine medicine) throws MedicineNotFoundException{
        Medicine existing = this.medicineRepository.findById(medicine.getId())
                .orElseThrow(() -> {
                    return new MedicineNotFoundException("No medicine found for given Medicine Id: "+ medicine.getId());
                });
        existing.setName(medicine.getName().toUpperCase().trim());
        existing.setCompanyName(Optional.ofNullable(medicine.getCompanyName())
                .map(String::trim)
                .map(String::toUpperCase)
                .orElse(null));
        existing.setBatchNumber(Optional.ofNullable(medicine.getBatchNumber())
                .map(String::trim)
                .map(String::toUpperCase)
                .orElse(null));
        existing.setGenericName(Optional.ofNullable(medicine.getGenericName())
                .map(String::trim)
                .map(String::toUpperCase)
                .orElse(null));
        existing.setPreferredSupplier(medicine.getPreferredSupplier());
        existing.setExpiryDate(medicine.getExpiryDate());
        existing.setQuantity(medicine.getQuantity());
        existing.setPrice(medicine.getPrice());

        return this.medicineRepository.save(existing);
    }

    @Cacheable(value = "medicinesByMedicineId", key = "#id")
    public Medicine getMedicineById(Long id){
        return this.medicineRepository.findById(id)
                .orElseThrow(() -> {
                    return new MedicineNotFoundException("No medicine found with given Medicine Id: "+ id);
                });
    }

    public List<Medicine> getAllMedicines(){
        return this.medicineRepository.findAll();
    }

    public List<MedicineResponseDTO> searchMedicinesByName(String name){
        return this.medicineRepository.findByNameContainingIgnoreCase(name)
                .stream().map(this::mapToResponseDTO).toList();
    }

    public List<Medicine> getLowStockMedicines(int threshold){
        return this.medicineRepository.findByQuantityLessThan(threshold);
    }

    public void deleteMedicine(Long id){
        if (!this.medicineRepository.existsById(id)){
            throw new MedicineNotFoundException("No medicine found with given Medicine Id: "+ id);
        }
        this.medicineRepository.deleteById(id);
    }

    @Transactional
    public void reduceStock(Long medicineId, int quantity){
        Medicine medicine = getMedicineById(medicineId);
        if (medicine.getQuantity() < quantity){
            throw new InsufficientStockException("Insufficient stock for medicine: "+ medicine.getName() +
                    ". Available: " + medicine.getQuantity() + ", Required: " + quantity);
        }

        medicine.setQuantity(medicine.getQuantity() - quantity);
        this.medicineRepository.save(medicine);
    }

    @Transactional
    public void increaseStock(Long medicineId, int quantity){
        Medicine medicine = getMedicineById(medicineId);
        medicine.setQuantity(medicine.getQuantity() + quantity);
        this.medicineRepository.save(medicine);
    }
}
