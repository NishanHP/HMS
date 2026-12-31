package com.example.HMS.inventory.api;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class StayPeriodTest {

    private static final LocalDate JAN_10 = LocalDate.of(2027, 1, 10);

    @Test
    void countsNightsBetweenCheckInAndCheckOut() {
        StayPeriod stay = new StayPeriod(JAN_10, JAN_10.plusDays(2));

        assertThat(stay.nights()).isEqualTo(2);
    }

    @Test
    void oneNightIsTheShortestStay() {
        assertThat(new StayPeriod(JAN_10, JAN_10.plusDays(1)).nights()).isEqualTo(1);
    }

    @Test
    void rejectsCheckOutOnCheckInDay() {
        assertInvalid(JAN_10, JAN_10, "after check-in");
    }

    @Test
    void rejectsCheckOutBeforeCheckIn() {
        assertInvalid(JAN_10, JAN_10.minusDays(1), "after check-in");
    }

    @Test
    void allowsExactlyThirtyNights() {
        assertThat(new StayPeriod(JAN_10, JAN_10.plusDays(30)).nights()).isEqualTo(30);
    }

    @Test
    void rejectsThirtyOneNights() {
        assertInvalid(JAN_10, JAN_10.plusDays(31), "at most 30 nights");
    }

    @Test
    void rejectsMissingCheckIn() {
        assertInvalid(null, JAN_10, "required");
    }

    @Test
    void rejectsMissingCheckOut() {
        assertInvalid(JAN_10, null, "required");
    }

    private void assertInvalid(LocalDate checkIn, LocalDate checkOut, String expectedMessage) {
        assertThatThrownBy(() -> new StayPeriod(checkIn, checkOut))
                .isInstanceOf(InvalidStayException.class)
                .hasMessageContaining(expectedMessage);
    }
}
