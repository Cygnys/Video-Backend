package com.myapp.utils;

import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

@Component
public class JWTUtils {

    String SECRET = "oZ7h1WmS1+8tb9cFv3uYbBz7j2bH4dQKQx0bH8Q=";
    SecretKey Key = Keys.hmacShaKeyFor(SECRET.getBytes());

    public String genrateToken(String userName) {
        String compact = Jwts.builder()
                .setSubject(userName)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60 * 24))
                .signWith(Key, SignatureAlgorithm.HS256)
                .compact();

        return compact;
    }

    public Claims extractClaims(String token) {
        return Jwts.parser().setSigningKey(Key).build().parseClaimsJws(token).getBody();
    }

    public String extractUserName(String token) {
        return extractClaims(token).getSubject();
    }

    public boolean validationToken(String userName, UserDetails userDetails, String token) {

        return userName.equals(userDetails.getUsername()) && !isTokenExpire(token);

    }

    private boolean isTokenExpire(String token) {

        return extractClaims(token).getExpiration().before(new Date());
    }

}
