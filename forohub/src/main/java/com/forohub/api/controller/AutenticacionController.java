package com.forohub.api.controller;

import com.forohub.api.dto.DatosAutenticacionUsuario;
import com.forohub.api.infra.security.TokenService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/login")
public class AutenticacionController {

    private final TokenService tokenService;

    public AutenticacionController(TokenService tokenService) {
        this.tokenService = tokenService;
    }

    @PostMapping
    public String login(@RequestBody DatosAutenticacionUsuario datos){

        // aquí normalmente validarías usuario y password

        return tokenService.generarToken(datos.username());
    }
}
