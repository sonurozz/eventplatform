package com.ozen.eventplatform.event_service.service;

import com.ozen.eventplatform.event_service.domain.Event;
import com.ozen.eventplatform.event_service.dto.CreateEventRequest;
import com.ozen.eventplatform.event_service.dto.EventResponse;
import com.ozen.eventplatform.event_service.dto.UpdateEventRequest;
import com.ozen.eventplatform.event_service.exception.EventNotFoundException;
import com.ozen.eventplatform.event_service.mapper.EventMapper;
import com.ozen.eventplatform.event_service.repository.EventRepository;

public class EventCommandServiceImpl implements EventCommandService {

    private final EventRepository eventRepository;

    public EventCommandServiceImpl(EventRepository eventRepository) {
        this.eventRepository = eventRepository;
    }

    @Override
    public EventResponse create(CreateEventRequest request) {
        Event event = Event.create(
                request.title(),
                request.description(),
                request.category(),
                request.city(),
                request.venue(),
                request.startDate(),
                request.endDate(),
                request.capacity(),
                request.price(),
                request.organizerUserId()
        );
        return EventMapper.toResponse(eventRepository.save(event));
    }


    @Override
    public EventResponse update(String eventId, UpdateEventRequest request) {
        Event event = findEvent(eventId);
        event.updateDetails(request.title(),
                request.description(),
                request.category(),
                request.city(),
                request.venue(),
                request.startDate(),
                request.endDate(),
                request.capacity(),
                request.price());

        return EventMapper.toResponse(eventRepository.save(event));
    }

    @Override
    public EventResponse publish(String eventId) {
        Event event = findEvent(eventId);
        event.publish();
        return EventMapper.toResponse(eventRepository.save(event));
    }


    @Override
    public EventResponse cancel(String eventId) {
        Event event = findEvent(eventId);
        event.cancel();
        return EventMapper.toResponse(eventRepository.save(event));
    }

    @Override
    public EventResponse moveToDraft(String eventId) {
        Event event = findEvent(eventId);
        event.markAsDraft();
        return EventMapper.toResponse(eventRepository.save(event));
    }

    @Override
    public void delete(String eventId) {
        Event event = findEvent(eventId);
        eventRepository.delete(event);
    }

    private Event findEvent(String eventId) {
        Event event = eventRepository.findById(eventId).orElseThrow(() -> new EventNotFoundException());
        return event;
    }

}
