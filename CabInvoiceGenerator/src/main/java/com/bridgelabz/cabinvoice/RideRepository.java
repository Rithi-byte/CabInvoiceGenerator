package com.bridgelabz.cabinvoice;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/*
 * Stores the rides taken by each user, identified by user id.
 */
public class RideRepository {

    private final Map<String, List<Ride>> ridesByUserId = new HashMap<>();

    // Adds rides to the user's list, creating the list on first use
    public void addRides(String userId, Ride... rides) {
        ridesByUserId.computeIfAbsent(userId, newUserId -> new ArrayList<>()).addAll(Arrays.asList(rides));
    }

    // Returns a read-only list of the user's rides
    public List<Ride> getRides(String userId) {
        List<Ride> userRides = ridesByUserId.get(userId);
        if (userRides == null) {
            throw new InvoiceServiceException("No rides found for user: " + userId);
        }
        return Collections.unmodifiableList(userRides);
    }
}