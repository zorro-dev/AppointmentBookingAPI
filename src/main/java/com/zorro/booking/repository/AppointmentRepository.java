package com.zorro.booking.repository;

import com.zorro.booking.entity.Appointment;
import com.zorro.booking.entity.ServiceItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public interface AppointmentRepository extends JpaRepository<Appointment, UUID> {

    List<Appointment> findByAppointmentTimeBetweenOrderByAppointmentTimeAsc(LocalDateTime start, LocalDateTime end);

    boolean existsByServiceItemAndAppointmentTimeAndStatusNot(
            ServiceItem serviceItem,
            LocalDateTime appointmentTime,
            Appointment.AppointmentStatus status
    );
}
