package com.bridgelabz.cabinvoice;

/*
 * UC1 - Calculate Fare
 *
 * Given distance and time, the invoice generator should return the total fare
 * for the journey.
 * Cost: Rs. 10 per kilometer + Rs. 1 per minute. Minimum fare: Rs. 5.
 */
public class InvoiceGenerator {

    private static final double COST_PER_KILOMETER = 10.0;
    private static final double COST_PER_MINUTE = 1.0;
    private static final double MINIMUM_FARE = 5.0;

    // Calculates the fare for one journey, never charging below the minimum fare
    public double calculateFare(double distanceInKm, int timeInMinutes) {
        // Negative values are invalid input
        if (distanceInKm < 0 || timeInMinutes < 0) {
            throw new IllegalArgumentException("Distance and time cannot be negative");
        }
        double totalFare = distanceInKm * COST_PER_KILOMETER + timeInMinutes * COST_PER_MINUTE;
        return Math.max(totalFare, MINIMUM_FARE);
    }
}