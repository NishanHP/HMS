package com.example.HMS.inventory.api;

public class CategoryNotFoundException extends RuntimeException {
    public CategoryNotFoundException(Long categoryId) {
        super("Room category " + categoryId + " not found");
    }
}
