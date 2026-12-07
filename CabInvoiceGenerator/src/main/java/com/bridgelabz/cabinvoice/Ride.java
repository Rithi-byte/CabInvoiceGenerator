package com.bridgelabz.cabinvoice;

/*
 * Represents a single cab ride with its distance, duration and category.
 */
public class Ride {

    private final double distanceInKm;
    private final int timeInMinutes;
    private final RideCategory rideCategory;

    // Rides are NORMAL unless stated otherwise, so earlier code keeps working
    public Ride(double distanceInKm, int timeInMinutes) {
        this(distanceInKm, timeInMinutes, RideCategory.NORMAL);
    }

    public Ride(double distanceInKm, int timeInMinutes, RideCategory rideCategory) {
        this.distanceInKm = distanceInKm;
        this.timeInMinutes = timeInMinutes;
        this.rideCategory = rideCategory;
    }

    public double getDistanceInKm() {
        return distanceInKm;
    }

    public int getTimeInMinutes() {
        return timeInMinutes;
    }

    public RideCategory getRideCategory() {
        return rideCategory;
    }
}