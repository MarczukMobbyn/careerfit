package com.MarczukMobbyn.careerfit.analysis;

import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public class AnalysisService {

    private final AnalysisRepository analysisRepository;

    public AnalysisService(AnalysisRepository analysisRepository) {
        this.analysisRepository = analysisRepository;
    }

    @Transactional
    public AnalysisResponse create(CreateAnalysisRequest request) {
        Analysis analysis = new Analysis(
                request.cvText(), request.jobOfferText()
        );

        Analysis savedAnalysis = analysisRepository.save(analysis);
        return new AnalysisResponse(savedAnalysis.getId(), savedAnalysis.getCreatedAt());
    }
}
