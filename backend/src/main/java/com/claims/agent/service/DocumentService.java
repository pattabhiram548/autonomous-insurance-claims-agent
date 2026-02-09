package com.claims.agent.service;
import org.apache.tika.Tika;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class DocumentService {
    public String extractText(MultipartFile file) {
        try {
            return new Tika().parseToString(file.getInputStream());
        } catch (Exception e) {
            throw new RuntimeException("Failed to read document");
        }
    }
}
