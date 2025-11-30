package com.example.legalsearch.model;

import java.time.Instant;
import java.util.List;

import org.springframework.data.annotation.Id;
import org.springframework.data.elasticsearch.annotations.Document;
import org.springframework.data.elasticsearch.annotations.Field;
import org.springframework.data.elasticsearch.annotations.FieldType;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Document(indexName = "legal_documents")
public class LegalDocument {

    @Id
    private String id;

    private String title;

    @Field(type = FieldType.Text)
    private String content;

    private String caseNumber;

    private List<String> tags;

    private Instant createdAt;

    /**
     * Optional dense vector field for semantic search.
     * Make sure your Elasticsearch version supports dense_vector.
     */
    @Field(type = FieldType.Dense_Vector, dims = 384)
    private float[] embedding;
}
