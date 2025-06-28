package com.codeembeddingrobustness.embeddings;

import com.codeembeddingrobustness.document.Document;

import java.util.List;

public interface EmbeddingStrategy {
    List<Float> embed(Document document);
}
