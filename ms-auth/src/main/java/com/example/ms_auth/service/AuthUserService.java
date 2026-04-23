package com.example.ms_auth.service;

import com.example.ms_auth.dto.AuthUserDto;
import com.example.ms_auth.entity.AuthUser;
import com.example.ms_auth.entity.Rol;

import java.util.List;

public interface AuthUserService {

    AuthUser save(AuthUserDto dto);

    List<AuthUser> getAll();

    List<AuthUser> getByRol(Rol rol);

    AuthUser findByUserName(String userName);

    boolean checkPassword(String raw, String encoded);
}