package com.MarczukMobbyn.careerfit.ai;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class AiResultValidatorTest {

    private final AiResultValidator validator = new AiResultValidator();

    @Test
    void shouldThrowExceptionWhenResultIsNull() {
        // Arrange
        String cvText = "Znam Java";
        String jobOfferText = "Wymagana Java";

        // Act & Assert
        assertThrows(IllegalStateException.class, () ->
                validator.validate(null, cvText, jobOfferText)
        );
    }

    @Test
    void shouldThrowExceptionWhenCvEvidenceIsFabricated() {
        // Arrange
        String cvText = "Znam Java";
        String jobOfferText = "Wymagana znajomość Docker";

        var docker = new AiAnalysisResult.RequirementMatch(
                "Docker",
                "Wymagana znajomość Docker",
                true,
                AiAnalysisResult.MatchStatus.MATCHED,
                "Znam Docker",
                "Potwierdzono znajomość Dockera"
        );

        var result = new AiAnalysisResult(
                List.of(docker),
                List.of()
        );

        // Act
        IllegalStateException exception = assertThrows(
                IllegalStateException.class,
                () -> validator.validate(result, cvText, jobOfferText)
        );

        // Assert
        assertEquals("Cytat nie występuje w CV", exception.getMessage());
    }

    @Test
    void shouldAcceptValidAnalysisResult() {
        // Arrange
        String cvText = "Znam Java";
        String jobOfferText = "Wymagana znajomość Java";

        var java = new AiAnalysisResult.RequirementMatch(
                "Java",
                "Wymagana znajomość Java",
                true,
                AiAnalysisResult.MatchStatus.MATCHED,
                "Znam Java",
                "Potwierdzono znajomość Java"
        );

        var result = new AiAnalysisResult(
                List.of(java),
                List.of("Opisz dokładniej swoje projekty.")
        );

        // Act & Assert
        assertDoesNotThrow(() ->
                validator.validate(result, cvText, jobOfferText)
        );
    }
}