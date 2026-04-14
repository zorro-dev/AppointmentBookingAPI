package com.zorro.booking.repository;

import com.zorro.booking.entity.ServiceItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ServiceItemRepository extends JpaRepository<ServiceItem, UUID> {

    boolean existsByNameIgnoreCase(String name);
}
