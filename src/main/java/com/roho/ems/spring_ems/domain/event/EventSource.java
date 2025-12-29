package com.roho.ems.spring_ems.domain.event;

import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
@Embeddable
public class EventSource {

    private String service;     // OrderService
    private String className;   // PaymentService
    private String method;      // requestPayment

    public EventSource(String service, String className, String method) {
        this.service = service;
        this.className = className;
        this.method = method;
    }
}
