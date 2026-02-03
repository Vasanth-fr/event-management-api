package com.example.eventmanagementapi.service;

import com.example.eventmanagementapi.model.Event;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class EventService {

    private List<Event> events = new ArrayList<>();
    private int currentId = 1;

    // Get all events
    public List<Event> getAllEvents() {
        return events;
    }

    // Create an event
    public Event createEvent(Event event) {
        event.setId(currentId++);
        events.add(event);
        return event;
    }

    // Get event by id
    public Event getEventById(int id) {
        for (Event event : events) {
            if (event.getId() == id) {
                return event;
            }
        }
        return null;
    }

    // update event
    public Event updateEvent(int id, Event updatedEvent) {
        for (Event event : events) {
            if (event.getId() == id) {
                event.setName(updatedEvent.getName());
                event.setLocation(updatedEvent.getLocation());
                event.setDate(updatedEvent.getDate());
                return event;
            }
        }
        return null;
    }

    // delete event
    public boolean deleteEvent(int id) {
        return events.removeIf(event -> event.getId() == id);
    }
}
