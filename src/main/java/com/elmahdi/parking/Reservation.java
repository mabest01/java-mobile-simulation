package com.elmahdi.parking;

import java.time.LocalDateTime;

public record Reservation(String spotCode, String user, LocalDateTime start, LocalDateTime end) {
    public boolean overlaps(Reservation other) {
        return spotCode.equals(other.spotCode)
                && start.isBefore(other.end())
                && end.isAfter(other.start());
    }
}
