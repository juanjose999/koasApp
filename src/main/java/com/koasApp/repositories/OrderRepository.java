package com.koasApp.repositories;


import com.koasApp.model.Orders;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends
        JpaRepository<Orders, Long> {
}
