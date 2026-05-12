package com.re.ss13.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "prescription_details")
public class PrescriptionDetail {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "prescription_id") // Khóa ngoại trỏ về bảng prescriptions
    private Prescription prescription;

    @ManyToOne
    @JoinColumn(name = "medicine_id") // Khóa ngoại trỏ về bảng medicines
    private Medicine medicine;

    private int quantity;

    public void setPrescription(Prescription prescription) {
    }
}