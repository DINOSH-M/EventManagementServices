package com.dino.event_service.service;

import com.dino.event_service.dto.EventDTO;
import com.dino.event_service.dto.OrganizerResponse;
import com.dino.event_service.entity.Event;
import com.dino.event_service.exception.EventNotFoundException;
import com.dino.event_service.repository.EventRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EventServiceImpl implements EventService {

    private final EventRepository eventRepository;
    private final RestTemplate restTemplate;

    private Event toEntity(EventDTO dto) {
        return Event.builder()
                .id(dto.getId())
                .eventName(dto.getEventName())
                .eventType(dto.getEventType())
                .location(dto.getLocation())
                .date(dto.getDate())
                .organizerId(dto.getOrganizerId())
                .build();
    }

    private EventDTO toDto(Event event) {
        return EventDTO.builder()
                .id(event.getId())
                .eventName(event.getEventName())
                .eventType(event.getEventType())
                .location(event.getLocation())
                .date(event.getDate())
                .organizerId(event.getOrganizerId())
                .build();
    }

    @Override
    public EventDTO createEvent(EventDTO dto) {
        Event event = eventRepository.save(toEntity(dto));
        dto.setId(event.getId());
        return dto;
    }

    @Override
    public EventDTO getEventById(Long id) {
        Event event = eventRepository.findById(id)
                .orElseThrow(() -> new EventNotFoundException("Event not found with id: " + id));

        EventDTO dto = toDto(event);
        return enrichWithOrganizer(dto);
    }

    @Override
    public List<EventDTO> getAllEvents() {
        return eventRepository.findAll()
                .stream()
                .map(this::toDto)
                .map(this::enrichWithOrganizer)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteEvent(Long id) {
        if (!eventRepository.existsById(id)) {
            throw new EventNotFoundException("Event not found with id: " + id);
        }
        eventRepository.deleteById(id);
    }

    private EventDTO enrichWithOrganizer(EventDTO dto) {
        if (dto.getOrganizerId() == null) return dto;

        try {
            OrganizerResponse organizer = restTemplate.getForObject(
                    "http://organizer-service/api/organizers/" + dto.getOrganizerId(),
                    OrganizerResponse.class
            );
            dto.setOrganizer(organizer);
        } catch (Exception e) {
            System.out.println("❌ Failed to fetch organizer: " + e.getMessage());
        }
        return dto;
    }
}
