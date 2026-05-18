package com.koasApp.infrastructure.controller;

import com.koasApp.application.PriceEntryService;
import com.koasApp.domain.model.PriceEntry;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/priceEntry")
@RequiredArgsConstructor
public class PriceEntryController {

    private final PriceEntryService priceEntryService;

    @PostMapping
    public ResponseEntity<?> create(@RequestBody PriceEntry priceEntry) {
        return new ResponseEntity<>(priceEntryService.save(priceEntry), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        return new ResponseEntity<>(priceEntryService.findById(id), HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<?> getAll() {
        return new ResponseEntity<>(priceEntryService.findAll(), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        return new ResponseEntity<>(priceEntryService.delete(id), HttpStatus.OK);
    }

}
