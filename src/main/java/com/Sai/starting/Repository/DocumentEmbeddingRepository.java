package com.Sai.starting.Repository;



import com.Sai.starting.Entity.DocumentEmbedding;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DocumentEmbeddingRepository
        extends JpaRepository<DocumentEmbedding, Long> {
}
