package com.api.service.controller;


import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.api.service.model.Order;
import com.api.service.model.User;
import com.api.service.repository.OrderRepository;
import com.api.service.repository.UserRepository;


@RestController
@RequestMapping("/orders")
public class OrderController {


    private final OrderRepository orderRepo;
    private final UserRepository userRepo;

    public OrderController(OrderRepository orderRepo, UserRepository userRepo) {
        this.orderRepo = orderRepo;
        this.userRepo = userRepo;
    }

    @PostMapping("/{userId}")
    public Order createOrder(@PathVariable Long userId) {
        User user = userRepo.findById(userId).orElseThrow();
        Order order = new Order();
        order.setUser(user);
        return orderRepo.save(order);
    }
}
