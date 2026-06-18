package com.janampa.ms_auth.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserRequest {

    @NotBlank(message = "Se requiere un nombre de usuario")
    private String username;

    @NotBlank(message = "Se requiere una contraseña")
    private String password;

    @NotBlank(message = "Se requiere un rol")
    private String role;
}