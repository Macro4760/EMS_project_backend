package com.roho.ems.spring_ems.dto;

import com.roho.ems.spring_ems.domain.event.EventLevel;
import com.roho.ems.spring_ems.domain.event.EventSource;
import com.roho.ems.spring_ems.domain.event.EventType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.Map;

@Data
public class EventResquest {

    @NotNull
    private EventType eventType;

    @NotNull
    private EventLevel level;

    @NotBlank
    private String title;

    private String message;

    @NotNull
    private EventSource source;

    private LocalDateTime timestamp;  // 없으면 서버에서 현재 시간 사용

    private Long durationMs;

    private String traceId;

    private Map<String, Object> metadata;
}
