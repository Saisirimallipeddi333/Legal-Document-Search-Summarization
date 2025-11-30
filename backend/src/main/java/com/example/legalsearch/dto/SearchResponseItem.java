package com.example.legalsearch.dto;

import java.time.Instant;
import java.util.List;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class SearchResponseItem {
    private String id;
    private String title;
    private String snippet;
    private String caseNumber;
    private List<String> tags;
    private Instant createdAt;
}
