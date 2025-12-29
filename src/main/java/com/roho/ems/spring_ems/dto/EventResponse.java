package com.roho.ems.spring_ems.dto;

import com.roho.ems.spring_ems.domain.event.Event;
import com.roho.ems.spring_ems.domain.event.EventLevel;
import com.roho.ems.spring_ems.domain.event.EventSource;
import com.roho.ems.spring_ems.domain.event.EventType;
import lombok.Getter;
import java.time.LocalDateTime;
import java.util.Map;
import java.util.UUID;

@Getter
public class EventResponse {

    private UUID eventId;
    private EventType eventType;
    private EventLevel level;
    private String title;
    private String message;
    private EventSource source;
    private LocalDateTime timestamp;
    private Long durationMs;
    private String traceId;
    private Map<String, Object> metadata;

    private EventResponse() {}

    public static EventResponse from(Event event) {
        EventResponse response = new EventResponse();
        response.eventId = event.getEventID();
        response.eventType = event.getEventType();
        response.level = event.getLevel();
        response.title = event.getTitle();
        response.message = event.getMessage();
        response.source = event.getSource();
        response.timestamp = event.getTimestamp();
        response.durationMs = event.getDurationMs();
        response.traceId = event.getTraceId();
        // metadata는 여기서 설정하지 말고, 외부에서 변환 후 설정
        response.metadata = null;  // 임시 null
        return response;
    }

    // metadata 전용 setter 추가 (불변성 약간 깨지지만 실무에선 괜찮음)
    public void setMetadata(Map<String, Object> metadata) {
        this.metadata = metadata;
    }

}

