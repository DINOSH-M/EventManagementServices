package com.dino.event_service.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrganizerResponse {
    private Long id ;
    private String name ;
    private String email ;
    private String organizationName ;
    private String phoneNumber ;
}
