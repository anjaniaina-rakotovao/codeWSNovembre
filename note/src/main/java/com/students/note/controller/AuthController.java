package com.students.note.controller;

import com.students.note.dto.ResponseWrapper;
import com.students.note.security.JwtUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private static final Logger logger = LoggerFactory.getLogger(AuthController.class);

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/login")
    public ResponseEntity<ResponseWrapper<Map<String, String>>> login(@RequestBody LoginRequest loginRequest) {
        try {
            logger.info("Tentative de login pour: {}", loginRequest.getUsername());
            
            // Authentifier l'utilisateur
            Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                    loginRequest.getUsername(), 
                    loginRequest.getPassword()
                )
            );

            // Générer le token JWT
            String token = jwtUtil.generateToken(loginRequest.getUsername());
            logger.info("Token généré avec succès pour: {}", loginRequest.getUsername());
            logger.debug("Token: {}", token);

            // Retourner la réponse
            return ResponseEntity.ok(ResponseWrapper.success(
                Map.of(
                    "token", token, 
                    "username", loginRequest.getUsername(),
                    "type", "Bearer"
                )
            ));

        } catch (Exception e) {
            logger.error("Échec login pour {}: {}", loginRequest.getUsername(), e.getMessage());
            return ResponseEntity.badRequest()
                    .body(ResponseWrapper.error("Identifiants invalides", "AUTH_ERROR"));
        }
    }

    @PostMapping("/validate")
    public ResponseEntity<ResponseWrapper<Map<String, Object>>> validateToken(@RequestHeader("Authorization") String authHeader) {
        try {
            if (authHeader != null && authHeader.startsWith("Bearer ")) {
                String token = authHeader.substring(7);
                String username = jwtUtil.extractUsername(token);
                boolean isValid = jwtUtil.validateToken(token);
                
                Map<String, Object> result = Map.of(
                    "valid", isValid,
                    "username", username,
                    "tokenLength", token.length()
                );
                
                return ResponseEntity.ok(ResponseWrapper.success(result));
            } else {
                return ResponseEntity.badRequest()
                        .body(ResponseWrapper.error("Header Authorization manquant", "MISSING_HEADER"));
            }
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(ResponseWrapper.error("Erreur validation: " + e.getMessage(), "VALIDATION_ERROR"));
        }
    }

    public static class LoginRequest {
        private String username;
        private String password;

        public String getUsername() { return username; }
        public void setUsername(String username) { this.username = username; }
        public String getPassword() { return password; }
        public void setPassword(String password) { this.password = password; }
    }
}