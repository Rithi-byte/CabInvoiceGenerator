package com.bridgelabz.cabinvoice;

import java.util.Objects;

/*
 * UC3 - Enhanced Invoice
 * The invoice contains the total number of rides, the total fare and the
 * average fare per ride.
 */
public class InvoiceSummary {

    private final int numberOfRides;
    private final double totalFare;
    private final double averageFare;

    public InvoiceSummary(int numberOfRides, double totalFare) {
        this.numberOfRides = numberOfRides;
        this.totalFare = totalFare;
        // Avoid dividing by zero when there are no rides
        this.averageFare = numberOfRides == 0 ? 0 : totalFare / numberOfRides;
    }

    public int getNumberOfRides() {
        return numberOfRides;
    }

    public double getTotalFare() {
        return totalFare;
    }

    public double getAverageFare() {
        return averageFare;
    }

    // Two invoices are equal when all three values match
    @Override
    public boolean equals(Object otherObject) {
        if (this == otherObject) {
            return true;
        }
        if (!(otherObject instanceof InvoiceSummary)) {
            return false;
        }
        InvoiceSummary otherInvoice = (InvoiceSummary) otherObject;
        return numberOfRides == otherInvoice.numberOfRides
                && Double.compare(totalFare, otherInvoice.totalFare) == 0
                && Double.compare(averageFare, otherInvoice.averageFare) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(numberOfRides, totalFare, averageFare);
    }

    @Override
    public String toString() {
        return "InvoiceSummary{rides=" + numberOfRides + ", totalFare=" + totalFare
                + ", averageFare=" + averageFare + "}";
    }
}