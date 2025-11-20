package com.dino.event_service.service;

import com.dino.event_service.dto.EventDTO;

import java.util.List;

public interface EventService {
    EventDTO createEvent (EventDTO dto) ;
    EventDTO getEventById (Long id) ;
    List<EventDTO> getAllEvents() ;
    void deleteEvent(Long id) ;
}
