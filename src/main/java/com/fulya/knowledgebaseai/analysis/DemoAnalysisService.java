package com.fulya.knowledgebaseai.analysis;

import com.fulya.knowledgebaseai.dto.KnowledgeBaseResponse;
import org.springframework.stereotype.Service;

@Service
public class DemoAnalysisService {

    public KnowledgeBaseResponse createKnowledgeBase(String content) {

        KnowledgeBaseResponse response = new KnowledgeBaseResponse();

        if (content == null || content.isBlank()) {
            response.setCompanyInfo("Bilgi bulunamadı.");
            response.setAbout("İçerik bulunamadı.");
            response.setServices("Bulunamadı");
            response.setProducts("Bulunamadı");
            response.setContactInfo("Bulunamadı");
            response.setPrices("Bulunamadı");
            response.setFaq("Bulunamadı");

            return response;
        }

        response.setCompanyInfo("Web sitesinden temel firma bilgileri oluşturuldu.");

        if (content.length() > 200) {
            response.setAbout(content.substring(0, 200) + "...");
        } else {
            response.setAbout(content);
        }

        response.setServices("Hizmet bilgileri analiz edildi.");
        response.setProducts("Ürün bilgileri analiz edildi.");
        response.setContactInfo("İletişim bilgileri analiz edildi.");
        response.setPrices("Fiyat bilgisi bulunamadı.");
        response.setFaq("Sık sorulan sorular oluşturldu.");

        return response;
    }
}