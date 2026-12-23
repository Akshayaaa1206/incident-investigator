package com.dev.incident_investigator;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity // Tells Spring: "Turn this Java class into a database table!"
public class Incident {

    @Id // Marks this field as the Primary Key (unique ID)
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Auto-increments: 1, 2, 3...
    private Long id;

    private String repo;       // Example: "octocat/Hello-World"
    private String filePath;   // Example: "src/Main.java"

    @Column(length = 2000)     // Allows long error messages (default is only 255 chars)
    private String errorLog;

    @Column(length = 4000)     // Allows detailed AI explanations
    private String aiExplanation;

    // Getters and Setters (let Spring read and fill these fields)
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getRepo() { return repo; }
    public void setRepo(String repo) { this.repo = repo; }

    public String getFilePath() { return filePath; }
    public void setFilePath(String filePath) { this.filePath = filePath; }

    public String getErrorLog() { return errorLog; }
    public void setErrorLog(String errorLog) { this.errorLog = errorLog; }

    public String getAiExplanation() { return aiExplanation; }
    public void setAiExplanation(String aiExplanation) { this.aiExplanation = aiExplanation; }
}

