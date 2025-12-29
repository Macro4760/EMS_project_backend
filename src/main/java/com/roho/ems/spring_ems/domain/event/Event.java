package com.roho.ems.spring_ems.domain.event;

import com.roho.ems.spring_ems.dto.EventResponse;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@NoArgsConstructor
@Entity
@Table(name = "events")
public class Event {

    @Id
    @GeneratedValue
    private UUID eventID;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EventType eventType;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EventLevel level;

    @Column(nullable = false)
    private String title;

    @Column(length = 500)
    private String message;

    @Embedded
    private EventSource source;

    @Column(nullable = false)
    private LocalDateTime timestamp;

    private Long durationMs;

    private String traceId;

    @Column(columnDefinition = "json")
    private String metadata;


    // 생성자 (팩토리에서만 사용)
    public Event(
            EventType eventType,
            EventLevel level,
            String title,
            String message,
            EventSource source,
            LocalDateTime timestamp,
            Long durationMs,
            String traceId,
            String metadata
    ) {
        this.eventType = eventType;
        this.level = level;
        this.title = title;
        this.message = message;
        this.source = source;
        this.timestamp = timestamp;
        this.durationMs = durationMs;
        this.traceId = traceId;
        this.metadata = metadata;
    }

}
