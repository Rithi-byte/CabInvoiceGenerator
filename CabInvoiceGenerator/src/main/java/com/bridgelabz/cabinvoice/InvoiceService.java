package com.bridgelabz.cabinvoice;

import java.util.List;

/*
 * UC4 - Invoice Service
 * Given a user id, the invoice service gets the list of rides from the
 * RideRepository and returns the invoice.
 */
public class InvoiceService {

    private final RideRepository rideRepository;
    private final InvoiceGenerator invoiceGenerator;

    public InvoiceService(RideRepository rideRepository) {
        this.rideRepository = rideRepository;
        this.invoiceGenerator = new InvoiceGenerator();
    }

    // Records new rides for a user
    public void addRides(String userId, Ride... rides) {
        rideRepository.addRides(userId, rides);
    }

    // Fetches the user's rides and turns them into an invoice
    public InvoiceSummary getInvoice(String userId) {
        List<Ride> userRides = rideRepository.getRides(userId);
        return invoiceGenerator.generateInvoice(userRides.toArray(new Ride[0]));
    }
}