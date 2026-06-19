package com.example.sportrentpro2;

import com.example.sportrentpro2.entities.Branch;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class BranchTest {

    @Test
    void testBranchProperties() {
        Branch branch = new Branch();
        branch.setName("Pobočka Praha");
        branch.setCity("Praha");

        assertEquals("Pobočka Praha", branch.getName());
        assertEquals("Praha", branch.getCity());
    }

    @Test
    void testBranchIdIsNullByDefault() {
        Branch branch = new Branch();
        assertNull(branch.getId());
    }
}
