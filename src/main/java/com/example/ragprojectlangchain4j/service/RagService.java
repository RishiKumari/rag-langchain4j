package com.example.ragprojectlangchain4j.service;

import com.example.ragprojectlangchain4j.util.PdfReaderUtil;
import dev.langchain4j.data.document.Document;
import dev.langchain4j.data.segment.TextSegment;

import dev.langchain4j.model.embedding.EmbeddingModel;
import dev.langchain4j.model.chat.ChatLanguageModel;
import dev.langchain4j.rag.content.retriever.ContentRetriever;
import dev.langchain4j.rag.content.retriever.EmbeddingStoreContentRetriever;

import dev.langchain4j.rag.query.Query;
import dev.langchain4j.store.embedding.EmbeddingStore;
import dev.langchain4j.store.embedding.EmbeddingStoreIngestor;

import jakarta.annotation.PostConstruct;

import org.springframework.stereotype.Service;

@Service
public class RagService {

    private final EmbeddingModel embeddingModel;
    private final ChatLanguageModel chatModel;
    private final EmbeddingStore<TextSegment> embeddingStore;

    private ContentRetriever retriever;

    public RagService(
            EmbeddingModel embeddingModel,
            ChatLanguageModel chatModel,
            EmbeddingStore<TextSegment> embeddingStore
    ) {
        this.embeddingModel = embeddingModel;
        this.chatModel = chatModel;
        this.embeddingStore = embeddingStore;
    }

    @PostConstruct
    public void init() {

        String text =
                PdfReaderUtil.extractText(
                        "src/main/resources/sample.pdf"
                );

        Document document = Document.from(text);

        EmbeddingStoreIngestor ingestor = EmbeddingStoreIngestor.builder()
                .embeddingModel(embeddingModel)
                .embeddingStore(embeddingStore)
                .build();

        ingestor.ingest(document);

        retriever =
                EmbeddingStoreContentRetriever.builder()
                        .embeddingStore(embeddingStore)
                        .embeddingModel(embeddingModel)
                        .maxResults(3)
                        .build();

        System.out.println("RAG Initialized Successfully");
    }

    public String ask(String question) {

        System.out.println("Inside ask method");

        var retrievedContent =
                retriever.retrieve(Query.from(question));

        String context = retrievedContent.stream()
                .map(content -> content.textSegment().text())
                .reduce("", (a, b) -> a + "\n\n" + b);

        String prompt = """
            Answer using only the context below.

            Context:
            %s

            Question:
            %s
            """.formatted(context, question);

        System.out.println("Response generated");

        return chatModel.generate(prompt);
    }
}
