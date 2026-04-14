package com.zorro.booking.dto;

import com.zorro.booking.entity.Appointment;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class AppointmentStatusRequest {

    @NotNull(message = "Status is required")
    private Appointment.AppointmentStatus status;
}
