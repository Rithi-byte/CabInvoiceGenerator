package com.bridgelabz.cabinvoice;

/*
 * UC5 - Premium Rides
 * The cab agency supports 2 categories of rides:
 *  - Normal  : Rs. 10 per km, Rs. 1 per minute, minimum fare Rs. 5
 *  - Premium : Rs. 15 per km, Rs. 2 per minute, minimum fare Rs. 20
 */
public enum RideCategory {

    NORMAL(10.0, 1.0, 5.0),
    PREMIUM(15.0, 2.0, 20.0);

    private final double costPerKilometer;
    private final double costPerMinute;
    private final double minimumFare;

    RideCategory(double costPerKilometer, double costPerMinute, double minimumFare) {
        this.costPerKilometer = costPerKilometer;
        this.costPerMinute = costPerMinute;
        this.minimumFare = minimumFare;
    }

    // Each category applies its own rates and minimum fare
    public double calculateFare(double distanceInKm, int timeInMinutes) {
        // Negative values are invalid input
        if (distanceInKm < 0 || timeInMinutes < 0) {
            throw new IllegalArgumentException("Distance and time cannot be negative");
        }
        double totalFare = distanceInKm * costPerKilometer + timeInMinutes * costPerMinute;
        return Math.max(totalFare, minimumFare);
    }
}