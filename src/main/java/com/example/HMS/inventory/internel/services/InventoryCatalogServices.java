package com.example.HMS.inventory.internel.services;

import com.example.HMS.inventory.api.CategoryNotFoundException;
import com.example.HMS.inventory.api.InventoryCatalog;
import com.example.HMS.inventory.internel.dto.RoomCategoryDTO;
import com.example.HMS.inventory.internel.dto.RoomDTO;
import com.example.HMS.inventory.internel.model.Room;
import com.example.HMS.inventory.internel.model.RoomCategory;
import com.example.HMS.inventory.internel.repo.RoomCategoryRepo;
import com.example.HMS.inventory.internel.repo.RoomRepo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Optional;

@Service
@Transactional(readOnly = true)
public class InventoryCatalogServices implements InventoryCatalog {

    private final RoomCategoryRepo categories;
    private final RoomRepo rooms;

    InventoryCatalogServices(RoomCategoryRepo categories, RoomRepo rooms){
        this.categories = categories;
        this.rooms = rooms;
    }

    @Override
    public List<RoomCategoryDTO> listRoomCategories() {
        return categories.findByActiveTrueOrderByName().stream()
                .map(this::toDto)
                .toList();
    }

    @Override
    public RoomCategoryDTO getRoomCategory(Long id) {
        Optional<RoomCategory> found =  categories.findById(id);
        if(found.isPresent()){
            return toDto(found.get());
        }

        throw new CategoryNotFoundException(id);
    }

    @Override
    public List<RoomDTO> listActiveRooms(Long categoryId) {
        requireCategoryExits(categoryId);

        List<Room> found = rooms.findByCategoryIdAndActiveTrueOrderByRoomNumberAsc(categoryId);
        if(found.isEmpty()){
            return  Collections.emptyList();
        }
        return found.stream()
                .map(this::toDto)
                .toList();
    }

    private RoomCategoryDTO toDto(RoomCategory roomCategory){
        return new RoomCategoryDTO(
                roomCategory.getId(),
                roomCategory.getName(),
                roomCategory.getCode(),
                roomCategory.getDescription(),
                roomCategory.getMaxOccupancy(),
                roomCategory.getBasePrice(),
                roomCategory.getCurrency()
        );
    }

    private RoomDTO toDto(Room room){
        return new RoomDTO(
                room.getId(),
                room.getCategory().getId(),
                room.getRoomNumber(),
                room.getFloor(),
                room.isActive()
        );
    }

    private void requireCategoryExits(Long id){
        if(categories.findById(id).isEmpty()){
            throw new CategoryNotFoundException(id);
        }
    }
}
