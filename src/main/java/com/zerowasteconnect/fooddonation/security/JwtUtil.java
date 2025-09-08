package com.zerowasteconnect.fooddonation.security;

import com.zerowasteconnect.fooddonation.model.Role;
import com.zerowasteconnect.fooddonation.model.Users;
import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;
import jakarta.servlet.http.HttpServletRequest;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;

@Component
public class JwtUtil {

    private final String SECRET = System.getenv("JWT_SECRET") != null ?
            System.getenv("JWT_SECRET") : "MySuperSecretKeyForJwt1234567890MySuperSecretKey!";

    private final long EXPIRATION = 1000 * 60 * 60; // 1 hour
    private final Key key = Keys.hmacShaKeyFor(SECRET.getBytes(StandardCharsets.UTF_8));

    // Generate JWT token
    public String generateToken(String email, Role role) {
        String token = Jwts.builder()
                .setSubject(email)
                .claim("role", "ROLE_" + role.name())
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION))
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();
        System.out.println("[DEBUG] Generated Token: " + token);
        return token;
    }

    // Extract email (subject)
    public String extractEmail(String token) {
        System.out.println("[DEBUG] Extracting email from Token: " + token);
        try {
            String email = extractAllClaims(token).getSubject();
            System.out.println("[DEBUG] Extracted email: " + email);
            return email;
        } catch (JwtException e) {
            System.out.println("[DEBUG] Failed to extract email: " + e.getMessage());
            return null;
        }
    }

    // Extract role claim
    public String extractRole(String token) {
        System.out.println("[DEBUG] Extracting role from Token: " + token);
        try {
            String role = extractAllClaims(token).get("role", String.class);
            System.out.println("[DEBUG] Extracted role: " + role);
            return role;
        } catch (JwtException e) {
            System.out.println("[DEBUG] Failed to extract role: " + e.getMessage());
            return null;
        }
    }

    // Validate token
    public boolean validateToken(String token, Users user) {
        System.out.println("[DEBUG] Validating Token: " + token);
        String email = extractEmail(token);
        boolean valid = email != null && email.equals(user.getEmail()) && !isTokenExpired(token);
        System.out.println("[DEBUG] Token valid: " + valid);
        return valid;
    }

    // Check if token expired
    private boolean isTokenExpired(String token) {
        try {
            boolean expired = extractAllClaims(token).getExpiration().before(new Date());
            System.out.println("[DEBUG] Token expired: " + expired);
            return expired;
        } catch (JwtException e) {
            System.out.println("[DEBUG] Token expired check failed: " + e.getMessage());
            return true;
        }
    }

    // Parse claims
    private Claims extractAllClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    // Resolve token from Authorization header
    public String resolveToken(HttpServletRequest request) {
        String bearerToken = request.getHeader("Authorization");
        System.out.println("[DEBUG] Authorization Header: " + bearerToken);
        if (bearerToken != null && bearerToken.startsWith("Bearer ")) {
            String token = bearerToken.substring(7);
            System.out.println("[DEBUG] Resolved Token: " + token);
            return token;
        }
        return null;
    }
}
