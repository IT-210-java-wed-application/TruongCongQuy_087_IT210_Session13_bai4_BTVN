package com.re.ss13.entity;

import jakarta.persistence.*;

import java.util.Date;

@Entity
@Table(name = "medicines")
public class Medicine {

    @Id // Xác định đây là khóa chính
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private long id;

    @Column(name = "name", length = 255, nullable = false)
    private String name;

    @Column(name = "unit", length = 50)
    private String unit;

    @Column(name = "expiry_date") // Tên cột trong DB có thể là expiry_date
    private Date expiryDate;

    public Medicine() {
    }

    public Medicine(String name, String unit) {
        this.name = name;
        this.unit = unit;
    }

    public long getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public Date getExpiryDate() {
        return expiryDate;
    }

    public void setExpiryDate(Date expiryDate) {
        this.expiryDate = expiryDate;
    }
}