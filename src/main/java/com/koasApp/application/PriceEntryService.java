package com.koasApp.application;

import com.koasApp.domain.model.PriceEntry;
import com.koasApp.domain.repositories.PriceEntryRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PriceEntryService {

    private final PriceEntryRepository priceEntryRepository;

    public PriceEntryService(PriceEntryRepository priceEntryRepository) {
        this.priceEntryRepository = priceEntryRepository;
    }

    public PriceEntry save(PriceEntry priceEntry) {
        return priceEntryRepository.save(priceEntry);
    }

    public List<PriceEntry> findAll() {
        return priceEntryRepository.findAll();
    }

    public Optional<PriceEntry> findById(Long id) {
        return priceEntryRepository.findById(id);
    }

    public PriceEntry update(PriceEntry priceEntry, Long id) {
        Optional<PriceEntry> priceEntryOptional = priceEntryRepository.findById(id);
        if(priceEntryOptional.isEmpty()) {
            return null;
        }
        priceEntryOptional.get().setPrice(priceEntry.getPrice());

        return priceEntryRepository.save(priceEntryOptional.get());
    }


    public Boolean delete(Long id) {
        Optional<PriceEntry> priceEntryOptional = priceEntryRepository.findById(id);
        if(priceEntryOptional.isEmpty()) {
            return false;
        }
        priceEntryRepository.delete(priceEntryOptional.get());
        return true;
    }


}
