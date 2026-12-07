package com.MarczukMobbyn.careerfit.analysis;

import java.time.Instant;
import java.util.UUID;

public record AnalysisDetailsResponse(
        UUID id,
        String cvText,
        String jobDescription,
        Instant createdAt
) {}