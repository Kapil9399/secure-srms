package com.student.secure_srms.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;

@Component
public class JwtUtil {

    @Value("${jwt.secret}")
    private String secret;

    @Value("${jwt.expiration}")
    private Long expiration;



    private Key getSigninKey(){
        return Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
    }

    public String generateToken(String username,String role)
    {
        return Jwts.builder()
                .signWith(getSigninKey(), SignatureAlgorithm.HS256)
                .setSubject(username)
                .claim("role", role)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis()+expiration))
                .compact();


    }

    public String extractUsername(String token)
    {
        return extractClaims(token).getSubject();
    }

    public String extractRole(String token)
    {
        return extractClaims(token).get("role",String.class);
    }

    public boolean validateToken(String token)
    {
        return !isTokenExpired(token);
    }

    public boolean isTokenExpired(String token ) throws  ExpiredJwtException
    {
        return extractClaims(token).getExpiration().before(new Date());
    }

    private Claims extractClaims(String token)
    {
        return Jwts.parserBuilder()
                .setSigningKey(getSigninKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
    }


}

