package com.devsenior.cdiaz.evaluation.model.dto;

public record UserResponse(
    Long code,
    String name,
    String role,
    String username
) {
    
}
