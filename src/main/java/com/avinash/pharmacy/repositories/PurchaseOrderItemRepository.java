package com.avinash.pharmacy.repositories;

import com.avinash.pharmacy.models.Medicine;
import com.avinash.pharmacy.models.PurchaseOrderItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PurchaseOrderItemRepository extends JpaRepository<PurchaseOrderItem, Long> {
}
