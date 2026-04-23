package com.example.ms_auth.controller;

import com.example.ms_auth.dto.AuthLoginDto;
import com.example.ms_auth.dto.AuthUserDto;
import com.example.ms_auth.entity.AuthUser;
import com.example.ms_auth.entity.Rol;
import com.example.ms_auth.security.JwtProvider;
import com.example.ms_auth.service.AuthUserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthUserController {

    private final AuthUserService service;
    private final JwtProvider jwtProvider;

    // 🔐 LOGIN
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody AuthLoginDto dto) {

        AuthUser user = service.findByUserName(dto.getUserName());

        if (user == null) {
            return ResponseEntity.status(401).body("Usuario no existe");
        }

        if (!service.checkPassword(dto.getPassword(), user.getPassword())) {
            return ResponseEntity.status(401).body("Password incorrecto");
        }

        String token = jwtProvider.generateToken(user);

        return ResponseEntity.ok(Map.of("token", token));
    }

    // ✅ Crear usuario
    @PostMapping("/create")
    public ResponseEntity<AuthUser> create(@RequestBody AuthUserDto dto) {
        return ResponseEntity.ok(service.save(dto));
    }

    // ✅ Todos
    @GetMapping("/all")
    public ResponseEntity<List<AuthUser>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    // ✅ Dueños
    @GetMapping("/duenos")
    public ResponseEntity<List<AuthUser>> getDuenos() {
        return ResponseEntity.ok(service.getByRol(Rol.DUENO));
    }

    // ✅ Trabajadores
    @GetMapping("/trabajadores")
    public ResponseEntity<List<AuthUser>> getTrabajadores() {
        return ResponseEntity.ok(service.getByRol(Rol.TRABAJADOR));
    }
}