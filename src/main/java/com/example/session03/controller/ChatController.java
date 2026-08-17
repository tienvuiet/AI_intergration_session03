package com.example.session03.controller;

import com.example.session03.dto.MedicalAppointmentRecord;
import com.example.session03.service.MedicalAppointmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/chat")
public class ChatController {
    private final MedicalAppointmentService medicalAppointmentService;
    @GetMapping("/extract-appointment")
    public MedicalAppointmentRecord medicalAppointmentRecord(
            @RequestParam String userMessage
    ){
           return medicalAppointmentService.extractAppointment(userMessage);
    }
}
