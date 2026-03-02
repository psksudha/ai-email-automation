package com.sudha.aiemail.dto;

import org.springframework.stereotype.Service;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@AllArgsConstructor
public class EmailResponse {

    private String reply;
    private String sentiment;
    private String priority;
}