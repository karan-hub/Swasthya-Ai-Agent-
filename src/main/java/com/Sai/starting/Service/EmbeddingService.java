package com.Sai.starting.Service;

import org.springframework.ai.document.Document;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class EmbeddingService {

    private final VectorStore vectorStore;

    public EmbeddingService(VectorStore vectorStore) {
        this.vectorStore = vectorStore;
    }

    public void store(List<Document> documents) {
        TokenTextSplitter splitter = TokenTextSplitter.builder()
                .withChunkSize(800)
                .withMinChunkSizeChars(100)
                .withMaxNumChunks(10000)
                .withKeepSeparator(true)
                .build();

        List<Document> chunks = splitter.apply(documents);

         if (!chunks.isEmpty()) {
            System.out.println("Sample Text to be stored: " + chunks.get(0).getText());
        }

        vectorStore.add(chunks);
        System.out.println("Stored in vector DB! Created " + chunks.size() + " chunks.");
    }

    public List<Document> search(String query) {
        return vectorStore.similaritySearch(query);
    }
}
