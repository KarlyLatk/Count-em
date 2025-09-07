package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class GroceryCounterTest {
    GroceryCounter groceryCounter;

    @BeforeEach
    void setUp() {
        groceryCounter = new GroceryCounter();
    }

    @Test
    public void testTens() {
        groceryCounter.tens();
        assertEquals("$10.00", groceryCounter.total());
    }
}
