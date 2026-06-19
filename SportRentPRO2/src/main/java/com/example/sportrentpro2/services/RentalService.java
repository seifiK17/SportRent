package com.example.sportrentpro2.services;

import com.example.sportrentpro2.entities.*;
import com.example.sportrentpro2.repositories.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
public class RentalService {

    @Autowired private EquipmentRepository equipmentRepository;
    @Autowired private EquipmentItemRepository equipmentItemRepository;
    @Autowired private CustomerRepository customerRepository;
    @Autowired private RentalRepository rentalRepository;
    @Autowired private RentalItemRepository rentalItemRepository;

    public double calculateDiscount(Long equipmentId, int days) {
        var equipment = equipmentRepository.findById(equipmentId).orElseThrow();
        double price = equipment.getPricePerDay() * days;
        if (days > 7) {
            return price * 0.9;
        }
        return price;
    }

    public Rental createRental(Long customerId, Long equipmentItemId, LocalDate dateFrom, LocalDate dateTo) {
        Customer customer = customerRepository.findById(customerId).orElseThrow();
        EquipmentItem equipmentItem = equipmentItemRepository.findById(equipmentItemId).orElseThrow();

        long days = ChronoUnit.DAYS.between(dateFrom, dateTo);
        if (days <= 0) days = 1;

        double pricePerDay = equipmentItem.getEquipment().getPricePerDay();
        double totalPrice = pricePerDay * days;
        if (days > 7) totalPrice *= 0.9; // sleva

        Rental rental = new Rental();
        rental.setCustomer(customer);
        rental.setDateFrom(dateFrom);
        rental.setDateTo(dateTo);
        rental.setTotalPrice(totalPrice);
        rentalRepository.save(rental);

        RentalItem ri = new RentalItem();
        ri.setRental(rental);
        ri.setEquipmentItem(equipmentItem);
        rentalItemRepository.save(ri);

        // Označit jako nepůjčitelný
        equipmentItem.setFunctional(false);
        equipmentItemRepository.save(equipmentItem);

        return rental;
    }

    public List<Rental> getAllRentals() {
        return rentalRepository.findAll();
    }

    public void returnRental(Long rentalId) {
        Rental rental = rentalRepository.findById(rentalId).orElseThrow();
        // Vrátíme všechny kusy zpět do provozu
        for (RentalItem ri : rental.getRentalItems()) {
            EquipmentItem item = ri.getEquipmentItem();
            item.setFunctional(true);
            equipmentItemRepository.save(item);
        }
        rentalRepository.delete(rental);
    }
}
