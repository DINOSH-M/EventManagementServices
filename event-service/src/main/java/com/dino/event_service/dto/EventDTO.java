package com.dino.event_service.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class EventDTO {
    private Long id;
    private String eventName;
    private String eventType;
    private String location;
    private String date;
    private Long organizerId ;
    private OrganizerResponse organizer ;
}
