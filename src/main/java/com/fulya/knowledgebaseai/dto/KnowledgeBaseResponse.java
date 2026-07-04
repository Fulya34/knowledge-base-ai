package com.fulya.knowledgebaseai.dto;

public class KnowledgeBaseResponse {
    private String companyInfo;
    private String about;
    private String services;
    private String products;
    private String contactInfo;
    private String prices;
    private String faq;

    public void setCompanyInfo(String companyInfo) {
        this.companyInfo = companyInfo;
    }

    public void setAbout(String about) {
        this.about = about;
    }

    public void setServices(String services) {
        this.services = services;
    }

    public void setProducts(String products) {
        this.products = products;
    }

    public void setContactInfo(String contactInfo) {
        this.contactInfo = contactInfo;
    }

    public void setPrices(String prices) {
        this.prices = prices;
    }

    public void setFaq(String faq) {
        this.faq = faq;
    }

    public String getCompanyInfo() {
        return companyInfo;
    }

    public String getAbout() {
        return about;
    }

    public String getServices() {
        return services;
    }

    public String getProducts() {
        return products;
    }

    public String getContactInfo() {
        return contactInfo;
    }

    public String getPrices() {
        return prices;
    }

    public String getFaq() {
        return faq;
    }
}

