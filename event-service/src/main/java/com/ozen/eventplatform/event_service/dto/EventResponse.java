package com.ozen.eventplatform.event_service.dto;

import com.ozen.eventplatform.event_service.enums.EventCategory;
import com.ozen.eventplatform.event_service.enums.EventStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record EventResponse(
        String id,
        String title,
        String description,
        EventCategory category,
        String city,
        String venue,
        LocalDateTime startDate,
        LocalDateTime endDate,
        Integer capacity,
        Integer availableSeats,
        BigDecimal price,
        Long organizerUserId,
        EventStatus status,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {

}
