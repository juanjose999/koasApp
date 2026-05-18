package com.koasApp.infrastructure.controller;

import com.koasApp.domain.model.PriceBooks;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pricebooks")
@RequiredArgsConstructor
public class PriceBookService {

    private final PriceBookService priceBookService;

    @PostMapping
    public ResponseEntity<?> save(@RequestBody PriceBooks priceBook) {
        return new ResponseEntity<>(priceBookService.save(priceBook), HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<?> getAll() {
        return new ResponseEntity<>(priceBookService.getAll(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        return new ResponseEntity<>(priceBookService.getById(id), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        return new ResponseEntity<>(priceBookService.delete(id), HttpStatus.OK);
    }


}
