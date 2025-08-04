package com.example.apiCrud.auth.repositories;

import com.example.apiCrud.auth.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UsesRepo extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String userName);
}
