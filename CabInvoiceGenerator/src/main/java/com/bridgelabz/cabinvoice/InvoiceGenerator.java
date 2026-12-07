package com.bridgelabz.cabinvoice;

/*
 * UC1 - Calculate Fare
 * Given distance and time, the invoice generator should return the total fare
 * for the journey. Cost: Rs. 10 per km + Rs. 1 per minute. Minimum fare: Rs. 5.
 *
 * UC2 - Multiple Rides
 * The invoice generator should take in multiple rides and calculate the
 * aggregate total for all.
 *
 * UC3 - Enhanced Invoice
 * The invoice generator should return the total number of rides, the total
 * fare and the average fare per ride.
 *
 * UC5 - Premium Rides
 * Each ride is priced according to its category (Normal or Premium).
 */
public class InvoiceGenerator {

    // Normal-ride fare, kept for single journeys without a category
    public double calculateFare(double distanceInKm, int timeInMinutes) {
        return RideCategory.NORMAL.calculateFare(distanceInKm, timeInMinutes);
    }

    // Fare for one ride, using that ride's own category
    public double calculateFare(Ride ride) {
        return ride.getRideCategory().calculateFare(ride.getDistanceInKm(), ride.getTimeInMinutes());
    }

    // Adds up the fare of every ride
    public double calculateTotalFare(Ride... rides) {
        double totalFare = 0;
        for (Ride ride : rides) {
            totalFare += calculateFare(ride);
        }
        return totalFare;
    }

    // Builds the full invoice for a set of rides
    public InvoiceSummary generateInvoice(Ride... rides) {
        return new InvoiceSummary(rides.length, calculateTotalFare(rides));
    }
}