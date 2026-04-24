package com.avinash.pharmacy.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Data
@Entity
@Table(name = "pharmacy_sales")
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Sale {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "sale_date", nullable = false)
    @NotNull(message = "Sale date is required!")
    private LocalDateTime saleDate;

    @Column(name = "patient_name", nullable = false)
    @NotBlank(message = "Patient name cannot be left Empty!")
    private String patientName;

    @Column(name = "patient_age", nullable = false)
    @Min(value = 0, message = "Patient Age should be greater than or equal to 0")
    @NotNull(message = "Patient age is required!")
    private Integer patientAge;

    @Column(name = "doctor_name")
    private String doctorName;

    @Column(name = "total_amount", nullable = false)
    @PositiveOrZero(message = "Total amount should be greater than or equal to 0")
    @NotNull(message = "Total Amount is required!")
    private Double totalAmount;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "employee_id")
    private Employee soldBy;

    @OneToMany(mappedBy = "sale", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<SaleItem> items = new ArrayList<>();

    @CreationTimestamp
    private LocalDateTime createdAt;

}
