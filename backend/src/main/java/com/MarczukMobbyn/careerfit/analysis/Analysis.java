package com.MarczukMobbyn.careerfit.analysis;

import jakarta.persistence.*;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "analyses")
public class Analysis {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "cv_text", nullable = false, columnDefinition = "text")
    private String cvText;

    @Column(name = "job_description", nullable = false, columnDefinition = "text")
    private String jobDescription;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    protected Analysis() {

    }

    public Analysis(String cvText, String jobDescription) {
        this.cvText = cvText;
        this.jobDescription = jobDescription;
        this.createdAt = Instant.now();
    }

    public UUID getId() {
        return id;
    }

    public String getCvText() {
        return cvText;
    }

    public String getJobDescription() {
        return jobDescription;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }
}
