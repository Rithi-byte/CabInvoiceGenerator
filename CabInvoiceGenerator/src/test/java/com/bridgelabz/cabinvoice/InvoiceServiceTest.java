package com.bridgelabz.cabinvoice;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class InvoiceServiceTest {

    private InvoiceService invoiceService;

    // A fresh service with an empty repository before every test
    @BeforeEach
    void setUp() {
        invoiceService = new InvoiceService(new RideRepository());
    }

    // Each user's invoice includes only that user's rides
    @Test
    void givenUserId_ShouldReturnInvoiceForThatUser() {
        invoiceService.addRides("user1", new Ride(2.0, 5), new Ride(0.1, 1));
        invoiceService.addRides("user2", new Ride(5.0, 10));

        assertEquals(new InvoiceSummary(2, 30.0), invoiceService.getInvoice("user1"));
        assertEquals(new InvoiceSummary(1, 60.0), invoiceService.getInvoice("user2"));
    }

    // Rides added at different times are combined
    @Test
    void givenRidesAddedTwice_ShouldIncludeAllRides() {
        invoiceService.addRides("user1", new Ride(2.0, 5));
        invoiceService.addRides("user1", new Ride(0.1, 1));

        assertEquals(new InvoiceSummary(2, 30.0), invoiceService.getInvoice("user1"));
    }

    // Asking for an unknown user must fail clearly
    @Test
    void givenUnknownUserId_ShouldThrowException() {
        assertThrows(InvoiceServiceException.class, () -> invoiceService.getInvoice("unknownUser"));
    }
}