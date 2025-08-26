package com.devsenior.cdiaz.evaluation.model.dto;

public record UserRequest(
    Long code,
    String name,
    String role,
    String username,
    String password
) {
    
}
