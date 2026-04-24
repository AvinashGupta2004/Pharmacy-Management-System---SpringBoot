package com.avinash.pharmacy.repositories;

import com.avinash.pharmacy.models.Medicine;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MedicineRepository extends JpaRepository<Medicine, Long> {
    List<Medicine> findByNameContainingIgnoreCase(String name);

    List<Medicine> findByQuantityLessThan(Integer quantityIsLessThan);

    boolean existsMedicineByNameIgnoreCase(
            @NotBlank(message = "Name is required!")
            @Size(min = 3, max = 100)
            String name);
}
