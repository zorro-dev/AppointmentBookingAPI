package com.zorro.booking.service;

import com.zorro.booking.dto.AppointmentRequest;
import com.zorro.booking.dto.AppointmentResponse;
import com.zorro.booking.dto.AppointmentStatusRequest;
import com.zorro.booking.entity.Appointment;
import com.zorro.booking.entity.Customer;
import com.zorro.booking.entity.ServiceItem;
import com.zorro.booking.exception.BookingConflictException;
import com.zorro.booking.exception.ResourceNotFoundException;
import com.zorro.booking.repository.AppointmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final CustomerService customerService;
    private final ServiceCatalogService serviceCatalogService;

    @Transactional
    public AppointmentResponse createAppointment(AppointmentRequest request) {
        Customer customer = customerService.getCustomerEntity(request.getCustomerId());
        ServiceItem serviceItem = serviceCatalogService.getServiceEntity(request.getServiceId());

        if (appointmentRepository.existsByServiceItemAndAppointmentTimeAndStatusNot(
                serviceItem,
                request.getAppointmentTime(),
                Appointment.AppointmentStatus.CANCELLED
        )) {
            throw new BookingConflictException("This service is already booked at the selected time.");
        }

        Appointment appointment = Appointment.builder()
                .customer(customer)
                .serviceItem(serviceItem)
                .appointmentTime(request.getAppointmentTime())
                .status(Appointment.AppointmentStatus.BOOKED)
                .notes(request.getNotes())
                .build();

        return mapToResponse(appointmentRepository.save(appointment));
    }

    public List<AppointmentResponse> getAllAppointments() {
        return appointmentRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public List<AppointmentResponse> getAppointmentsByDate(LocalDate date) {
        LocalDateTime start = date.atStartOfDay();
        LocalDateTime end = date.plusDays(1).atStartOfDay();
        return appointmentRepository.findByAppointmentTimeBetweenOrderByAppointmentTimeAsc(start, end)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public AppointmentResponse getAppointmentById(UUID id) {
        return mapToResponse(findAppointment(id));
    }

    @Transactional
    public AppointmentResponse updateStatus(UUID id, AppointmentStatusRequest request) {
        Appointment appointment = findAppointment(id);
        appointment.setStatus(request.getStatus());
        return mapToResponse(appointmentRepository.save(appointment));
    }

    @Transactional
    public void cancelAppointment(UUID id) {
        Appointment appointment = findAppointment(id);
        appointment.setStatus(Appointment.AppointmentStatus.CANCELLED);
        appointmentRepository.save(appointment);
    }

    private Appointment findAppointment(UUID id) {
        return appointmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Appointment not found with id: " + id));
    }

    private AppointmentResponse mapToResponse(Appointment appointment) {
        AppointmentResponse response = new AppointmentResponse();
        response.setId(appointment.getId());
        response.setCustomerId(appointment.getCustomer().getId());
        response.setCustomerName(appointment.getCustomer().getFullName());
        response.setCustomerEmail(appointment.getCustomer().getEmail());
        response.setServiceId(appointment.getServiceItem().getId());
        response.setServiceName(appointment.getServiceItem().getName());
        response.setDurationMinutes(appointment.getServiceItem().getDurationMinutes());
        response.setPrice(appointment.getServiceItem().getPrice());
        response.setAppointmentTime(appointment.getAppointmentTime());
        response.setStatus(appointment.getStatus());
        response.setNotes(appointment.getNotes());
        response.setCreatedAt(appointment.getCreatedAt());
        response.setUpdatedAt(appointment.getUpdatedAt());
        return response;
    }
}
