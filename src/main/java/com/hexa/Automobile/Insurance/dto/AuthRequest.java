package com.hexa.Automobile.Insurance.dto;

import lombok.Data;

@Data
public class AuthRequest {
    private String name;
    private String email;
    private String password;
    private String phone;
    private String role;
}
