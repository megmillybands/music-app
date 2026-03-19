package com.example.music_app.dto;

import lombok.Data;

@Data
public class RegisterRequest {
    private String username;
    private String password;
}