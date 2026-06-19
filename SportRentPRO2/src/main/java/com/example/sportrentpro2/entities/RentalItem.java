package com.example.sportrentpro2.entities;
import jakarta.persistence.*;

@Entity
public class RentalItem {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Rental rental;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setRental(Rental rental) {
        this.rental = rental;
    }

    public void setEquipmentItem(EquipmentItem equipmentItem) {
        this.equipmentItem = equipmentItem;
    }

    public Rental getRental() {
        return rental;
    }

    public EquipmentItem getEquipmentItem() {
        return equipmentItem;
    }

    @ManyToOne
    private EquipmentItem equipmentItem;
}