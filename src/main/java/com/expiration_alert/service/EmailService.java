package com.expiration_alert.service;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmailService {

    private final JavaMailSender mailSender;
    @Value("${spring.mail.username}")
    private String senderEmail;


    public void sendExpiryNotification(String sendTo, String subject, String body){
        SimpleMailMessage message=new SimpleMailMessage();

        message.setTo(sendTo);
        message.setSubject(subject);
        message.setText(body);

        mailSender.send(message);

    }
}
