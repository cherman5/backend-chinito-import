package com.example.ms_auth.service.impl;

import com.example.ms_auth.dto.AuthUserDto;
import com.example.ms_auth.entity.AuthUser;
import com.example.ms_auth.entity.Rol;
import com.example.ms_auth.repository.AuthUserRepository;
import com.example.ms_auth.service.AuthUserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AuthUserServiceImpl implements AuthUserService {

    private final AuthUserRepository repository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public AuthUser save(AuthUserDto dto) {
        AuthUser user = new AuthUser();
        user.setUserName(dto.getUserName());
        user.setPassword(passwordEncoder.encode(dto.getPassword())); // 🔥
        user.setRol(dto.getRol());

        return repository.save(user);
    }

    @Override
    public List<AuthUser> getAll() {
        return repository.findAll();
    }

    @Override
    public List<AuthUser> getByRol(Rol rol) {
        return repository.findByRol(rol);
    }

    @Override
    public AuthUser findByUserName(String userName) {
        return repository.findByUserName(userName).orElse(null);
    }

    @Override
    public boolean checkPassword(String raw, String encoded) {
        return passwordEncoder.matches(raw, encoded);
    }
}