package com.example.HMS.inventory.internel.web;

import com.example.HMS.inventory.api.InventoryCatalog;
import com.example.HMS.inventory.internel.dto.RoomCategoryDTO;
import com.example.HMS.inventory.internel.dto.RoomDTO;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {

    private final InventoryCatalog inventoryCatalog;

    public CategoryController(InventoryCatalog inventoryCatalog) {
        this.inventoryCatalog = inventoryCatalog;
    }

    @GetMapping
    List<RoomCategoryDTO> listCategories() {
        return inventoryCatalog.listRoomCategories();
    }

    //search for particular category
    @GetMapping("/{id}")
    RoomCategoryDTO getCategoryById(@PathVariable Long id) {
        return inventoryCatalog.getRoomCategory(id);
    }

    //list every room in given category
    @GetMapping("/{id}/rooms")
    List<RoomDTO> listRooms(@PathVariable Long id) {
        return inventoryCatalog.listActiveRooms(id);
    }
}
