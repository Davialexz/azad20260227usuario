package com.azad.azad20260227usuario.controller;

import com.azad.azad20260227usuario.dto.LoginRequest;
import com.azad.azad20260227usuario.dto.LoginResponse;
import com.azad.azad20260227usuario.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final UserDetailsService userDetailsService;
    private final JwtService jwtService;

    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest request) {

        // 1️⃣ Autenticar usuario
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()
                )
        );

        // 2️⃣ Cargar detalles del usuario
        UserDetails userDetails =
                userDetailsService.loadUserByUsername(request.getUsername());

        // 3️⃣ Generar token
        String token = jwtService.generateToken(userDetails);

        return new LoginResponse(token);
    }
}