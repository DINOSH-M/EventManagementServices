package com.dino.participant_service.service.impl;

import com.dino.participant_service.dto.EventResponse;
import com.dino.participant_service.dto.ParticipantDTO;
import com.dino.participant_service.entity.Participant;
import com.dino.participant_service.exception.ParticipantNotFoundException;
import com.dino.participant_service.repository.ParticipantRepository;
import com.dino.participant_service.service.ParticipantService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.stream.Collectors;


@Service
@RequiredArgsConstructor
public class ParticipantServiceImpl implements ParticipantService {

    private ParticipantRepository participantRepository ;
    private RestTemplate restTemplate ;


    public Participant toEntity(ParticipantDTO dto) {
        return Participant.builder()
                .id(dto.getId())
                .name(dto.getName())
                .email(dto.getEmail())
                .phoneNumber(dto.getPhoneNumber())
                .eventId(dto.getEventId())
                .build();
    }

    public ParticipantDTO toDto(Participant participant) {
        return ParticipantDTO.builder()
                .id(participant.getId())
                .name(participant.getName())
                .email(participant.getEmail())
                .phoneNumber(participant.getPhoneNumber())
                .eventId(participant.getEventId())
                .build();
    }

    private ParticipantDTO enrichWithEvent(ParticipantDTO dto){
        if (dto.getEventId() == null) return dto ;
        try {
            EventResponse response = restTemplate.getForObject("http://event-service/api/events/"+dto.getEventId()
                    ,EventResponse.class) ;
            dto.setEventResponse(response);
        }catch (Exception e){
            System.out.println("❌ Could not fetch event: " + e.getMessage());
        }
        return dto;
    }

    @Override
    public ParticipantDTO registerParticipant(ParticipantDTO dto) {
        Participant participant = participantRepository.save(toEntity(dto)) ;
        dto.setEventId(participant.getEventId());
        return enrichWithEvent(dto);
    }


    @Override
    public ParticipantDTO getParticipantById(Long id) {
        return participantRepository.findById(id)
                .map(this::toDto)
                .map(this::enrichWithEvent)
                .orElseThrow(() -> new ParticipantNotFoundException("Participant not found with id: " + id));
    }

    @Override
    public List<ParticipantDTO> getAllParticipants() {
        return participantRepository.findAll()
                .stream()
                .map(this::toDto)
                .map(this::enrichWithEvent)
                .collect(Collectors.toList());
    }

    @Override
    public List<ParticipantDTO> getParticipantsByEvent(Long eventId) {
        return participantRepository.findByEventId(eventId)
                .stream()
                .map(this::toDto)
                .map(this::enrichWithEvent)
                .collect(Collectors.toList()) ;
    }

    @Override
    public void deleteParticipant(Long id) {
        if (!participantRepository.existsById(id)) {
            throw new ParticipantNotFoundException("Participant not found with id: " + id);
        }
        participantRepository.deleteById(id) ;
    }
}
