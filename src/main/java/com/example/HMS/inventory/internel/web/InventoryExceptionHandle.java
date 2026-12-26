package com.example.HMS.inventory.internel.web;

import com.example.HMS.inventory.api.CategoryNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class InventoryExceptionHandle {

    @ExceptionHandler(CategoryNotFoundException.class)
    ProblemDetail handleNotFound(CategoryNotFoundException ex){
        return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, ex.getMessage());
    }
}
