package com.zorro.booking.service;

import com.zorro.booking.dto.ServiceRequest;
import com.zorro.booking.dto.ServiceResponse;
import com.zorro.booking.entity.ServiceItem;
import com.zorro.booking.exception.DuplicateResourceException;
import com.zorro.booking.exception.ResourceNotFoundException;
import com.zorro.booking.repository.ServiceItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ServiceCatalogService {

    private final ServiceItemRepository serviceItemRepository;

    @Transactional
    public ServiceResponse createService(ServiceRequest request) {
        if (serviceItemRepository.existsByNameIgnoreCase(request.getName())) {
            throw new DuplicateResourceException("Service already exists: " + request.getName());
        }

        ServiceItem serviceItem = ServiceItem.builder()
                .name(request.getName())
                .description(request.getDescription())
                .durationMinutes(request.getDurationMinutes())
                .price(request.getPrice())
                .build();

        return mapToResponse(serviceItemRepository.save(serviceItem));
    }

    public List<ServiceResponse> getAllServices() {
        return serviceItemRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public ServiceItem getServiceEntity(UUID id) {
        return serviceItemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Service not found with id: " + id));
    }

    private ServiceResponse mapToResponse(ServiceItem serviceItem) {
        ServiceResponse response = new ServiceResponse();
        response.setId(serviceItem.getId());
        response.setName(serviceItem.getName());
        response.setDescription(serviceItem.getDescription());
        response.setDurationMinutes(serviceItem.getDurationMinutes());
        response.setPrice(serviceItem.getPrice());
        return response;
    }
}
