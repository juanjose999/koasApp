package com.koasApp.controllers;

import com.koasApp.dto.PriceEntryRequestDto;
import com.koasApp.services.PriceEntryService;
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
    public ResponseEntity<?> create(@RequestBody PriceEntryRequestDto priceEntryRequestDto) {
        return new ResponseEntity<>(priceEntryService.save(priceEntryRequestDto), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<?> findAll() {
        return new ResponseEntity<>(priceEntryService.findAll(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        return new ResponseEntity<>(priceEntryService.findById(id), HttpStatus.OK);
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        return new ResponseEntity<>(priceEntryService.delete(id), HttpStatus.OK);
    }

}
