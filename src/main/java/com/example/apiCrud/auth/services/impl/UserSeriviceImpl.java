package com.example.apiCrud.auth.services.impl;

import com.example.apiCrud.auth.dtos.UserDto;
import com.example.apiCrud.auth.entities.User;
import com.example.apiCrud.auth.repositories.UsesRepo;
import com.example.apiCrud.auth.services.UserServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserSeriviceImpl implements UserServices {

    private final UsesRepo usesRepo;
    @Autowired private PasswordEncoder passwordEncoder;

    public UserSeriviceImpl(UsesRepo usesRepo) {
        this.usesRepo = usesRepo;
    }

    @Override
    public UserDto register(UserDto dto) {
        User user = new User();
        user.setUsername(dto.getUsername());
        // Aquí se encripta
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        user.setRole(dto.getRole());
        usesRepo.save(user);
        return dto;
    }

}
