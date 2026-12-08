package com.MarczukMobbyn.careerfit.analysis;

import com.MarczukMobbyn.careerfit.ai.AnalysisReportResponse;
import jakarta.persistence.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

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

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "report", columnDefinition = "jsonb")
    private AnalysisReportResponse report;

    protected Analysis() {

    }

    public Analysis(String cvText, String jobDescription) {
        this.cvText = cvText;
        this.jobDescription = jobDescription;
        this.createdAt = Instant.now();
    }

    public Analysis(String cvText, String jobDescription, AnalysisReportResponse report) {
        this(cvText, jobDescription);
        this.report = report;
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

    public AnalysisReportResponse getReport() {
        return report;
    }
}
