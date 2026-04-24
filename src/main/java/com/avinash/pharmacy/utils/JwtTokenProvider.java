package com.avinash.pharmacy.utils;

import com.avinash.pharmacy.security.EmployeeDetails;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.security.Key;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Date;
import java.util.List;

@Component
@RequiredArgsConstructor
public class JwtTokenProvider {

    private final JwtProperties jwtProperties;

    private SecretKey getSigningKey(){
        byte[] keyByteStream = Base64.getEncoder().encode(
                jwtProperties.getSecretKey().getBytes()
        );
        return Keys.hmacShaKeyFor(keyByteStream);
    }

    public String generateToken(EmployeeDetails details){
        return Jwts.builder()
                .subject(details.getEmployeeId().toString())
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + jwtProperties.getExpirationMs()))
                .claim("employeeName", details.getUsername())
                .claim("roles", details.getAuthorities()
                        .stream()
                        .map(GrantedAuthority::getAuthority).toList()
                )
                .signWith(getSigningKey())
                .compact();
    }

    public boolean validateToken(String token){
        try{
            Jwts.parser().verifyWith(getSigningKey()).build().parseSignedClaims(token);
            return true;
        }
        catch (Exception e){
            return false;
        }
    }

    public Long extractEmployeeIdFromToken(String token){
        Claims claims = Jwts.parser()
                .verifyWith(getSigningKey()).build()
                .parseSignedClaims(token)
                .getPayload();

        return Long.parseLong(claims.getSubject());
    }

    public String extractEmployeeNameFromToken(String token){
        Claims claims = Jwts.parser()
                .verifyWith(getSigningKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
        return claims.get("employeeName").toString();
    }

    public List<String> extractEmployeeRolesFromToken(String token){
        Claims claims = Jwts.parser()
                .verifyWith(getSigningKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
        return claims.get("roles", List.class);
    }
}
