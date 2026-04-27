package com.Sai.starting.Configuration;

import com.Sai.starting.Reader.TxtReader;
import com.Sai.starting.Service.EmbeddingService;
import org.springframework.ai.document.Document;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

@org.springframework.context.annotation.Configuration
public class Configuration {
    @Bean
    CommandLineRunner initDatabase(TxtReader txtReader, EmbeddingService embeddingService) {
        return args -> {
            // 1. Path to your remedies file
            Path filePath = Paths.get("remedies.txt");

            if (Files.exists(filePath)) {
                System.out.println("Starting data ingestion for Swasthya AI...");

                // 2. Read with the UTF-8 fix we implemented in TxtReader
                List<Document> documents = txtReader.readTxt(filePath);

                // 3. Store in MariaDB (This will chunk and embed the text)
                embeddingService.store(documents);

                System.out.println("✅ Database is now populated and ready!");
            } else {
                System.out.println("⚠️ Warning: remedies.txt not found at " + filePath.toAbsolutePath());
            }
        };
    }
}
