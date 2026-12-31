package com.example.HMS.inventory.api;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/**
 * The nights of a stay: checkIn is included, checkOut is not.
 * An invalid StayPeriod cannot be created, so code that receives one doesn't need to check it again.
 * "Check-in is not in the past" is not checked here, because it depends on today's date.
 */
public record StayPeriod(LocalDate checkIn, LocalDate checkOut) {

    // must match chk_res_max_stay in V5__reservations.sql
    public static final int MAX_NIGHTS = 30;

    public StayPeriod {
        if (checkIn == null || checkOut == null) {
            throw new InvalidStayException("Check-in and check-out dates are required");
        }
        if (!checkOut.isAfter(checkIn)) {
            throw new InvalidStayException("Check-out must be after check-in");
        }
        if (ChronoUnit.DAYS.between(checkIn, checkOut) > MAX_NIGHTS) {
            throw new InvalidStayException("A stay can be at most " + MAX_NIGHTS + " nights");
        }
    }

    public long nights() {
        return ChronoUnit.DAYS.between(checkIn, checkOut);
    }
}
