package com.dino.organizer_service.controller;

import com.dino.organizer_service.dto.OrganizerDTO;
import com.dino.organizer_service.service.OrganizerService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/organizers")
public class OrganizerController {

    @Autowired
    private OrganizerService organizerService ;

    @GetMapping("/test")
    public String test(){
        return "sucessful" ;
    }

    @PostMapping
    public ResponseEntity<OrganizerDTO> create(@RequestBody OrganizerDTO dto){
        return ResponseEntity.ok(organizerService.createOrganizer(dto)) ;
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrganizerDTO> getById(@PathVariable Long id){
        return ResponseEntity.ok(organizerService.getOrganizerById(id)) ;
    }

    @GetMapping
    public ResponseEntity<List<OrganizerDTO>> getAll(){
        return ResponseEntity.ok(organizerService.getAllOrganizer()) ;
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id){
        organizerService.deleteOrganizer(id);
        return ResponseEntity.ok("Deleted the User Sucessfully") ;
    }
}
