package com.dino.participant_service.service;

import com.dino.participant_service.dto.ParticipantDTO;

import java.util.List;

public interface ParticipantService {
    ParticipantDTO registerParticipant(ParticipantDTO dto) ;
    ParticipantDTO getParticipantById(Long id);
    List<ParticipantDTO> getAllParticipants();
    List<ParticipantDTO> getParticipantsByEvent(Long eventId);
    void deleteParticipant(Long id);
}
