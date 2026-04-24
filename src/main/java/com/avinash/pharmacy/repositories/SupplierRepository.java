package com.avinash.pharmacy.repositories;

import com.avinash.pharmacy.DTO.response.SupplierResponseDTO;
import com.avinash.pharmacy.models.Medicine;
import com.avinash.pharmacy.models.Supplier;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SupplierRepository extends JpaRepository<Supplier, Long> {
    List<Supplier> findByNameContainingIgnoreCase(String name);

    boolean existsSupplierByNameIgnoreCase(String name);
}
