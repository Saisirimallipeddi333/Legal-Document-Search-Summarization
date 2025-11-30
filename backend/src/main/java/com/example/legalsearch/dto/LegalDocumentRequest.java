package com.example.legalsearch.dto;

import java.util.List;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class LegalDocumentRequest {

    private String id;

    @NotBlank
    private String title;

    @NotBlank
    private String content;

    private String caseNumber;

    private List<String> tags;
}
