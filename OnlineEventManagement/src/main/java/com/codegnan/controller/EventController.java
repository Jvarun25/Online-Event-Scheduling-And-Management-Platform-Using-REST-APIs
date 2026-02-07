package com.codegnan.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.codegnan.model.Event;
import com.codegnan.service.EventService;

@RestController
@RequestMapping("/api/events")
@CrossOrigin(origins = "*")
public class EventController {

    private static final Logger log = LoggerFactory.getLogger(EventController.class);
    private final EventService eventService;

    public EventController(EventService eventService) {
        this.eventService = eventService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Event createEvent(@RequestBody Event event) {
        log.info("Creating event {}", event.getEventName());
        return eventService.addEvent(event);
    }

    @GetMapping("/{eventId}")
    public Event fetchEvent(@PathVariable Integer eventId) {
        return eventService.findByEventId(eventId);
    }

    @GetMapping
    public List<Event> fetchAllEvents() {
        return eventService.findAllEvents();
    }

    @PutMapping("/{eventId}")
    public Event updateEvent(@PathVariable Integer eventId,
                             @RequestBody Event event) {
        return eventService.updateEvent(eventId, event);
    }

    @DeleteMapping("/{eventId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteEvent(@PathVariable Integer eventId) {
        eventService.deleteEvent(eventId);
    }
}
