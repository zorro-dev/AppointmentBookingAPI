package com.zorro.booking.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.util.UUID;

@Data
public class ServiceResponse {

    private UUID id;
    private String name;
    private String description;
    private Integer durationMinutes;
    private BigDecimal price;
}
