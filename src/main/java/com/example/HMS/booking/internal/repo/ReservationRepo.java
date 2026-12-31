package com.example.HMS.booking.internal.repo;

import com.example.HMS.booking.internal.model.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ReservationRepo extends JpaRepository<Reservation, UUID> {
}
