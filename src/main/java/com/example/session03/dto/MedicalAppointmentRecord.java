package com.example.session03.dto;


import java.time.LocalDate;
import java.time.LocalTime;

public record MedicalAppointmentRecord(
        String patientName,
        String address,
        String phone,
        String hospitalName,
        String specialty,
        LocalDate appointmentDate,
        LocalTime appointmentTime
) {
}
