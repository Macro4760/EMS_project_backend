package com.roho.ems.spring_ems.service;

import com.roho.ems.spring_ems.domain.event.Event;
import com.roho.ems.spring_ems.domain.event.EventLevel;
import com.roho.ems.spring_ems.domain.event.EventType;
import com.roho.ems.spring_ems.dto.EventResponse;
import com.roho.ems.spring_ems.mapper.JsonMapper;
import com.roho.ems.spring_ems.repository.EventRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class EventService {

    private final EventRepository eventRepository;
    private final JsonMapper jsonMapper;

    public EventService(EventRepository eventRepository, JsonMapper jsonMapper) {
        this.eventRepository = eventRepository;
        this.jsonMapper = jsonMapper;
    }

    public Page<EventResponse> getEvents(
            EventLevel level,
            EventType type,
            Pageable pageable
    ) {
        Page<Event> events;

        if (level != null && type != null) {
            events = eventRepository.findByLevelAndEventType(level, type, pageable);
        } else if (level != null) {
            events = eventRepository.findByLevel(level, pageable);
        } else if (type != null) {
            events = eventRepository.findByEventType(type, pageable);
        } else {
            events = eventRepository.findAll(pageable);
        }

        return events.map(this::toResponse);
    }

    private EventResponse toResponse(Event event) {
        EventResponse response = EventResponse.from(event);
        response.setMetadata(jsonMapper.toMap(event.getMetadata())); // 핵심!
        return response;
    }
}