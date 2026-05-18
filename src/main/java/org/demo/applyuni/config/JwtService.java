package org.demo.applyuni.config;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.*;
import org.springframework.stereotype.Service;

import java.security.Key;
import java.util.Date;

@Service
public class JwtService {
    private final String SECRET = "твой_секретный_ключ_минимум_32_символа";

    // Генерируем токен, внутрь зашиваем email и роль
    public String generateToken(String email, String role) {
        return Jwts.builder()
                .setSubject(email)
                .claim("role", role)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 86400000)) // 24 часа
                .signWith(getKey())
                .compact();
    }

    // Достаём email из токена
    public String extractEmail(String token) {
        return getClaims(token).getSubject();
    }

    // Достаём роль из токена
    public String extractRole(String token) {
        return getClaims(token).get("role", String.class);
    }

    // Проверяем что токен не просрочен
    public boolean isTokenValid(String token) {
        return getClaims(token).getExpiration().after(new Date());
    }

    private Claims getClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(getKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    private Key getKey() {
        return Keys.hmacShaKeyFor(SECRET.getBytes());
    }
}
