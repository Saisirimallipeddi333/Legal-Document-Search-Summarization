package com.example.legalsearch.controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.example.legalsearch.dto.LegalDocumentRequest;
import com.example.legalsearch.dto.SearchResponseItem;
import com.example.legalsearch.dto.SummaryResponse;
import com.example.legalsearch.model.LegalDocument;
import com.example.legalsearch.service.AiClient;
import com.example.legalsearch.service.LegalDocumentService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/documents")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class LegalDocumentController {

    private final LegalDocumentService service;
    private final AiClient aiClient;

    @PostMapping
    public ResponseEntity<LegalDocument> ingest(@Validated @RequestBody LegalDocumentRequest request) {
        return ResponseEntity.ok(service.ingest(request));
    }

    @GetMapping("/search")
    public ResponseEntity<List<SearchResponseItem>> search(
            @RequestParam String query,
            @RequestParam(defaultValue = "keyword") String mode) {

        List<SearchResponseItem> results = "semantic".equalsIgnoreCase(mode)
                ? service.semanticSearch(query)
                : service.keywordSearch(query);

        return ResponseEntity.ok(results);
    }

    @GetMapping("/{id}")
    public ResponseEntity<LegalDocument> getById(@PathVariable String id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @GetMapping("/{id}/summary")
    public ResponseEntity<SummaryResponse> summarize(@PathVariable String id) {
        LegalDocument doc = service.getById(id);
        String summary = aiClient.summarize(doc.getContent());
        SummaryResponse resp = new SummaryResponse();
        resp.setDocumentId(id);
        resp.setSummary(summary);
        return ResponseEntity.ok(resp);
    }

    @GetMapping("/health")
    public Map<String, String> health() {
        return Map.of("status", "UP");
    }
}
