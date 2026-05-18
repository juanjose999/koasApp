package com.koasApp.application;

import com.koasApp.domain.model.PriceBooks;
import com.koasApp.domain.repositories.PriceBookRepository;
import com.koasApp.domain.repositories.PriceEntryRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class PriceBookService {

    private final PriceEntryRepository priceEntryRepository;
    private final PriceBookRepository priceBookRepository;

    public PriceBookService(PriceEntryRepository priceEntryRepository, PriceBookRepository priceBookRepository) {
        this.priceEntryRepository = priceEntryRepository;
        this.priceBookRepository = priceBookRepository;
    }

    public PriceBooks savePriceBook(PriceBooks priceBook) {
        return priceBookRepository.save(priceBook);
    }

    public Optional<PriceBooks> findPriceBookById(Long id) {
        return priceBookRepository.findById(id);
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
