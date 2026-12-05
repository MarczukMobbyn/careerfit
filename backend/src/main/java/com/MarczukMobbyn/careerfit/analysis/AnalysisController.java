package com.MarczukMobbyn.careerfit.analysis;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/analysis")
public class AnalysisController {

    @PostMapping
    public AnalysisPreviewResponse create(@Valid @RequestBody CreateAnalysisRequest request) {
        int cvLength = request.cvText().length();
        int jobOfferLength = request.jobOfferText().length();
        return new AnalysisPreviewResponse(cvLength, jobOfferLength);
    }
}

