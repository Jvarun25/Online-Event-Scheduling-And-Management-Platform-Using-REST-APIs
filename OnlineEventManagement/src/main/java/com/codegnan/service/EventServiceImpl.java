package com.codegnan.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.codegnan.model.Event;
import com.codegnan.repository.EventRepository;

@Service
public class EventServiceImpl implements EventService {

    private final EventRepository eventRepository;

    public EventServiceImpl(EventRepository eventRepository) {
        this.eventRepository = eventRepository;
    }

    @Override
    public Event addEvent(Event event) {
        return eventRepository.save(event);
    }

    @Override
    public Event findByEventId(Integer eventId) {
        return eventRepository.findById(eventId)
                .orElseThrow(() -> new RuntimeException("Event not found with id: " + eventId));
    }

    @Override
    public List<Event> findAllEvents() {
        return eventRepository.findAll();
    }

    @Override
    public Event updateEvent(Integer eventId, Event event) {
        Event existing = findByEventId(eventId);

        existing.setEventName(event.getEventName());
        existing.setEventDate(event.getEventDate());
        existing.setLocation(event.getLocation());
        existing.setOrganizerName(event.getOrganizerName());
        existing.setEventType(event.getEventType());
        existing.setStatus(event.getStatus());

        return eventRepository.save(existing);
    }

    @Override
    public void deleteEvent(Integer eventId) {
        eventRepository.deleteById(eventId);
    }
}
