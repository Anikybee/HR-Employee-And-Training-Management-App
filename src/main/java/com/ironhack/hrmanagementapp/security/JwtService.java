package com.ironhack.hrmanagementapp.security;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.interfaces.DecodedJWT;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

/**
 * Creates and verifies JWT tokens. Before, both security filters had the
 * secret "secret" hard-coded; now there is one place for token logic and the
 * secret comes from configuration (the JWT_SECRET environment variable).
 */
@Service
public class JwtService {

    private final Algorithm algorithm;
    private final long expirationMillis;

    public JwtService(@Value("${jwt.secret}") String secret,
                      @Value("${jwt.expiration-minutes}") long expirationMinutes) {
        this.algorithm = Algorithm.HMAC256(secret);
        this.expirationMillis = expirationMinutes * 60 * 1000;
    }

    public String createToken(String username, List<String> roles, String issuer) {
        return JWT.create()
                .withSubject(username)
                .withIssuer(issuer)
                .withExpiresAt(new Date(System.currentTimeMillis() + expirationMillis))
                .withClaim("roles", roles)
                .sign(algorithm);
    }

    /** Throws a JWTVerificationException if the token is invalid or expired. */
    public DecodedJWT verify(String token) {
        return JWT.require(algorithm).build().verify(token);
    }
}
