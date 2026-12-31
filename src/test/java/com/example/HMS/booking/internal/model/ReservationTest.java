package com.example.HMS.booking.internal.model;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.util.Map;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ReservationTest {

    private static final UUID USER_ID = UUID.randomUUID();
    private static final LocalDate JAN_10 = LocalDate.of(2027, 1, 10);
    private static final LocalDate JAN_12 = LocalDate.of(2027, 1, 12);
    private static final Map<String, Object> PRICE = Map.of("total", 280);
    private static final Instant EXPIRES_AT = Instant.parse("2027-01-01T10:15:00Z");
    private static final BigDecimal TOTAL = new BigDecimal("280.00");

    @Test
    void newReservationStartsAsHold() {
        Reservation reservation = reservation(JAN_10, JAN_12, 2);

        assertThat(reservation.getStatus()).isEqualTo(ReservationStatus.HELD);
        assertThat(reservation.getUserId()).isEqualTo(USER_ID);
        assertThat(reservation.getCheckIn()).isEqualTo(JAN_10);
        assertThat(reservation.getCheckOut()).isEqualTo(JAN_12);
        assertThat(reservation.getExpiresAt()).isEqualTo(EXPIRES_AT);
    }

    @Test
    void rejectsCheckOutOnCheckInDay() {
        assertThatThrownBy(() -> reservation(JAN_10, JAN_10, 1))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("after");
    }

    @Test
    void rejectsCheckOutBeforeCheckIn() {
        assertThatThrownBy(() -> reservation(JAN_12, JAN_10, 1))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("after");
    }

    @Test
    void rejectsMissingDates() {
        assertThatThrownBy(() -> reservation(null, JAN_12, 1))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> reservation(JAN_10, null, 1))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void allowsOneToThreeRooms() {
        assertThat(reservation(JAN_10, JAN_12, 1).getRoomCount()).isEqualTo((short) 1);
        assertThat(reservation(JAN_10, JAN_12, 3).getRoomCount()).isEqualTo((short) 3);
    }

    @Test
    void rejectsZeroRooms() {
        assertThatThrownBy(() -> reservation(JAN_10, JAN_12, 0))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("between 1 and 3");
    }

    @Test
    void rejectsFourRooms() {
        assertThatThrownBy(() -> reservation(JAN_10, JAN_12, 4))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("between 1 and 3");
    }

    @Test
    void rejectsMissingUserId() {
        assertThatThrownBy(() -> new Reservation(
                null, JAN_10, JAN_12, (short) 1, PRICE, EXPIRES_AT, TOTAL, "USD"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("userId");
    }

    @Test
    void rejectsMissingTotalAmount() {
        assertThatThrownBy(() -> new Reservation(
                USER_ID, JAN_10, JAN_12, (short) 1, PRICE, EXPIRES_AT, null, "USD"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("totalAmount");
    }

    @Test
    void rejectsMissingCurrency() {
        assertThatThrownBy(() -> new Reservation(
                USER_ID, JAN_10, JAN_12, (short) 1, PRICE, EXPIRES_AT, TOTAL, null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("currency");
    }

    // valid values for everything these tests don't change
    private Reservation reservation(LocalDate checkIn, LocalDate checkOut, int roomCount) {
        return new Reservation(
                USER_ID, checkIn, checkOut, (short) roomCount, PRICE, EXPIRES_AT, TOTAL, "USD");
    }
}
