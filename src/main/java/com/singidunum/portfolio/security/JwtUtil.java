package com.singidunum.portfolio.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

@Component
public class JwtUtil {

    private final String TAJNA = "OvoJeMojaUltraSigurnaTajnaZaIspitIzInternetSoftverskihArhitektura2026";
    private final SecretKey KLJUC = Keys.hmacShaKeyFor(TAJNA.getBytes(StandardCharsets.UTF_8));
    private final long TRAJANJE_TOKENA = 86400000;
    private final long TRAJANJE_REFRESH_TOKENA = 604800000;

    public String generisiToken(Long id, String email, String rola) {
        java.util.Map<String, Object> claims = new java.util.HashMap<>();
        claims.put("id", id);
        claims.put("rola", rola);

        return Jwts.builder()
                .claims(claims)
                .subject(email)
                .issuedAt(new Date(System.currentTimeMillis()))
                .expiration(new Date(System.currentTimeMillis() + TRAJANJE_TOKENA))
                .signWith(KLJUC)
                .compact();
    }

    public String generisiRefreshToken(Long id, String email) {
        java.util.Map<String, Object> claims = new java.util.HashMap<>();
        claims.put("id", id);
        claims.put("tip", "refresh");

        return Jwts.builder()
                .claims(claims)
                .subject(email)
                .issuedAt(new Date(System.currentTimeMillis()))
                .expiration(new Date(System.currentTimeMillis() + TRAJANJE_REFRESH_TOKENA))
                .signWith(KLJUC)
                .compact();
    }

    public String izvuciEmail(String token) {
        return dobijSvePodatke(token).getSubject();
    }

    public String izvuciRolu(String token) {
        return dobijSvePodatke(token).get("rola", String.class);
    }

    public boolean jeLiTokenIstekao(String token) {
        try {
            return dobijSvePodatke(token).getExpiration().before(new Date());
        } catch (Exception e) {
            return true;
        }
    }

    public boolean daLiJeTokenIstekao(String token) {
        return jeLiTokenIstekao(token);
    }

    private Claims dobijSvePodatke(String token) {
        return Jwts.parser()
                .verifyWith(KLJUC)
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }
}