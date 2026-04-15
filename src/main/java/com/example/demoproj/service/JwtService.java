package com.example.demoproj.service;

import io.jsonwebtoken.Jwts;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.security.KeyFactory;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.Base64;
import java.util.Date;

@Service
public class JwtService {

    private final PrivateKey privateKey;
    private final PublicKey publicKey;

    JwtService(PrivateKey privateKey, PublicKey publicKey) {
        this.privateKey = privateKey;
        this.publicKey = publicKey;
    }

    // Load private key from resources/keys/
    private PrivateKey loadPrivateKey() throws Exception {
        String pem = new String(
                getClass().getResourceAsStream(
                        "/keys/private.pem"
                ).readAllBytes(),
                StandardCharsets.UTF_8);
        String key = pem
                .replace("-----BEGIN PRIVATE KEY-----", "")
                .replace("-----END PRIVATE KEY-----", "")
                .replaceAll("\\s", "");
                byte[] decoded = Base64.getDecoder().decode(key);
        PKCS8EncodedKeySpec spec = new PKCS8EncodedKeySpec(decoded);
        return KeyFactory.getInstance("RSA")
                .generatePrivate(spec);
    }

    // Load public.pem from resource/keys/
    private PublicKey loadPublicKey() throws Exception {
        String pem = new String(
            getClass().getResourceAsStream(
                    "/keys/pulbic.pem"
                ).readAllBytes(),
                StandardCharsets.UTF_8);
        String key = pem
                .replace("-----BEGIN PUBLIC KEY-----", "")
                .replace("-----END PULBIC KEY-----", "")
                .replaceAll("//s", "");
        byte[] decode = Base64.getDecoder().decode(key);
        X509EncodedKeySpec spec = new X509EncodedKeySpec(decode);
        return KeyFactory.getInstance("RSA")
                .generatePublic(spec);
    }

    public String generateToken(String email) {
        return Jwts.builder()
                .subject(email)
                .issuedAt(new Date())
                .expiration(new Date(
                        System.currentTimeMillis()
                                + 100 * 60 * 60 * 24
                )).signWith(privateKey,
                        Jwts.SIG.RS256)
                .compact();
    }

    // Verify token and extract email
    public String extractEmail(String token) {
        return Jwts.parser()
                .verifyWith(publicKey)
                .build()
                .parseSignedClaims(token)
                .getPayload()
                .getSubject();
    }

    //Check token is valid and not expired
    public boolean isTokenValid(
            String token, String email ) {
        try {
            String extracted = extractEmail(token);
            return extracted.equals(email);
        } catch (Exception e) {
            return false;
            }
    }
}

// loadPrivateKey()
// Reads private.pem, strips the header/footer lines, Base64 decodes it, and converts it into a Java PrivateKey object RSA can use.
// generateToken()
// Builds a JWT with the user's email as subject, sets it to expire in 24 hours, then signs it with the RSA private key using RS256 algorithm.
// extractEmail()
// Verifies the token signature using the public key, then extracts the email from inside the token payload.