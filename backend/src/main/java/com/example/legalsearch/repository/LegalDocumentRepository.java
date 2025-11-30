package com.example.legalsearch.repository;

import java.util.List;

import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;
import org.springframework.stereotype.Repository;

import com.example.legalsearch.model.LegalDocument;

@Repository
public interface LegalDocumentRepository extends ElasticsearchRepository<LegalDocument, String> {

    List<LegalDocument> findByTitleContainingIgnoreCaseOrContentContainingIgnoreCase(String title, String content);
}
