package com.example.apiCrud.auth.services;

import com.example.apiCrud.auth.dtos.UserDto;
import com.example.apiCrud.auth.entities.User;
import com.example.apiCrud.auth.repositories.UsesRepo;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final UsesRepo usesRepo;

    public CustomUserDetailsService(UsesRepo usesRepo) {
        this.usesRepo = usesRepo;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        //1: Buscar username
        User user = usesRepo.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado"));

        return new org.springframework.security.core.userdetails.User(
                user.getUsername(),
                user.getPassword(),
                List.of(new SimpleGrantedAuthority(user.getRole()))
        );

    }


}
