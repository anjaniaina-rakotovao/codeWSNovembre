package com.students.note.security;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;

@Component
public class JwtUtil {
    private static final Logger logger = LoggerFactory.getLogger(JwtUtil.class);
    
    // Clé secrète fixe de 64 caractères pour HS512
    private static final String SECRET_STRING = "MaCleSecreteSuperLonguePourHS512AlgorithmQuiDoitEtreTresLongue1234567890!!";
    private static final long EXPIRATION_TIME = 86400000; // 24h
    
    private final SecretKey secretKey;

    public JwtUtil() {
        // Créer une clé HS512 robuste
        this.secretKey = Keys.hmacShaKeyFor(SECRET_STRING.getBytes());
        logger.info("JwtUtil initialisé avec une clé HS512");
    }

    public String generateToken(String username) {
        try {
            return Jwts.builder()
                    .setSubject(username)
                    .setIssuedAt(new Date())
                    .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
                    .signWith(secretKey, SignatureAlgorithm.HS512) // Utiliser HS512
                    .compact();
        } catch (Exception e) {
            logger.error("Erreur lors de la génération du token: {}", e.getMessage());
            throw new RuntimeException("Erreur génération token", e);
        }
    }

    public String extractUsername(String token) {
        try {
            return Jwts.parserBuilder()
                    .setSigningKey(secretKey)
                    .build()
                    .parseClaimsJws(token)
                    .getBody()
                    .getSubject();
        } catch (ExpiredJwtException e) {
            logger.warn("Token expiré: {}", e.getMessage());
            return null;
        } catch (MalformedJwtException e) {
            logger.error("Token malformé: {}", e.getMessage());
            return null;
        } catch (SecurityException e) {
            logger.error("Erreur de signature: {}", e.getMessage());
            return null;
        } catch (JwtException e) {
            logger.error("Erreur JWT: {}", e.getMessage());
            return null;
        }
    }

    public boolean validateToken(String token) {
        try {
            Jwts.parserBuilder()
                    .setSigningKey(secretKey)
                    .build()
                    .parseClaimsJws(token);
            logger.info("Token validé avec succès");
            return true;
        } catch (ExpiredJwtException e) {
            logger.warn("Token expiré: {}", e.getMessage());
            return false;
        } catch (MalformedJwtException e) {
            logger.error("Token malformé: {}", e.getMessage());
            return false;
        } catch (SecurityException e) {
            logger.error("Signature invalide: {}", e.getMessage());
            return false;
        } catch (JwtException e) {
            logger.error("Token invalide: {}", e.getMessage());
            return false;
        }
    }
    
    // Méthode pour debug
    public void debugToken(String token) {
        try {
            Claims claims = Jwts.parserBuilder()
                    .setSigningKey(secretKey)
                    .build()
                    .parseClaimsJws(token)
                    .getBody();
            
            logger.info("Token debug - Username: {}, Issued: {}, Expires: {}", 
                claims.getSubject(), claims.getIssuedAt(), claims.getExpiration());
        } catch (Exception e) {
            logger.error("Debug token failed: {}", e.getMessage());
        }
    }
}