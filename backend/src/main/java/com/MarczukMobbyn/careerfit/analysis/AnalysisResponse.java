package com.MarczukMobbyn.careerfit.analysis;

import java.time.Instant;
import java.util.UUID;

public record AnalysisResponse(
        UUID id,
        Instant createdAt
) {}