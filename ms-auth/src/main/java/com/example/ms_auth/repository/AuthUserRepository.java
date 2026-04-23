package com.example.ms_auth.repository;

import com.example.ms_auth.entity.AuthUser;
import com.example.ms_auth.entity.Rol;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface AuthUserRepository extends JpaRepository<AuthUser, Long> {

    Optional<AuthUser> findByUserName(String userName);

    List<AuthUser> findByRol(Rol rol);
}