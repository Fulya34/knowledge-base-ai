package com.fulya.knowledgebaseai.scraper;

import org.springframework.stereotype.Component;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;

import java.io.IOException;

@Component
public class WebsiteScraper {
    public String scrape(String url) throws IOException {
        Document document = Jsoup.connect(url).get();
        return  document.body().text();

    }

}