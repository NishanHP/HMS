package com.example.HMS.inventory.internel.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import java.io.Serializable;

@Embeddable
public class RoomAdjacencyId implements Serializable {

    @Column(name = "room_a", nullable = false)
    private long roomA;

    @Column(name = "room_b", nullable = false)
    private long roomB;

    protected RoomAdjacencyId() {
    }

    public RoomAdjacencyId(Long roomA, Long roomB) {
        if (roomA == null || roomB == null) {
            throw new IllegalArgumentException("Both room ids are required");
        }
        if (roomA >= roomB) {
            throw new IllegalArgumentException("roomA must be less than roomB");
        }
        this.roomA = roomA;
        this.roomB = roomB;
    }
}