package com.bridgelabz.cabinvoice;

/*
 * Represents a single cab ride with its distance and duration.
 */
public class Ride {

    private final double distanceInKm;
    private final int timeInMinutes;

    public Ride(double distanceInKm, int timeInMinutes) {
        this.distanceInKm = distanceInKm;
        this.timeInMinutes = timeInMinutes;
    }

    public double getDistanceInKm() {
        return distanceInKm;
    }

    public int getTimeInMinutes() {
        return timeInMinutes;
    }
}