package com.dino.participant_service.controller;

import com.dino.participant_service.dto.ParticipantDTO;
import com.dino.participant_service.service.ParticipantService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/participants")
public class ParticipantController {

    private ParticipantService participantService ;

    @PostMapping
    public ResponseEntity<ParticipantDTO> register(@Valid s @RequestBody ParticipantDTO dto){
        return ResponseEntity.ok(participantService.registerParticipant(dto)) ;
    }

    @GetMapping("/{id}")
    public ResponseEntity<ParticipantDTO> getById(@PathVariable Long id){
        return ResponseEntity.ok(participantService.getParticipantById(id)) ;
    }

    @GetMapping
    public ResponseEntity<List<ParticipantDTO>> getAll(){
        return ResponseEntity.ok(participantService.getAllParticipants()) ;
    }

    @GetMapping("/event/{eventId}")
    public ResponseEntity<List<ParticipantDTO>> getByEvent(@PathVariable Long eventId){
        return ResponseEntity.ok(participantService.getParticipantsByEvent(eventId)) ;
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        participantService.deleteParticipant(id);
        return ResponseEntity.ok("Participant deleted successfully");
    }
}
