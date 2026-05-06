package com.elmahdi.parking;

import java.util.ArrayList;
import java.util.List;

public class ParkingService {
    private final List<ParkingSpot> spots = new ArrayList<>();
    private final List<Reservation> reservations = new ArrayList<>();

    public void addSpot(ParkingSpot spot) {
        spots.add(spot);
    }

    public boolean reserve(Reservation reservation) {
        boolean spotExists = spots.stream().anyMatch(spot -> spot.code().equals(reservation.spotCode()));
        boolean conflict = reservations.stream().anyMatch(existing -> existing.overlaps(reservation));
        if (!spotExists || conflict) {
            return false;
        }
        reservations.add(reservation);
        return true;
    }

    public int reservationCount() {
        return reservations.size();
    }
}
