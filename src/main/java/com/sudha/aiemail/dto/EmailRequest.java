package com.sudha.aiemail.dto;

import lombok.Data;

import jakarta.validation.constraints.NotBlank;

@Data
public class EmailRequest {

    @NotBlank(message = "emailContent cannot be blank")
    private String emailContent;
}