package com.example.apiCrud.auth.services;

import com.example.apiCrud.auth.dtos.UserDto;

public interface UserServices {
    UserDto register(UserDto dto);
}
