package com.hotelbooking.userservice.user.dto;

import lombok.Data;

@Data
public class LoginRequest {

    private String username;
    private String password;
}
