package com.MarczukMobbyn.careerfit.ai;

import java.util.List;

public record AnalysisReportResponse(
        Integer coverageScore,
        List<AiAnalysisResult.RequirementMatch> requirements,
        List<String> suggestions
) {}