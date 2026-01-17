package com.example.keynoteservice.dto;

import lombok.Data;

@Data
public class UpdateKeynoteRequest {
    private String id;
    private String firstName;
    private String lastName;
    private String email;
    private String functionality;
}
