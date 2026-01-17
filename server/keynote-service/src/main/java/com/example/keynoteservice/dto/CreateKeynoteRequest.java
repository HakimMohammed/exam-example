package com.example.keynoteservice.dto;

import lombok.Data;

@Data
public class CreateKeynoteRequest {
    private String firstName;
    private String lastName;
    private String email;
    private String functionality;
}
