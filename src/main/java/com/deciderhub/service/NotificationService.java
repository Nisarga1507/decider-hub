package com.deciderhub.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {
    private final JavaMailSender mailSender;

    @Value("${app.admin.email}")
    private String adminEmail;

    public NotificationService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    @Async
    public void notifyAdmin(String userName, String userEmail, String postTitle, String actionDetail) {
        try {
            SimpleMailMessage msg = new SimpleMailMessage();
            msg.setTo(adminEmail);
            msg.setSubject("[Decider Hub] Interaction from " + userName + " on " + postTitle);
            msg.setText("User Name: " + userName + "\n"
                    + "User Email: " + userEmail + "\n"
                    + "Post: " + postTitle + "\n"
                    + "Action: " + actionDetail + "\n\n"
                    + "Open Admin Studio: http://localhost:2828/admin");
            mailSender.send(msg);
        } catch (Exception ignored) {
        }
    }
}