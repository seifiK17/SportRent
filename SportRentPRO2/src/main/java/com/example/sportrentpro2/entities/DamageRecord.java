package com.example.sportrentpro2.entities;
import jakarta.persistence.*;

@Entity
public class DamageRecord {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String description;
    private double repairCost;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setRepairCost(double repairCost) {
        this.repairCost = repairCost;
    }

    public void setRentalItem(RentalItem rentalItem) {
        this.rentalItem = rentalItem;
    }

    public String getDescription() {
        return description;
    }

    public double getRepairCost() {
        return repairCost;
    }

    public RentalItem getRentalItem() {
        return rentalItem;
    }

    @OneToOne
    private RentalItem rentalItem;
}
