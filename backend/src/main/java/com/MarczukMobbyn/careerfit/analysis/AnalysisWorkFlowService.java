package com.MarczukMobbyn.careerfit.analysis;

import com.MarczukMobbyn.careerfit.ai.AiService;
import com.MarczukMobbyn.careerfit.ai.AnalysisReportResponse;
import org.springframework.stereotype.Service;

@Service
public class AnalysisWorkFlowService {

    private final AiService aiService;
    private final AnalysisService analysisService;

    public AnalysisWorkFlowService(AiService aiService, AnalysisService analysisService) {
        this.aiService = aiService;
        this.analysisService = analysisService;
    }

    public AnalysisResponse create(CreateAnalysisRequest request) {
        AnalysisReportResponse report = aiService.analyze(request.cvText(), request.jobOfferText());
        return analysisService.create(request, report);
    }
}
