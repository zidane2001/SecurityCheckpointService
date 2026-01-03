package com.compagny.SecurityCheckpointService.domain.exceptions;

public class CheckpointNotFoundException extends RuntimeException {
    public CheckpointNotFoundException(String message) {
        super(message);
    }
}