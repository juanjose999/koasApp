package com.koasApp.application;

import com.koasApp.domain.model.Orders;
import com.koasApp.domain.repositories.OrderRepository;
import jakarta.persistence.criteria.Order;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class OrderService {

    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public Orders save(Orders order) {
        return orderRepository.save(order);
    }

    public List<Orders> findAll() {
        return orderRepository.findAll();
    }

    public Optional<Orders> findById(Long id) {
        return orderRepository.findById(id);
    }

    public Boolean delete(Long id) {
        Optional<Orders> order = orderRepository.findById(id);
        if(order.isPresent()) {
            orderRepository.delete(order.get());
            return true;
        }
        return false;
    }

}
