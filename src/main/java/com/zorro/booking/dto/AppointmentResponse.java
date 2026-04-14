package com.zorro.booking.dto;

import com.zorro.booking.entity.Appointment;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
public class AppointmentResponse {

    private UUID id;
    private UUID customerId;
    private String customerName;
    private String customerEmail;
    private UUID serviceId;
    private String serviceName;
    private Integer durationMinutes;
    private BigDecimal price;
    private LocalDateTime appointmentTime;
    private Appointment.AppointmentStatus status;
    private String notes;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
