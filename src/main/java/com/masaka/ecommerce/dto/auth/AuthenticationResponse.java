package com.masaka.ecommerce.dto.auth;

import com.masaka.ecommerce.dto.user.UserResponse;
import lombok.Data;

@Data
public class AuthenticationResponse {
    private UserResponse user;
    private String token;
}
