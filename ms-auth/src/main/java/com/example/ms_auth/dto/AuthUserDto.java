package com.example.ms_auth.dto;


import com.example.ms_auth.entity.Rol;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AuthUserDto {

    private String userName;
    private String password;
    private Rol rol; // 👈 AQUÍ defines si es DUENO o TRABAJADOR
}
