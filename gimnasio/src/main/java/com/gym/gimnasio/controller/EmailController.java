package com.gym.gimnasio.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.gym.gimnasio.service.EmailService;

@RestController
public class EmailController {

    @Autowired
    private EmailService emailService;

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