package com.example.HMS.inventory.internel.model;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class RoomAllocationTest {

    private static final UUID RESERVATION_ID = UUID.randomUUID();
    private static final LocalDate JAN_10 = LocalDate.of(2027, 1, 10);
    private static final LocalDate JAN_12 = LocalDate.of(2027, 1, 12);

    // Room's constructor is protected: this works because the test is in the same package
    private final Room room = new Room();

    @Test
    void newAllocationIsActive() {
        RoomAllocation allocation = allocation(JAN_10, JAN_12, null);

        assertThat(allocation.isActive()).isTrue();
        assertThat(allocation.getCheckIn()).isEqualTo(JAN_10);
        assertThat(allocation.getCheckOut()).isEqualTo(JAN_12);
        assertThat(allocation.getPairGroup()).isNull();
    }

    @Test
    void keepsPairGroupOfAdjacentRooms() {
        assertThat(allocation(JAN_10, JAN_12, (short) 1).getPairGroup()).isEqualTo((short) 1);
    }

    @Test
    void rejectsPairGroupZero() {
        assertThatThrownBy(() -> allocation(JAN_10, JAN_12, (short) 0))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("pairGroup");
    }

    @Test
    void rejectsCheckOutOnCheckInDay() {
        assertThatThrownBy(() -> allocation(JAN_10, JAN_10, null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("after");
    }

    @Test
    void rejectsCheckOutBeforeCheckIn() {
        assertThatThrownBy(() -> allocation(JAN_12, JAN_10, null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("after");
    }

    private RoomAllocation allocation(LocalDate checkIn, LocalDate checkOut, Short pairGroup) {
        return new RoomAllocation(RESERVATION_ID, room, checkIn, checkOut, pairGroup);
    }
}
