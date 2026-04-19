package com.library.security;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.security.Key;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class JwtService {

    // 🔐 Move secret & expiration to properties
    @Value("${jwt.secret}")
    private String secret;

    @Value("${jwt.expiration}") // in milliseconds (e.g. 3600000 = 1 hour)
    private long jwtExpiration;

    // 🔐 Generate Token
    public String generateToken(UserDetails userDetails) {

        Map<String, Object> claims = new HashMap<>();

        // ✅ Store roles as String list
        claims.put("roles",
                userDetails.getAuthorities().stream()
                        .map(auth -> auth.getAuthority())
                        .collect(Collectors.toList())
        );

        return buildToken(claims, userDetails.getUsername());
    }

    // 🔧 Token Builder (Reusable)
    private String buildToken(Map<String, Object> claims, String username) {

        return Jwts.builder()
                .setClaims(claims)
                .setSubject(username)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + jwtExpiration))
                .signWith(getSigningKey(), SignatureAlgorithm.HS256)
                .compact();
    }

    // 🔑 Signing Key
    private Key getSigningKey() {
        return Keys.hmacShaKeyFor(secret.getBytes());
    }

    // 📦 Extract all claims (central method)
    private Claims extractAllClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(getSigningKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    // 👤 Extract Username
    public String extractUsername(String token) {
        return extractAllClaims(token).getSubject();
    }

    // ⏳ Extract Expiration
    public Date extractExpiration(String token) {
        return extractAllClaims(token).getExpiration();
    }

    // 🔐 Extract Roles (VERY USEFUL)
    public List<String> extractRoles(String token) {
        return extractAllClaims(token).get("roles", List.class);
    }

    // ❌ Check Expired
    private boolean isTokenExpired(String token) {
        return extractExpiration(token).before(new Date());
    }

    // ✅ Validate Token
    public boolean validateToken(String token, UserDetails userDetails) {
        final String username = extractUsername(token);
        return username.equals(userDetails.getUsername()) && !isTokenExpired(token);
    }
}