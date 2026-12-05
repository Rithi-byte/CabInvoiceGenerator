package com.bridgelabz.cabinvoice;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class InvoiceGeneratorTest {

    // Allowed difference when comparing double values
    private static final double DELTA = 0.0001;
    private InvoiceGenerator invoiceGenerator;

    // A fresh generator before every test
    @BeforeEach
    void setUp() {
        invoiceGenerator = new InvoiceGenerator();
    }

    // 2 km and 5 min: 2 * 10 + 5 * 1 = 25
    @Test
    void givenDistanceAndTime_ShouldReturnTotalFare() {
        assertEquals(25.0, invoiceGenerator.calculateFare(2.0, 5), DELTA);
    }

    // 0.1 km and 1 min = 2, which is below the minimum, so 5 is charged
    @Test
    void givenVeryShortRide_ShouldReturnMinimumFare() {
        assertEquals(5.0, invoiceGenerator.calculateFare(0.1, 1), DELTA);
    }

    // Negative input must be rejected
    @Test
    void givenNegativeDistance_ShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> invoiceGenerator.calculateFare(-1.0, 5));
    }
}