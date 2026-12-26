package com.apptivedev.sns.global.jwt;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

@Component
public class JwtProvider {
    private final SecretKey key;
    private final long accessTokenExpirationMs;

    public JwtProvider(
            @Value("${jwt.secret}") String secret,
            @Value("${jwt.access-token-expiration-ms}") long accessTokenExpirationMs) {
        this.key = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
        this.accessTokenExpirationMs = accessTokenExpirationMs;
    }

    public String createAccessToken(Long userId){
        Date now = new Date();
        Date expiry = new Date(
                now.getTime() + accessTokenExpirationMs);


        return Jwts.builder()
                .subject(String.valueOf(userId)) //subject는 String으로만 값을 받음.
                .issuedAt(now)
                .expiration(expiry)
                .signWith(key) // this 사용 안해도 되나?
                .compact();
    }
}
