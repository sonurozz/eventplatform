package com.ozen.eventplatform.event_service.mapper;

import com.ozen.eventplatform.event_service.domain.Event;
import com.ozen.eventplatform.event_service.dto.EventResponse;

import java.util.List;

public final class EventMapper {
    private EventMapper() {
    }

    public static EventResponse toResponse(Event event) {
        return new EventResponse(
                event.getId(),
                event.getTitle(),
                event.getDescription(),
                event.getCategory(),
                event.getCity(),
                event.getVenue(),
                event.getStartDate(),
                event.getEndDate(),
                event.getCapacity(),
                event.getAvailableSeats(),
                event.getPrice(),
                event.getOrganizerUserId(),
                event.getStatus(),
                event.getCreatedAt(),
                event.getUpdatedAt()
        );
    }

    public static List<EventResponse> toResponseList(List<Event> events) {
        return events.stream()
                .map(EventMapper::toResponse)
                .toList();
    }

}
