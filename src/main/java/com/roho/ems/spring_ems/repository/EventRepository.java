package com.roho.ems.spring_ems.repository;

import com.roho.ems.spring_ems.domain.event.Event;
import com.roho.ems.spring_ems.domain.event.EventLevel;
import com.roho.ems.spring_ems.domain.event.EventType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;


import java.util.UUID;

public interface EventRepository extends JpaRepository<Event, UUID> {

    Page<Event> findByLevel(EventLevel level, Pageable pageable);

    Page<Event> findByEventType(EventType eventType, Pageable pageable);

    Page<Event> findByLevelAndEventType(
            EventLevel level,
            EventType eventType,
            Pageable pageable
    );
}
