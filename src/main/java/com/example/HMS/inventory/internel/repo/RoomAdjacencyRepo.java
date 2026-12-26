package com.example.HMS.inventory.internel.repo;

import com.example.HMS.inventory.internel.model.RoomAdjacency;
import com.example.HMS.inventory.internel.model.RoomAdjacencyId;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoomAdjacencyRepo extends JpaRepository<RoomAdjacency, RoomAdjacencyId> {

}
