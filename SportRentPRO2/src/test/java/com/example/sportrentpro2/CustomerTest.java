package com.example.sportrentpro2;

import com.example.sportrentpro2.entities.Customer;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CustomerTest {

    @Test
    void testCustomerFullName() {
        Customer customer = new Customer();
        customer.setFirstName("Jan");
        customer.setLastName("Novák");
        customer.setEmail("jan@test.cz");

        assertEquals("Jan", customer.getFirstName());
        assertEquals("Novák", customer.getLastName());
        assertEquals("jan@test.cz", customer.getEmail());
    }

    @Test
    void testCustomerEmailNotNull() {
        Customer customer = new Customer();
        customer.setEmail("test@example.com");
        assertNotNull(customer.getEmail());
    }
}
