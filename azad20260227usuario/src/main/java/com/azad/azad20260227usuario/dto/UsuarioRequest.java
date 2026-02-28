package com.azad.azad20260227usuario.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class UsuarioRequest {

    @NotBlank
    private String username;

    @NotBlank
    private String password;

    @NotBlank
    private String rol;
}