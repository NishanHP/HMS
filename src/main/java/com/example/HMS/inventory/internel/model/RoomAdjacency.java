package com.example.HMS.inventory.internel.model;

import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;

@Entity
@Getter
@Table(name = "room_adjacency")
public class RoomAdjacency {
    @EmbeddedId
    private RoomAdjacencyId id;

    protected RoomAdjacency() {}
}
