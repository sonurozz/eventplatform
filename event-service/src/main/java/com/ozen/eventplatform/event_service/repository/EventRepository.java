package com.ozen.eventplatform.event_service.repository;

import com.ozen.eventplatform.event_service.domain.Event;
import com.ozen.eventplatform.event_service.enums.EventCategory;
import com.ozen.eventplatform.event_service.enums.EventStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface EventRepository extends MongoRepository<Event,String> {


    Page<Event> findByStatus(EventStatus status, Pageable pageable);

    Page<Event> findByCategoryAndStatus(EventCategory category, EventStatus status, Pageable pageable);;

    Page<Event> findByCityIgnoreCase(String city, Pageable pageable);

    Page<Event> findByTitleContainingIgnoreCaseAndStatus(String title, EventStatus status, Pageable pageable);

    Page<Event> findByOrganizerUserId(Long organizerUserId , Pageable pageable);

}
