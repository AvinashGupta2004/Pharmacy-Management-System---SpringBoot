package com.avinash.pharmacy.services;

import com.avinash.pharmacy.DTO.request.SupplierRequestDTO;
import com.avinash.pharmacy.DTO.response.SupplierResponseDTO;
import com.avinash.pharmacy.exceptions.SupplierAlreadyExistsException;
import com.avinash.pharmacy.exceptions.SupplierNotFoundException;
import com.avinash.pharmacy.models.*;
import com.avinash.pharmacy.repositories.SupplierRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SupplierService {

    private final SupplierRepository supplierRepository;

    private SupplierResponseDTO mapToResponseDTO(Supplier supplier){
        return SupplierResponseDTO.builder()
                .id(supplier.getId())
                .name(supplier.getName())
                .email(supplier.getEmailAddress())
                .address(supplier.getAddress())
                .contact_person(supplier.getContactPerson())
                .gst_number(supplier.getGstNumber())
                .phone_number(supplier.getPhoneNumber())
                .createdAt(supplier.getCreatedAt())
                .build();
    }

    public SupplierResponseDTO addSupplier(SupplierRequestDTO dto){

        if (dto.getName() == null || dto.getName().trim().isEmpty()){
            throw new IllegalArgumentException("Supplier name is required!");
        }

        boolean isSupplierSaved = this.supplierRepository.existsSupplierByNameIgnoreCase(dto.getName().toUpperCase().trim());
        if (isSupplierSaved){
            throw new SupplierAlreadyExistsException("Same Supplier details found with given Name : " + dto.getName().toUpperCase().trim());
        }
        Supplier supplier = Supplier.builder()
                .name(dto.getName().toUpperCase().trim())
                .contactPerson(dto.getContact_person())
                .phoneNumber(dto.getPhone_number())
                .emailAddress(dto.getEmail())
                .address(dto.getAddress())
                .gstNumber(dto.getGst_number())
                .build();

        Supplier saved = this.supplierRepository.save(supplier);
        return mapToResponseDTO(supplier);
    }

    public SupplierResponseDTO getSupplierById(Long id){
        Supplier supplier = this.supplierRepository
                .findById(id)
                .orElseThrow(() -> new SupplierNotFoundException("Supplier not found with given supplier id: " + id));

        return mapToResponseDTO(supplier);
    }

//    public List<SupplierResponseDTO> searchSuppliersByName(String name){
//        if (name == null || name.trim().isEmpty()){
//            return getAllSuppliers();
//        }
//
//        return this.supplierRepository.findByNameContainingIgnoreCase(name.trim())
//                .stream()
//                .map(this::mapToResponseDTO)
//                .collect(Collectors.toList());
//    }

    @Transactional
    public SupplierResponseDTO updateSupplier(Long id, SupplierRequestDTO dto){
        Supplier existing = this.supplierRepository
                .findById(id)
                .orElseThrow(() -> new SupplierNotFoundException("Supplier not found with supplier id: "+ id));

        if (dto.getName() != null && !dto.getName().trim().isEmpty()){
            existing.setName(dto.getName().toUpperCase().trim());
        }

        if (dto.getContact_person() != null){
            existing.setContactPerson(dto.getContact_person());
        }

        if (dto.getPhone_number() != null){
            existing.setPhoneNumber(dto.getPhone_number());
        }

        if (dto.getEmail() != null){
            existing.setEmailAddress(dto.getEmail());
        }

        if (dto.getAddress() != null){
            existing.setAddress(dto.getAddress());
        }

        if (dto.getGst_number() != null){
            existing.setGstNumber(dto.getGst_number());
        }

        Supplier updated = this.supplierRepository
                .save(existing);

        return mapToResponseDTO(updated);
    }

    @Transactional
    public void deleteSupplier(Long id){
        if (!supplierRepository.existsById(id)){
            throw new SupplierNotFoundException("Supplier not found with supplier id: " + id);
        }

        supplierRepository.deleteById(id);
    }
}
