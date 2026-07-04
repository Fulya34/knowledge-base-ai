package com.fulya.knowledgebaseai.controller;
import com.fulya.knowledgebaseai.entity.Analysis;
import com.fulya.knowledgebaseai.service.AnalysisService;
import com.fulya.knowledgebaseai.dto.AnalysisRequest;
import org.springframework.web.bind.annotation.RequestMapping;
import  org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;
import com.fulya.knowledgebaseai.dto.KnowledgeBaseResponse;

import java.util.List;

@RestController
@RequestMapping("/api/analysis") // bütün adresler bu kökten başlayacak.
public class AnalysisController {
    private final AnalysisService analysisService;

    public AnalysisController(AnalysisService analysisService) {
        this.analysisService = analysisService;
    }

    @PostMapping
    public KnowledgeBaseResponse analyze(@RequestBody AnalysisRequest request) {
        return analysisService.analyze(request);
    }
    @GetMapping
    public List<Analysis> getAllAnalyses() {
        return analysisService.getAllAnalyses();
    }
}
