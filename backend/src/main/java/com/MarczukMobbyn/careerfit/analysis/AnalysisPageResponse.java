package com.MarczukMobbyn.careerfit.analysis;

import java.util.List;

public record AnalysisPageResponse(
        List<AnalysisResponse> content,
        int page,
        int size,
        long totalElements,
        int totalPages
) {
}
