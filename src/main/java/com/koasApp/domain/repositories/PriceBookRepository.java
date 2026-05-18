package com.koasApp.domain.repositories;

import com.koasApp.domain.model.PriceBooks;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PriceBookRepository extends
        JpaRepository<PriceBooks, Long> {

}
