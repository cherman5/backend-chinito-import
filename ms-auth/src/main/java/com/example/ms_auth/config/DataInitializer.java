package com.example.ms_auth.config;

import com.example.ms_auth.entity.AuthUser;
import com.example.ms_auth.entity.Rol;
import com.example.ms_auth.repository.AuthUserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner init(AuthUserRepository repository, PasswordEncoder passwordEncoder) {
        return args -> {

            if (repository.findByUserName("admin").isEmpty()) {
                AuthUser user = new AuthUser();
                user.setUserName("admin");
                user.setPassword(passwordEncoder.encode("1234")); // 🔥 FIX
                user.setRol(Rol.DUENO);
                repository.save(user);
            }

            if (repository.findByUserName("empleado").isEmpty()) {
                AuthUser user = new AuthUser();
                user.setUserName("empleado");
                user.setPassword(passwordEncoder.encode("1234")); // 🔥 FIX
                user.setRol(Rol.TRABAJADOR);
                repository.save(user);
            }
        };
    }
}