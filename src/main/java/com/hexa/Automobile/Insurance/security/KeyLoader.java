package com.hexa.Automobile.Insurance.security;

import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Base64;

@Component
public class KeyLoader {

    private static final String SECRET = "q3A0H54hW2AHttCu83bXHXjpbL+w7T4s6PsW/nDIad4="; //Base64 key

    public SecretKey getSecretKey() {
        byte[] decodedKey = Base64.getDecoder().decode(SECRET);
        return Keys.hmacShaKeyFor(decodedKey);  // generates 256-bit key
    }
}
