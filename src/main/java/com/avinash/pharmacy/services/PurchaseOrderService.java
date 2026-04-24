package com.avinash.pharmacy.services;

import com.avinash.pharmacy.exceptions.MedicineNotFoundException;
import com.avinash.pharmacy.exceptions.PurchaseOrderNotFoundException;
import com.avinash.pharmacy.exceptions.SupplierNotFoundException;
import com.avinash.pharmacy.models.Medicine;
import com.avinash.pharmacy.models.PurchaseOrder;
import com.avinash.pharmacy.models.PurchaseOrderItem;
import com.avinash.pharmacy.models.Supplier;
import com.avinash.pharmacy.repositories.MedicineRepository;
import com.avinash.pharmacy.repositories.PurchaseOrderRepository;
import com.avinash.pharmacy.repositories.SupplierRepository;
import com.avinash.pharmacy.utils.Status;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PurchaseOrderService {

    private final SupplierRepository supplierRepository;
    private final MedicineRepository medicineRepository;
    private final PurchaseOrderRepository purchaseOrderRepository;
    private final MedicineService medicineService;

    @Transactional
    public PurchaseOrder createPurchaseOrder(PurchaseOrder purchaseOrder){

        Supplier supplier = this.supplierRepository.findById(purchaseOrder.getSupplier().getId())
                .orElseThrow(() -> {
                    return new SupplierNotFoundException("Supplier not found!");
                });

        purchaseOrder.setSupplier(supplier);
        purchaseOrder.setOrderDate(LocalDate.now());
        purchaseOrder.setStatus(Status.PENDING);

        double amount = 0;

        for (PurchaseOrderItem item: purchaseOrder.getItems()){
            Medicine medicine = this.medicineRepository.findById(item.getMedicine().getId()).orElseThrow(() -> {
                return new MedicineNotFoundException("No medicine found for given medicine Id: " + item.getMedicine().getId());
            });

            item.setUnitPrice(medicine.getPrice());
            item.setTotalPrice(item.getQuantity() * item.getUnitPrice());
            amount += item.getTotalPrice();
            item.setPurchaseOrder(purchaseOrder);
        }

        purchaseOrder.setTotalAmount(amount);
        return this.purchaseOrderRepository.save(purchaseOrder);
    }

    @Transactional
    public PurchaseOrder receivePurchaseOrder(Long id){
        PurchaseOrder order = this.purchaseOrderRepository.findById(id)
                .orElseThrow(() -> {
                    return new PurchaseOrderNotFoundException("No purchase order registered with given Purchase Order Id: " + id);
                });

        if (order.getStatus() != Status.PENDING){
            throw new IllegalStateException("Purchase Order is not in PENDING state");
        }

        for (PurchaseOrderItem item: order.getItems()){
            this.medicineService.increaseStock(item.getMedicine().getId(), item.getQuantity());
        }

        order.setStatus(Status.RECEIVED);
        return this.purchaseOrderRepository.save(order);
    }

    public List<PurchaseOrder> getAllPurchaseOrders(){
        return this.purchaseOrderRepository.findAll();
    }

    public PurchaseOrder getPurchaseOrderById(Long id){
        return purchaseOrderRepository.findById(id)
                .orElseThrow(() -> {
                    return new PurchaseOrderNotFoundException("Purchase Order not found!");
                });
    }
}
