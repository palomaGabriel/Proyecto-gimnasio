package com.gym.gimnasio.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.thymeleaf.context.Context;
import org.thymeleaf.spring6.SpringTemplateEngine;

import jakarta.mail.internet.MimeMessage;

@Service
public class EmailServiceImpl implements EmailService {

    @Autowired
    private JavaMailSender mailSender;

    @Autowired
    private SpringTemplateEngine templateEngine;

    @Override
    public void enviarCorreo(String para, String asunto, String nombre) {

        try {
            MimeMessage mensaje = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(mensaje, true);

            // 🔹 Variables que se mandan al HTML
            Context context = new Context();
            context.setVariable("nombre", nombre);

            // 🔹 Procesar plantilla HTML
            String contenidoHtml = templateEngine.process("correo", context);

            helper.setTo(para);
            helper.setSubject(asunto);
            helper.setText(contenidoHtml, true); // true = HTML

            mailSender.send(mensaje);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}