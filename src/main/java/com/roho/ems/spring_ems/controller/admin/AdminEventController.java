package com.roho.ems.spring_ems.controller.admin;

import com.roho.ems.spring_ems.domain.event.EventLevel;
import com.roho.ems.spring_ems.domain.event.EventType;
import com.roho.ems.spring_ems.dto.EventResponse;
import com.roho.ems.spring_ems.service.EventService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/admin/events")
public class AdminEventController {

    private final EventService eventService;

    public AdminEventController(EventService eventService) {
        this.eventService = eventService;
    }

    @GetMapping
    public Page<EventResponse> getEvents(
            @RequestParam(required = false) EventLevel level,
            @RequestParam(required = false)EventType type,
            Pageable pageable
            ) {
        return eventService.getEvents(level, type, pageable);
    }
}
