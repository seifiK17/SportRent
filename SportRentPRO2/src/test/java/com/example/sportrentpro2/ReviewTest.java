package com.example.sportrentpro2;

import com.example.sportrentpro2.entities.Customer;
import com.example.sportrentpro2.entities.Equipment;
import com.example.sportrentpro2.entities.Review;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ReviewTest {

    @Test
    void testReviewStarsAndComment() {
        Review review = new Review();
        review.setStars(5);
        review.setComment("Výborné vybavení!");

        assertEquals(5, review.getStars());
        assertEquals("Výborné vybavení!", review.getComment());
    }

    @Test
    void testReviewLinkedToEquipment() {
        Equipment eq = new Equipment();
        eq.setModelName("Kajak");

        Review review = new Review();
        review.setEquipment(eq);

        assertNotNull(review.getEquipment());
        assertEquals("Kajak", review.getEquipment().getModelName());
    }

    @Test
    void testReviewLinkedToCustomer() {
        Customer c = new Customer();
        c.setFirstName("Jana");
        c.setLastName("Nováková");

        Review review = new Review();
        review.setCustomer(c);

        assertEquals("Jana", review.getCustomer().getFirstName());
    }
}
