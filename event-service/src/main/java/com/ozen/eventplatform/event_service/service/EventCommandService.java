package com.ozen.eventplatform.event_service.service;

import com.ozen.eventplatform.event_service.dto.CreateEventRequest;
import com.ozen.eventplatform.event_service.dto.EventResponse;
import com.ozen.eventplatform.event_service.dto.UpdateEventRequest;

public interface EventCommandService {

    EventResponse create(CreateEventRequest request);

    EventResponse update(String eventId, UpdateEventRequest request);

    EventResponse publish(String eventId);

    EventResponse cancel(String eventId);

    EventResponse moveToDraft(String eventId);

    void delete(String eventId);
}
