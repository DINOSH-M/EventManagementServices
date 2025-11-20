package com.dino.participant_service.exception;

public class ParticipantNotFoundException extends RuntimeException {
    public ParticipantNotFoundException(String message){
        super(message);
    }
}
