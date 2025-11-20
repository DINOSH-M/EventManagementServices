package com.dino.organizer_service.service.impl;

import com.dino.organizer_service.dto.OrganizerDTO;
import com.dino.organizer_service.entity.Organizer;
import com.dino.organizer_service.repository.OrganizerRepository;
import com.dino.organizer_service.service.OrganizerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class OrganizerServiceImpl implements OrganizerService {

    @Autowired
    private OrganizerRepository organizerRepository;

    private OrganizerDTO toDto(Organizer o) {
        return OrganizerDTO.builder()
                .id(o.getId())
                .name(o.getName())
                .email(o.getEmail())
                .organizationName(o.getOrganizationName())
                .phoneNumber(o.getPhoneNumber())
                .build();
    }

    private Organizer toEntity(OrganizerDTO dto) {
        return Organizer.builder()
                .id(dto.getId())
                .name(dto.getName())
                .email(dto.getEmail())
                .organizationName(dto.getOrganizationName())
                .phoneNumber(dto.getPhoneNumber())
                .build();
    }

    @Override
    public OrganizerDTO createOrganizer(OrganizerDTO dto) {
        Organizer or = organizerRepository.save(toEntity(dto));
        return toDto(or);
    }

    @Override
    public OrganizerDTO getOrganizerById(Long id) {
        return organizerRepository.findById(id)
                .map(this::toDto)
                .orElseThrow(() -> new RuntimeException("Organizer not found"));
    }

    @Override
    public List<OrganizerDTO> getAllOrganizer() {
        return organizerRepository.findAll()
                .stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public OrganizerDTO updateOrganizer(Long id, OrganizerDTO dto) {
        Organizer organizer = organizerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Organizer not found"));

        organizer.setName(dto.getName());
        organizer.setOrganizationName(dto.getOrganizationName());
        organizer.setEmail(dto.getEmail());
        organizer.setPhoneNumber(dto.getPhoneNumber());

        return toDto(organizerRepository.save(organizer));
    }

    @Override
    public void deleteOrganizer(Long id) {
        organizerRepository.deleteById(id);
    }
}
