package com.koasApp.services;

import com.koasApp.model.PriceBooks;
import com.koasApp.repositories.PriceBookRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PriceBookService {

    private final PriceBookRepository priceBookRepository;

    public PriceBookService(PriceBookRepository priceBookRepository) {
        this.priceBookRepository = priceBookRepository;
    }

    public PriceBooks savePriceBook(PriceBooks priceBook) {
        return priceBookRepository.save(priceBook);
    }

    public Optional<PriceBooks> findPriceBookById(Long id) {
        return priceBookRepository.findById(id);
    }

    public List<PriceBooks> findAllPriceBooks() {
        return priceBookRepository.findAll();
    }

    public PriceBooks updatePriceBook(PriceBooks priceBook, Long id) {
        Optional<PriceBooks> priceBookOptional = priceBookRepository.findById(id);
        if(priceBookOptional.isEmpty()){
            return null;
        }
        priceBookOptional.get().setName(priceBook.getName());

        return priceBookRepository.save(priceBookOptional.get());
    }

    public Boolean deletePriceBook(Long id) {
        Optional<PriceBooks> priceBookOptional = priceBookRepository.findById(id);
        if(priceBookOptional.isEmpty()){
            return false;
        }
        priceBookRepository.delete(priceBookOptional.get());
        return true;
    }


}
