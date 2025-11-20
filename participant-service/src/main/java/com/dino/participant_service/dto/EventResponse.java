package com.dino.participant_service.dto;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class EventResponse {
    private Long id;
    private String eventName;
    private String eventType;
    private String location;
    private String date;
}
