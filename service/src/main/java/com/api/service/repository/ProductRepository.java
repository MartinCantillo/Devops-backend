package com.api.service.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.api.service.model.Product;

public interface ProductRepository extends JpaRepository<Product, Long>{

}
