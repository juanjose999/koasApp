package com.koasApp.repositories;

import com.koasApp.model.PriceBooks;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PriceBookRepository extends
        JpaRepository<PriceBooks, Long> {

}
