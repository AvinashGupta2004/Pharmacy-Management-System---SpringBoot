package com.avinash.pharmacy.repositories;

import com.avinash.pharmacy.models.Medicine;
import com.avinash.pharmacy.models.Sale;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SaleRepository extends JpaRepository<Sale, Long> {
}
