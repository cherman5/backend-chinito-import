package com.example.ms_auth.security;

import com.example.ms_auth.entity.AuthUser;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.stereotype.Component;

import java.util.Date;

@Component
public class JwtProvider {

    private final String SECRET = "secret-key";

    public String generateToken(AuthUser user) {
        return Jwts.builder()
                .setSubject(user.getUserName())
                .claim("rol", user.getRol().name())
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 86400000))
                .signWith(SignatureAlgorithm.HS512, SECRET)
                .compact();
    }
}