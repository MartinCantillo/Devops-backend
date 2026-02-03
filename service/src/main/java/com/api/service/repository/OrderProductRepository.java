package com.api.service.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.api.service.model.OrderProduct;

public interface OrderProductRepository extends JpaRepository<OrderProduct, Long> {

}
