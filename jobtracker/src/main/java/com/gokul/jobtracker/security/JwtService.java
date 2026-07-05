package com.gokul.jobtracker.security;

import javax.crypto.SecretKey;
import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

import java.util.HashMap;
import java.util.Map;

import io.jsonwebtoken.SignatureAlgorithm;

import io.jsonwebtoken.Claims;
import org.springframework.security.core.userdetails.UserDetails;


@Service
public class JwtService {

    

    private static final String SECRET_KEY =
            "mysecretkeymysecretkeymysecretkey123456";

    private SecretKey getSignKey() {
        return Keys.hmacShaKeyFor(SECRET_KEY.getBytes());
    }

    public String generateToken(String username) {

    Map<String, Object> claims = new HashMap<>();

    return Jwts.builder()
            .claims(claims)
            .subject(username)
            .issuedAt(new Date(System.currentTimeMillis()))
            .expiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60))
            .signWith(getSignKey(), SignatureAlgorithm.HS256)
            .compact();
}
public String extractUsername(String token) {

    return extractAllClaims(token).getSubject();

}

private Claims extractAllClaims(String token) {

    return Jwts.parser()
            .verifyWith(getSignKey())
            .build()
            .parseSignedClaims(token)
            .getPayload();

}

public boolean validateToken(String token, UserDetails userDetails) {

    final String username = extractUsername(token);

    return username.equals(userDetails.getUsername());

}
}