package com.example.sportrentpro2.entities;
import jakarta.persistence.*;

@Entity
public class EquipmentItem {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String serialNumber;
    private boolean isFunctional = true;

    @ManyToOne
    private Equipment equipment;

    @ManyToOne
    private Branch branch;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getSerialNumber() { return serialNumber; }
    public void setSerialNumber(String serialNumber) { this.serialNumber = serialNumber; }
    public boolean isFunctional() { return isFunctional; }
    public void setFunctional(boolean functional) { isFunctional = functional; }
    public Equipment getEquipment() { return equipment; }
    public void setEquipment(Equipment equipment) { this.equipment = equipment; }
    public Branch getBranch() { return branch; }
    public void setBranch(Branch branch) { this.branch = branch; }
}
