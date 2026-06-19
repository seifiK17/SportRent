package com.example.sportrentpro2;

import com.example.sportrentpro2.entities.Equipment;
import com.example.sportrentpro2.repositories.EquipmentRepository;
import com.example.sportrentpro2.services.RentalService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class RentalServiceTest {

    @Mock
    private EquipmentRepository equipmentRepository;

    @InjectMocks
    private RentalService rentalService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testCalculatePriceWithoutDiscount() {
        Equipment eq = new Equipment();
        eq.setModelName("Kolo");
        eq.setPricePerDay(100.0);

        when(equipmentRepository.findById(1L)).thenReturn(Optional.of(eq));

        double price = rentalService.calculateDiscount(1L, 3);
        assertEquals(300.0, price, 0.01);
    }

    @Test
    void testCalculatePriceWithDiscount() {
        Equipment eq = new Equipment();
        eq.setModelName("Kolo");
        eq.setPricePerDay(100.0);

        when(equipmentRepository.findById(1L)).thenReturn(Optional.of(eq));

        double price = rentalService.calculateDiscount(1L, 10);
        assertEquals(900.0, price, 0.01); // 10 days * 100 * 0.9
    }
}
