package com.surya.usermanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.surya.usermanagement.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
}