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

    // UC1: 2 km and 5 min = 2 * 10 + 5 * 1 = 25
    @Test
    void givenDistanceAndTime_ShouldReturnTotalFare() {
        assertEquals(25.0, invoiceGenerator.calculateFare(2.0, 5), DELTA);
    }

    // UC1: 0.1 km and 1 min = 2, below the minimum, so 5 is charged
    @Test
    void givenVeryShortRide_ShouldReturnMinimumFare() {
        assertEquals(5.0, invoiceGenerator.calculateFare(0.1, 1), DELTA);
    }

    // UC1: negative input must be rejected
    @Test
    void givenNegativeDistance_ShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> invoiceGenerator.calculateFare(-1.0, 5));
    }

    // UC2: 25 + 5 (minimum fare) = 30
    @Test
    void givenMultipleRides_ShouldReturnAggregateTotalFare() {
        Ride[] rides = {new Ride(2.0, 5), new Ride(0.1, 1)};
        assertEquals(30.0, invoiceGenerator.calculateTotalFare(rides), DELTA);
    }

    // UC3: 2 rides, total 30, average 15
    @Test
    void givenMultipleRides_ShouldReturnInvoiceSummary() {
        Ride[] rides = {new Ride(2.0, 5), new Ride(0.1, 1)};
        assertEquals(new InvoiceSummary(2, 30.0), invoiceGenerator.generateInvoice(rides));
    }
}