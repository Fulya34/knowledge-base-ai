package com.fulya.knowledgebaseai.service;
import com.fulya.knowledgebaseai.entity.Analysis;
import com.fulya.knowledgebaseai.repository.AnalysisRepository;
import com.fulya.knowledgebaseai.analysis.DemoAnalysisService;
import com.fulya.knowledgebaseai.dto.KnowledgeBaseResponse;

import com.fulya.knowledgebaseai.dto.AnalysisRequest;
import org.springframework.stereotype.Service;
import com.fulya.knowledgebaseai.scraper.WebsiteScraper;
import java.io.IOException;
import java.util.List;

@Service
public class AnalysisService {
    private final AnalysisRepository analysisRepository;
    private final WebsiteScraper websiteScraper;
    private final DemoAnalysisService demoAnalysisService;
    public AnalysisService(AnalysisRepository analysisRepository, WebsiteScraper websiteScraper,DemoAnalysisService demoAnalysisService){
        this.analysisRepository = analysisRepository;
        this.websiteScraper = websiteScraper;
        this.demoAnalysisService = demoAnalysisService;
    }
    public KnowledgeBaseResponse analyze(AnalysisRequest request)  {
        String title;

        try {
            title = websiteScraper.scrape(request.getSource());
        } catch (IOException e) {
            KnowledgeBaseResponse response = new KnowledgeBaseResponse();
            response.setCompanyInfo("Hata");
            response.setAbout("Web sitesi okunamadı: " + e.getMessage());
            return response;
        }
        Analysis analysis = new Analysis();

        analysis.setSourceType(request.getSourceType());
        analysis.setSource(request.getSource());


        KnowledgeBaseResponse knowledgeBase = demoAnalysisService.createKnowledgeBase(title);
        analysis.setContent(title);

        analysisRepository.save(analysis);

        return knowledgeBase;
    }
    public List<Analysis> getAllAnalyses() {
        return analysisRepository.findAll();
    }
}