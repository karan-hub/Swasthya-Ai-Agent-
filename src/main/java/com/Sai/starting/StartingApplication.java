package com.Sai.starting;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.ai.transformers.TransformersEmbeddingModel;

import org.springframework.context.annotation.Primary;

@SpringBootApplication
public class StartingApplication {

	public static void main(String[] args) {
		SpringApplication.run(StartingApplication.class, args);
	}

	@Bean
	@Primary
	public EmbeddingModel embeddingModel() {
		TransformersEmbeddingModel embeddingModel = new TransformersEmbeddingModel();
		try {
			embeddingModel.afterPropertiesSet();
		} catch (Exception e) {
			throw new RuntimeException(e);
		}
		return embeddingModel;
	}
}
