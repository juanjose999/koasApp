package com.koasApp.controllers;

import com.koasApp.services.PriceBookService;
import com.koasApp.model.PriceBooks;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/pricebooks")
@RequiredArgsConstructor
public class priceBookController{

    private final PriceBookService priceBookService;

    @PostMapping
    public ResponseEntity<?> save(@RequestBody PriceBooks priceBook) {
        return new ResponseEntity<>(priceBookService.savePriceBook(priceBook), HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<?> getAll() {
        return new ResponseEntity<>(priceBookService.findAllPriceBooks(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        return new ResponseEntity<>(priceBookService.findPriceBookById(id), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        return new ResponseEntity<>(priceBookService.deletePriceBook(id), HttpStatus.OK);
    }


}
