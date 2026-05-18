package com.koasApp.domain.repositories;

import com.koasApp.domain.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.yaml.snakeyaml.events.Event;

public interface ProductRepository extends
        JpaRepository<Product, Long> {

}
