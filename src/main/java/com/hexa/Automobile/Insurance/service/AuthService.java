package com.hexa.Automobile.Insurance.service;

import com.hexa.Automobile.Insurance.entity.User;
import com.hexa.Automobile.Insurance.repository.UserRepository;
import com.hexa.Automobile.Insurance.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public User register(String name, String email, String rawPassword, String phone, String role)
    {
        String encodedPassword = passwordEncoder.encode(rawPassword);

        // keeping ROLE_USER as a default thing
        String finalRole = (role == null || role.isEmpty()) ? "ROLE_USER" : role;

        User user = User.builder()
                .name(name)
                .email(email)
                .password(encodedPassword)
                .phone(phone)
                .role(finalRole)
                .build();

        return userRepository.save(user);
    }

    // 🔑 Login
    public String login(String email, String rawPassword) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!passwordEncoder.matches(rawPassword, user.getPassword())) {
            throw new RuntimeException("Invalid password");
        }

        return jwtUtil.generateToken(user.getEmail(), user.getRole());
    }
}
