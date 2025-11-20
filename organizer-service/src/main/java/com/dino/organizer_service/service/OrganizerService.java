package com.dino.organizer_service.service;

import com.dino.organizer_service.dto.OrganizerDTO;

import java.util.List;

public interface OrganizerService {
   public OrganizerDTO createOrganizer(OrganizerDTO dto) ;
   public OrganizerDTO getOrganizerById(Long id) ;
   public List<OrganizerDTO> getAllOrganizer() ;
   public OrganizerDTO updateOrganizer(Long id , OrganizerDTO dto) ;
   public void deleteOrganizer(Long id) ;

}
