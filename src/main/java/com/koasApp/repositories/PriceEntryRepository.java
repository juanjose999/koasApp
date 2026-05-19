package com.koasApp.repositories;

import com.koasApp.model.PriceEntry;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PriceEntryRepository extends
        JpaRepository<PriceEntry, Long> {
}
