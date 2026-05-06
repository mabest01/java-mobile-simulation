package com.elmahdi.parking;

import java.time.LocalDateTime;

public class Main {
    public static void main(String[] args) {
        ParkingService service = new ParkingService();
        service.addSpot(new ParkingSpot("A1", false, true));
        boolean reserved = service.reserve(new Reservation("A1", "student@eilco", LocalDateTime.now(), LocalDateTime.now().plusHours(2)));
        System.out.println("Reservation accepted: " + reserved);
    }
}
