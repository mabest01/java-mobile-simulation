package com.elmahdi.parking;

import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ParkingServiceTest {
    @Test
    void blocksDoubleReservation() {
        ParkingService service = new ParkingService();
        service.addSpot(new ParkingSpot("A1", false, false));
        LocalDateTime start = LocalDateTime.of(2026, 5, 6, 9, 0);
        assertTrue(service.reserve(new Reservation("A1", "a", start, start.plusHours(2))));
        assertFalse(service.reserve(new Reservation("A1", "b", start.plusMinutes(30), start.plusHours(3))));
    }
}
