package com.koasApp.domain.repositories;

import com.koasApp.domain.model.Items;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ItemRepository
        extends JpaRepository<Items, Long> {
}
