package com.api.service.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.api.service.model.User;

public interface UserRepository extends JpaRepository<User, Long> {

}
