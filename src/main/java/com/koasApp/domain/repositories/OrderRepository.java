package com.koasApp.domain.repositories;


import com.koasApp.domain.model.Orders;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends
        JpaRepository<Orders, Long> {
}
