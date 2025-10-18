package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AppTesting {

    private App calculator = new App();

    @Test
    public void testAdd() {
        assertEquals(7, calculator.add(2, 5));
    }

    @Test
    public void testSubtract() {
        assertEquals(2, calculator.subtract(4, 2));
    }

    @Test
    public void testMultiply() {
        assertEquals(10, calculator.multiply(2, 5));
    }

}