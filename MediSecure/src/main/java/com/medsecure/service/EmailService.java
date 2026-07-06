package com.medsecure.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    public void sendAppointmentEmail(
            String to,
            String patientName,
            String appointmentId) {

        SimpleMailMessage message =
                new SimpleMailMessage();

        message.setTo(to);

        message.setSubject(
                "Appointment Booked Successfully");

        message.setText(
                "Hello " + patientName +
                "\n\nYour Appointment ID is: "
                + appointmentId +
                "\n\nThank you for choosing MediSecure.");

        mailSender.send(message);
    }
}