package com.koasApp.domain.repositories;

import com.koasApp.domain.model.PriceEntry;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PriceEntryRepository extends
        JpaRepository<PriceEntry, Long> {
}
