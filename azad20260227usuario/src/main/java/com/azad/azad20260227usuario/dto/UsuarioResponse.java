package com.azad.azad20260227usuario.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UsuarioResponse {

    private Long id;
    private String username;
    private String rol;
}