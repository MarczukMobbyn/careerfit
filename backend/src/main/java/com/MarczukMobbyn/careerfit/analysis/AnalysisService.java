package com.MarczukMobbyn.careerfit.analysis;


import com.MarczukMobbyn.careerfit.ai.AnalysisReportResponse;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

@Service
public class AnalysisService {

    private final AnalysisRepository analysisRepository;

    public AnalysisService(AnalysisRepository analysisRepository) {
        this.analysisRepository = analysisRepository;
    }

    @Transactional
    public AnalysisResponse create(CreateAnalysisRequest request, AnalysisReportResponse report) {
        Analysis analysis = new Analysis(
                request.cvText(), request.jobOfferText(), report
        );

        Analysis savedAnalysis = analysisRepository.save(analysis);
        return new AnalysisResponse(savedAnalysis.getId(), savedAnalysis.getCreatedAt());
    }

    @Transactional(readOnly = true)
    public AnalysisDetailsResponse findById(UUID id) {
        Analysis analysis = analysisRepository.findById(id)
                .orElseThrow(() -> new AnalysisNotFoundException(id));
        return new AnalysisDetailsResponse(analysis.getId(), analysis.getCvText(), analysis.getJobDescription(), analysis.getCreatedAt(), analysis.getReport());
    }

    @Transactional(readOnly = true)
    public Page<AnalysisResponse> findAll(Pageable pageable) {
        return analysisRepository.findAll(pageable)
                .map(analysis -> new AnalysisResponse(
                        analysis.getId(),
                        analysis.getCreatedAt()
                ));
    }

    @Transactional
    public void deleteById(UUID id) {
        if (!analysisRepository.existsById(id)) {
            throw new AnalysisNotFoundException(id);
        }
        analysisRepository.deleteById(id);
    }
}
