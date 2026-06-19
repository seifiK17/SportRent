package com.example.sportrentpro2;

import com.example.sportrentpro2.entities.Category;
import com.example.sportrentpro2.entities.Equipment;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class EquipmentTest {

    @Test
    void testEquipmentProperties() {
        Equipment equipment = new Equipment();
        equipment.setModelName("Horské kolo");
        equipment.setPricePerDay(350.0);

        assertEquals("Horské kolo", equipment.getModelName());
        assertEquals(350.0, equipment.getPricePerDay());
    }

    @Test
    void testEquipmentCategoryAssignment() {
        Category cat = new Category();
        cat.setName("Cyklistika");

        Equipment equipment = new Equipment();
        equipment.setCategory(cat);

        assertNotNull(equipment.getCategory());
        assertEquals("Cyklistika", equipment.getCategory().getName());
    }

    @Test
    void testEquipmentDefaultPriceIsZero() {
        Equipment equipment = new Equipment();
        assertEquals(0.0, equipment.getPricePerDay());
    }
}
