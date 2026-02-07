package com.codegnan.service;

import java.util.List;
import com.codegnan.model.Event;

public interface EventService {
Event addEvent(Event event);
Event findByEventId(Integer eventId);
List<Event> findAllEvents();
Event updateEvent(Integer eventId, Event event);
void deleteEvent(Integer eventId);
}
