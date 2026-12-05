package com.MarczukMobbyn.careerfit.analysis;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateAnalysisRequest(
        @NotBlank
        @Size(max = 30000)
        String cvText,

        @NotBlank
        @Size(max = 30000)
        String jobOfferText) {
}
