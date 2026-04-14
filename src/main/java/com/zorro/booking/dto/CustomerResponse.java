package com.zorro.booking.dto;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
public class CustomerResponse {

    private UUID id;
    private String fullName;
    private String email;
    private String phone;
    private LocalDateTime createdAt;
}
