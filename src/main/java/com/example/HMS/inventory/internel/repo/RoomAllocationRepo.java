package com.example.HMS.inventory.internel.repo;

import com.example.HMS.inventory.internel.model.RoomAllocation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface RoomAllocationRepo extends JpaRepository<RoomAllocation, Long> {
    List<RoomAllocation> findByReservationId(UUID reservationId);
}
