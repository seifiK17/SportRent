package com.example.sportrentpro2.entities;
import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.List;

@Entity
public class Rental {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private LocalDate dateFrom;
    private LocalDate dateTo;
    private double totalPrice;

    public Customer getCustomer() {
        return customer;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setDateFrom(LocalDate dateFrom) {
        this.dateFrom = dateFrom;
    }

    public void setDateTo(LocalDate dateTo) {
        this.dateTo = dateTo;
    }

    public void setTotalPrice(double totalPrice) {
        this.totalPrice = totalPrice;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public void setRentalItems(List<RentalItem> rentalItems) {
        this.rentalItems = rentalItems;
    }

    public Long getId() {
        return id;
    }

    public LocalDate getDateFrom() {
        return dateFrom;
    }

    public LocalDate getDateTo() {
        return dateTo;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public List<RentalItem> getRentalItems() {
        return rentalItems;
    }

    @ManyToOne
    private Customer customer;

    @OneToMany(mappedBy = "rental")
    private List<RentalItem> rentalItems;
}