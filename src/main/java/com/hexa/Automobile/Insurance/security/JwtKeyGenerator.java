package com.hexa.Automobile.Insurance.security;

import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

import javax.crypto.SecretKey;
import java.util.Base64;

public class JwtKeyGenerator {
    public static void main(String[] args) {
        // key for HS256
        SecretKey key = Keys.secretKeyFor(SignatureAlgorithm.HS256);

        // encode to Base64
        String base64Key = Base64.getEncoder().encodeToString(key.getEncoded());

        System.out.println("Your JWT secret key (copy this!):");
        System.out.println(base64Key);
    }
}
