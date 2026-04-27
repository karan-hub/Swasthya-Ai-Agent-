package com.Sai.starting.Reader;


import org.springframework.ai.document.Document;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

@Component
public class TxtReader {

    public List<Document> readTxt(Path path) throws Exception {
         String content = Files.readString(path, StandardCharsets.UTF_8);

        Document document = new Document(content);
        return List.of(document);
    }

}
