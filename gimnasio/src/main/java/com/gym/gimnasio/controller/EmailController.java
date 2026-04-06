package com.gym.gimnasio.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.gym.gimnasio.service.EmailService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@Tag(name = "Email", description = "Envío de correos electrónicos")
public class EmailController {

    @Autowired
    private EmailService emailService;

    @Operation(summary = "Enviar correo de prueba")
    @GetMapping("/email")
    public String enviarCorreo() {

        emailService.enviarCorreo(
            "hggggggggggggfd@gmail.com",
            "Prueba Gym",
            "Alondra"
        );

        return "Correo enviado";
    }
}