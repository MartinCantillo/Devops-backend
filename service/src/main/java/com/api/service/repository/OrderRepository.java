package com.api.service.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.api.service.model.Order;

public interface OrderRepository  extends JpaRepository<Order, Long> {

}
