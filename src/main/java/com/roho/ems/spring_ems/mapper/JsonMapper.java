package com.roho.ems.spring_ems.mapper;

import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

import java.util.Map;

@Component
public class JsonMapper {

    private final ObjectMapper objectMapper = new ObjectMapper();

    public Map<String, Object> toMap(String json) {
        if (json == null) return null;
        try {
            return objectMapper.readValue(json, Map.class);
        } catch (Exception e) {
            throw new IllegalArgumentException("Invalid metadata json", e);
        }
    }
}
