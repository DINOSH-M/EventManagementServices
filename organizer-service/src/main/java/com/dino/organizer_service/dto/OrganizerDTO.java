package com.dino.organizer_service.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrganizerDTO {
    private long id ;
    @NotBlank(message = "Name Cannot Be Empty")
    private String name ;
    @Email(message = "Invalid Message")
    private String email ;
    private String organizationName ;
    private String phoneNumber ;
}
