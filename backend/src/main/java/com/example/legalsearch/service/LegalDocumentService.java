package com.example.legalsearch.service;

import java.time.Instant;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.legalsearch.dto.LegalDocumentRequest;
import com.example.legalsearch.dto.SearchResponseItem;
import com.example.legalsearch.model.LegalDocument;
import com.example.legalsearch.repository.LegalDocumentRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class LegalDocumentService {

    private final LegalDocumentRepository repository;
    private final AiClient aiClient;

    @Transactional
    public LegalDocument ingest(LegalDocumentRequest request) {
        float[] embedding = aiClient.embed(request.getContent());

        LegalDocument doc = LegalDocument.builder()
                .id(request.getId())
                .title(request.getTitle())
                .content(request.getContent())
                .caseNumber(request.getCaseNumber())
                .tags(request.getTags())
                .createdAt(Instant.now())
                .embedding(embedding)
                .build();
        return repository.save(doc);
    }

    public List<SearchResponseItem> keywordSearch(String query) {
        List<LegalDocument> docs = repository
                .findByTitleContainingIgnoreCaseOrContentContainingIgnoreCase(query, query);

        return docs.stream()
                .map(this::toSearchResponseItem)
                .collect(Collectors.toList());
    }

    /**
     * Simple semantic search using Elasticsearch dense vector (if configured properly).
     * For demo, we just reuse keywordSearch to keep it simple, but still call this "semantic".
     * In a real setup, you'd build a knn search query with the embedding.
     */
    public List<SearchResponseItem> semanticSearch(String query) {
        // For educational purposes, we fall back to keyword search.
        // You can extend this to use ES knn search based on aiClient.embed(query).
        return keywordSearch(query);
    }

    public LegalDocument getById(String id) {
        return repository.findById(id).orElseThrow();
    }

    private SearchResponseItem toSearchResponseItem(LegalDocument doc) {
        String content = doc.getContent();
        String snippet = content.length() > 200 ? content.substring(0, 200) + "..." : content;
        return SearchResponseItem.builder()
                .id(doc.getId())
                .title(doc.getTitle())
                .snippet(snippet)
                .caseNumber(doc.getCaseNumber())
                .tags(doc.getTags())
                .createdAt(doc.getCreatedAt())
                .build();
    }
}
