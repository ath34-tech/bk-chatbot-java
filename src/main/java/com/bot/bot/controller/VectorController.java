package com.bot.bot.controller;

import com.bot.bot.service.VectorService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/vector")
public class VectorController {

    private final VectorService vectorService;

    public VectorController(VectorService vectorService) {
        this.vectorService = vectorService;
    }

    // http://localhost:8080/vector/ingest?file=sample.txt
    @GetMapping("/ingest")
    public ResponseEntity<String> ingest(@RequestParam String file) {
        vectorService.processFile(file);
        return ResponseEntity.ok("Text embedded and saved to Qdrant");
    }
}

