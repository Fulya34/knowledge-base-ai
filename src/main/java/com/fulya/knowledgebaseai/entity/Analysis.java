package com.fulya.knowledgebaseai.entity;
import jakarta.persistence.*;

@Entity
@Table(name = "analysis")
public class Analysis {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String sourceType;
    private String source;
    private String content;

    public Long getId() {
        return id;
    }
    public void setId(Long id){
        this.id = id;
    }
    public String getSourceType() {
        return sourceType;
    }
    public void setSourceType(String sourceType){
        this.sourceType = sourceType;
    }
    public String getSource(){
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }
    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

}
