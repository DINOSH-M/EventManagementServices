package com.dino.organizer_service.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Organizer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id ;
    @NotBlank(message = "Name is required")
    private String name ;

    @Email(message = "Invalid Message")
    @Column(nullable = false,unique = true)
    private String email ;
    private String organizationName ;
    private String phoneNumber ;
}
