package com.ozen.eventplatform.event_service.domain;


import com.ozen.eventplatform.event_service.enums.EventCategory;
import com.ozen.eventplatform.event_service.enums.EventStatus;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.mongodb.core.index.CompoundIndex;
import org.springframework.data.mongodb.core.index.CompoundIndexes;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Document(collection = "events")
@CompoundIndexes({
        @CompoundIndex(name = "category_status_idx", def = "{'category': 1, 'status': 1}"),
        @CompoundIndex(name = "city_status_idx", def = "{'city': 1, 'status': 1}")
})
public class Event {

    @Id
    private String id;

    private String title;
    private String description;
    private EventCategory category;

    @Indexed
    private String city;

    private String venue;

    @Indexed
    private LocalDateTime startDate;

    private LocalDateTime endDate;

    private Integer capacity;
    private Integer availableSeats;
    private BigDecimal price;

    @Indexed
    private Long organizerUserId;

    @Indexed
    private EventStatus status;

    @CreatedDate
    private LocalDateTime createdAt;

    @LastModifiedDate
    private LocalDateTime updatedAt;

    protected Event() {
    }

    public static Event create(String title,
                               String description,
                               EventCategory category,
                               String city,
                               String venue,
                               LocalDateTime startDate,
                               LocalDateTime endDate,
                               Integer capacity,
                               BigDecimal price,
                               Long organizerUserId) {

        validateDates(startDate, endDate);
        validateCapacity(capacity);
        validatePrice(price);

        Event event = new Event();
        event.title = title;
        event.description = description;
        event.category = category;
        event.city = city;
        event.venue = venue;
        event.startDate = startDate;
        event.endDate = endDate;
        event.capacity = capacity;
        event.availableSeats = capacity;
        event.price = price;
        event.organizerUserId = organizerUserId;
        event.status = EventStatus.DRAFT;
        return event;
    }

    public void updateDetails(String title,
                              String description,
                              EventCategory category,
                              String city,
                              String venue,
                              LocalDateTime startDate,
                              LocalDateTime endDate,
                              Integer capacity,
                              BigDecimal price) {

        validateDates(startDate, endDate);
        validateCapacity(capacity);
        validatePrice(price);

        this.title = title;
        this.description = description;
        this.category = category;
        this.city = city;
        this.venue = venue;
        this.startDate = startDate;
        this.endDate = endDate;
        this.capacity = capacity;
        this.price = price;

        if (this.availableSeats != null && this.availableSeats > capacity) {
            this.availableSeats = capacity;
        }
    }

    public void publish() {
        if (this.status == EventStatus.CANCELLED) {
            throw new IllegalStateException("Cancelled event cannot be published");
        }
        this.status = EventStatus.PUBLISHED;
    }

    public void cancel() {
        this.status = EventStatus.CANCELLED;
    }

    public void markAsDraft() {
        if (this.status == EventStatus.CANCELLED) {
            throw new IllegalStateException("Cancelled event cannot be moved to draft");
        }
        this.status = EventStatus.DRAFT;
    }

    private static void validateDates(LocalDateTime startDate, LocalDateTime endDate) {
        if (startDate == null || endDate == null || !startDate.isBefore(endDate)) {
            throw new IllegalArgumentException("Start date must be before end date");
        }
    }

    private static void validateCapacity(Integer capacity) {
        if (capacity == null || capacity < 1) {
            throw new IllegalArgumentException("Capacity must be greater than zero");
        }
    }

    private static void validatePrice(BigDecimal price) {
        if (price == null || price.signum() < 0) {
            throw new IllegalArgumentException("Price cannot be negative");
        }
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public EventCategory getCategory() {
        return category;
    }

    public String getCity() {
        return city;
    }

    public String getVenue() {
        return venue;
    }

    public LocalDateTime getStartDate() {
        return startDate;
    }

    public LocalDateTime getEndDate() {
        return endDate;
    }

    public Integer getCapacity() {
        return capacity;
    }

    public Integer getAvailableSeats() {
        return availableSeats;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public Long getOrganizerUserId() {
        return organizerUserId;
    }

    public EventStatus getStatus() {
        return status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
}